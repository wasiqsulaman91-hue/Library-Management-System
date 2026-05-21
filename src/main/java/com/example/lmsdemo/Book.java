package com.example.lmsdemo;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Book {

    private final StringProperty bookId;
    private final StringProperty title;
    private final StringProperty author;
    private final IntegerProperty availableCopies;

    public Book(String bookId, String title, String author, int copies) {
        this.bookId = new SimpleStringProperty(bookId);
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.availableCopies = new SimpleIntegerProperty(copies);
    }

    // Properties
    public StringProperty bookIdProperty() { return bookId; }
    public StringProperty titleProperty() { return title; }
    public StringProperty authorProperty() { return author; }
    public IntegerProperty availableCopiesProperty() { return availableCopies; }

    public String getBookId() { return bookId.get(); }
    public void setBookId(String bookId) { this.bookId.set(bookId); }

    public String getTitle() { return title.get(); }
    public void setTitle(String title) { this.title.set(title); }

    public String getAuthor() { return author.get(); }
    public void setAuthor(String author) { this.author.set(author); }

    public int getAvailableCopies() { return availableCopies.get(); }
    public void setAvailableCopies(int copies) { this.availableCopies.set(copies); }

    public void increaseCopies(int n) { this.availableCopies.set(this.availableCopies.get() + n); }
    public boolean hasCopies() { return this.availableCopies.get() > 0; }
    public void issueCopy() { if (hasCopies()) this.availableCopies.set(this.availableCopies.get() - 1); }
    public void returnCopy() { this.availableCopies.set(this.availableCopies.get() + 1); }
}