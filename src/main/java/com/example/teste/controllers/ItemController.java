package com.example.teste.controllers;

import com.example.teste.entities.Item;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/items")
public class ItemController {

    private List<Item> itemList = new ArrayList<>();
    private long currentId = 1;

    @PostMapping
    public Item createItem(@RequestBody Item newItem) {
        newItem.setId(currentId++);
        itemList.add(newItem);
        return newItem;
    }

    // Read (Get) all Items
    @GetMapping
    public List<Item> getAllItems() {
        return itemList;
    }

    // Read (Get) a single Item by ID
    @GetMapping("/{id}")
    public Item getItemById(@PathVariable long id) {
        Optional<Item> item = itemList.stream().filter(i -> i.getId() == id).findFirst();
        return item.orElse(null);  // Return null if item not found
    }

    // Update an existing Item by ID
    @PutMapping("/{id}")
    public Item updateItem(@PathVariable long id, @RequestBody Item updatedItem) {
        Optional<Item> itemOpt = itemList.stream().filter(i -> i.getId() == id).findFirst();
        if (itemOpt.isPresent()) {
            Item item = itemOpt.get();
            item.setName(updatedItem.getName());
            item.setPrice(updatedItem.getPrice());
            return item;
        }
        return null;  // Return null if item is not found
    }

    // Delete an Item by ID
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable long id) {
        Optional<Item> itemOpt = itemList.stream().filter(i -> i.getId() == id).findFirst();
        if (itemOpt.isPresent()) {
            itemList.remove(itemOpt.get());
            return "Item with ID " + id + " deleted successfully.";
        }
        return "Item not found.";
    }
}
