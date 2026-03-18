package org.example.examendesarrollointerfacesfinal.controllers;

import org.example.examendesarrollointerfacesfinal.entities.Item;
import org.example.examendesarrollointerfacesfinal.exceptions.ItemNotFoundException;
import org.example.examendesarrollointerfacesfinal.repositories.ItemRepository;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private final ItemRepository repo;
    private final OllamaChatModel chatModel;

    public ItemController(ItemRepository repo, OllamaChatModel chatModel) {
        this.repo = repo;
        this.chatModel = chatModel;
    }

    @GetMapping("/")
    public String listarTodos(Model model) {
        model.addAttribute("items", repo.findAll());
        return "lista-items";
    }

    @PostMapping("/")
    public String crearItem(@ModelAttribute Item item,RedirectAttributes config) {
        repo.save(item);
        config.addFlashAttribute("mensaje", "¡Producto '" + item.getTitle() + "' guardado con éxito!");
        config.addFlashAttribute("tipo", "success");
        return "redirect:/api/items/";
    }

    @PostMapping("/borrar/{id}")
    public String borrarItem(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/api/items/";
    }

    @GetMapping("/detalles/{id}")
    public String obtenerPorId(@PathVariable String id,
                               @RequestParam(value = "generarIA", required = false, defaultValue = "false") boolean generarIA,
                               Model model) {
        Item item = repo.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));

        model.addAttribute("item", item);

        if (generarIA) {
            String prompt = "Escribe una única frase comercial atractiva en español para este producto: " + item.getTitle();
            try {
                String respuestaIA = chatModel.call(prompt);
                model.addAttribute("descripcionIA", respuestaIA);
            } catch (Exception e) {
                model.addAttribute("descripcionIA", "Error al conectar con Ollama. Asegúrate de que esté abierto.");
            }
        }

        return "detalle-item";
    }

    @GetMapping("/categoria/{nombreCategoria}")
    public String findByCategory(@PathVariable("nombreCategoria") String category, Model model) {
        List<Item> lista = repo.findByCategory(category);
        model.addAttribute("items", lista);
        model.addAttribute("categoriaSeleccionada", category);
        return "lista-items";
    }

    @PostMapping("/update-category")
    public String cambiarCategoria(@RequestParam String antigua, @RequestParam String nueva, RedirectAttributes config) {
        List<Item> items = repo.findByCategory(antigua);
        items.forEach(item -> item.setCategory(nueva));
        repo.saveAll(items);

        config.addFlashAttribute("mensaje", "Se han actualizado " + items.size() + " productos de '" + antigua + "' a '" + nueva + "'.");
        config.addFlashAttribute("tipo", "warning");
        return "redirect:/";
    }

    @PostMapping("/update-item/{id}")
    public String actualizarItem(@PathVariable String id, @ModelAttribute Item item, RedirectAttributes config) {
        Item itemExistente = repo.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));
        itemExistente.setTitle(item.getTitle());
        itemExistente.setPrice(item.getPrice());
        itemExistente.setCategory(item.getCategory());
        itemExistente.setDescription(item.getDescription());
        itemExistente.setRate(item.getRate());
        itemExistente.setCount(item.getCount());
        itemExistente.setColor(item.getColor());
        itemExistente.setManufacturer(item.getManufacturer());
        itemExistente.setEAN(item.getEAN());
        itemExistente.setImage(item.getImage());
        repo.save(itemExistente);
        config.addFlashAttribute("mensaje", "¡Producto '" + item.getTitle() + "' actualizado con éxito!");
        config.addFlashAttribute("tipo", "info");
        return "redirect:/api/items/detalles/" + id;
    }

    @GetMapping("/stats")
    public String getStats(Model model) {
        model.addAttribute("total_items", repo.count());
        model.addAttribute("stock_bajo", repo.findByCountLessThan(100));
        model.addAttribute("fabricantes", repo.findDistinctManufacturers());
        String prompt = "Dame una recomendación breve en español para mejorar la gestión de la tienda  a partir de el stock de productos en esta tienda, considerando que hay " + repo.count() + " productos en total y que algunos tienen un stock bajo.";
        try {
            String recomendacionIA = chatModel.call(prompt);
            model.addAttribute("recomendacionIA", recomendacionIA);
        } catch (Exception e) {
            model.addAttribute("recomendacionIA", "Error al conectar con Ollama. Asegúrate de que esté abierto.");
        }
        return "stats-tienda";
    }

    @GetMapping("/ia/descripcion/{id}")
    public String generarDescripcionIA(@PathVariable String id, Model model) {
        Item item = repo.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));
        String prompt = "Responde EXCLUSIVAMENTE con una única descripción comercial de máximo 2 frases, en español, para este producto: " + item.getTitle();
        String descripcionIA = chatModel.call(prompt);
        model.addAttribute("item", item);
        model.addAttribute("descripcionIA", descripcionIA);
        return "detalle-ia";
    }
}