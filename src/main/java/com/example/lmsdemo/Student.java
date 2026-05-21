package com.example.lmsdemo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Student extends User {
    private final ObservableList<String> borrowedBooks = FXCollections.observableArrayList();

    public Student(String userId, String name, String password) {
        super(userId, name, password, "Student");
    }

    public ObservableList<String> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBookLocal(String bookId) {
        borrowedBooks.add(bookId);
    }

    public void returnBookLocal(String bookId) {
        borrowedBooks.remove(bookId);
    }
}