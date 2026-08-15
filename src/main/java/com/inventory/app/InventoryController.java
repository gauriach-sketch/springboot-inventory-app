package com.inventory.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class InventoryController {
    @GetMapping("/")
    public String home() {
        return "Inventory Management Application is running";
    }

    @GetMapping("/inventory")
    public List<InventoryItem> getInventory() {
        return List.of(
            new InventoryItem(1, "Laptop", 25),
            new InventoryItem(2, "Keyboard", 50),
            new InventoryItem(3, "Mouse", 75)
        );
    }

    public record InventoryItem(int id, String name, int quantity) {}
}
