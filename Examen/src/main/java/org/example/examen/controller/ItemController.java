package org.example.examen.controller;

import org.example.examen.model.Item;
import org.example.examen.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Tienda")
public class ItemController {

    @Autowired
    private ItemService service;

    @GetMapping("/Item")
    public List<Item> getItems() {
        return service.listarTodosLosItems();
    }

    @PostMapping("/Item")
    public Item addItem(@RequestBody Item Item) {
        return service.guardarItems(Item);
    }
    @GetMapping("/Item/{id}")
    public Optional<Item> findOne(@PathVariable int id){
        return service.findById(String.valueOf(id));
    }
    @GetMapping("/Item/{category}")
    public Optional<Item> findOne(@PathVariable String category){
        return service.findByCategory(category);
    }
}
