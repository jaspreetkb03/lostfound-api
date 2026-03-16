package com.example.lostfound;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemRepository repo;

    public ItemController(ItemRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Item addItem(@RequestBody Item item) {
        return repo.save(item);
    }

    @GetMapping
    public List<Item> getAllItems() {
        return repo.findAll();
    }

    @PutMapping("/{id}")
    public Item updateItem(@PathVariable Long id, @RequestBody Item item) {
        item.setItemId(id);
        return repo.save(item);
    }
}