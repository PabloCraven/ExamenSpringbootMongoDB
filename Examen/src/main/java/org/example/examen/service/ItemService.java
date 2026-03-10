package org.example.examen.service;
import org.example.examen.model.*;
import org.example.examen.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    @Autowired
    private ItemRepository Itemrepo;

    public List<Item> listarTodosLosItems() {
        return Itemrepo.findAll();
    }

    public Item guardarItems(Item Item) {
        return Itemrepo.save(Item);
    }
    public Optional<Item> findById(String id) {
        return Itemrepo.findById(id);
    }
    public Optional<Item> findByCategory(String category) {
        return Itemrepo.findByCategory(category);
    }

}