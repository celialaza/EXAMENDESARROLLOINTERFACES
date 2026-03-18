package org.example.examendesarrollointerfacesfinal.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
/* * Clase que representa un ítem en la base de datos MongoDB.
Contiene información sobre el título, precio, categoría, descripción, calificación,
cantidad, color, fabricante, EAN y una imagen del ítem.
 */
@Data
@Document(collection = "examen")
public class Item {
    @Id
    private String id;
    private String title;
    private Integer price;
    private String category;
    private String description;
    private Integer rate;
    private Integer count;
    private String color;
    private String manufacturer;
    private String EAN;
    private String image;
}