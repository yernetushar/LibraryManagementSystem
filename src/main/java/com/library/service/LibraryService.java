package com.library.service;

import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private final List<LibraryItem> inventory;

    public LibraryService() {
        this.inventory = new ArrayList<>();
    }


    public void addItem(LibraryItem item) {
        if (item != null) {
            inventory.add(item);
            System.out.println("Added to inventory: " + item.getClass().getSimpleName());
        }
    }


    public void displayAll() {
        System.out.println("\n---Library Inventory---");
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            for (LibraryItem item : inventory) {
                item.displayDetails();
            }
        }
    }
}