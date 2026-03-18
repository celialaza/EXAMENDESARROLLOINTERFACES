package org.example.examendesarrollointerfacesfinal.repositories;

import org.example.examendesarrollointerfacesfinal.entities.Item;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends MongoRepository<Item, String> {
    List<Item> findByCategory(String category);

    List<Item> findByCountLessThan(Integer threshold);

    @Aggregation(pipeline = { "{ '$group': { '_id': '$manufacturer' } }" })
    List<String> findDistinctManufacturers();
}