package com.library.model;

public abstract class LibraryItem {
    private int itemId;
    protected String title;
    String author;

    public LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }


    public void displayDetails() {
        System.out.print("ID: " + itemId + " | Title: " + title + " | Author: " + author);
    }
}