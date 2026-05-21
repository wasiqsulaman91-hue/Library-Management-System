package com.example.lmsdemo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Library {
    private static Library instance;

    private final Map<String, Book> books = new HashMap<>();
    private final ObservableList<Book> bookList = FXCollections.observableArrayList();
    private final ObservableList<BorrowRequest> requests = FXCollections.observableArrayList();
    private final Map<String, User> users = new HashMap<>();

    private Library() {
        seedDemo();
    }

    public static Library getInstance() {
        if (instance == null) instance = new Library();
        return instance;
    }

    private void seedDemo() {

        addOrIncrease(new Book("B001", "Java Programming", "James Gosling", 3));
        addOrIncrease(new Book("B002", "Data Structures", "Robert Lafore", 2));
        addOrIncrease(new Book("B003", "Data Structures & Algorithms", "Robert C. Martin", 1));
        addOrIncrease(new Book("B004", "Object Oriented Programming", "Jerry", 2));
        addOrIncrease(new Book("B005", "Calculus", "Joshua Bloch", 1));


        addUser(new Student("wasiq", "Wasiq", "123"));
        addUser(new Student("faiqa", "Faiqa", "123"));
        addUser(new Librarian("admin", "Administrator", "admin123"));
    }


    public ObservableList<Book> getAllBooks() {
        return bookList;
    }

    public Optional<Book> getBook(String bookId) {
        return Optional.ofNullable(books.get(bookId));
    }

    public void addOrIncrease(Book book) {
        for (Book b : books.values()) {
            if (b.getTitle().equalsIgnoreCase(book.getTitle()) &&
                    b.getAuthor().equalsIgnoreCase(book.getAuthor())) {
                b.increaseCopies(book.getAvailableCopies());
                return;
            }
        }
        books.put(book.getBookId(), book);
        bookList.add(book);
    }


    public void addUser(User u) {
        users.put(u.getUserId(), u);
    }

    public User getUser(String id) {
        return users.get(id);
    }


    public ObservableList<Book> getStudentBorrowedBooks(String studentId) {
        ObservableList<Book> borrowed = FXCollections.observableArrayList();
        User user = users.get(studentId);

        if (user instanceof Student) {
            Student student = (Student) user;
            for (String bookId : student.getBorrowedBooks()) {
                Book book = books.get(bookId);
                if (book != null) {
                    borrowed.add(book);
                }
            }
        }
        return borrowed;
    }


    public ObservableList<BorrowRequest> getRequests() {
        return requests;
    }

    public void requestBook(String studentId, String bookId) {
        requests.add(new BorrowRequest(studentId, bookId));
    }

    public boolean processIssue(BorrowRequest req) {
        Book b = books.get(req.getBookId());
        User u = users.get(req.getStudentId());

        if (b != null && b.hasCopies() && u instanceof Student) {
            b.issueCopy();
            ((Student) u).borrowBookLocal(b.getBookId());
            req.setStatus("Issued");
            return true;
        } else {
            req.setStatus("Rejected");
            return false;
        }
    }

    public void processReject(BorrowRequest req) {
        req.setStatus("Rejected");
    }

    public boolean processReturn(String studentId, String bookId) {
        Book b = books.get(bookId);
        User u = users.get(studentId);

        if (b != null && u instanceof Student) {
            b.returnCopy();
            ((Student) u).returnBookLocal(bookId);
            return true;
        }
        return false;
    }
}