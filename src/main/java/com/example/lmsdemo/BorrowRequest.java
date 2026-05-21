package com.example.lmsdemo;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BorrowRequest {
    private final StringProperty studentId = new SimpleStringProperty();
    private final StringProperty bookId = new SimpleStringProperty();
    private final StringProperty status = new SimpleStringProperty("Pending");

    public BorrowRequest() {}

    public BorrowRequest(String studentId, String bookId) {
        this.studentId.set(studentId);
        this.bookId.set(bookId);
    }

    public String getStudentId() { return studentId.get(); }
    public String getBookId() { return bookId.get(); }
    public String getStatus() { return status.get(); }

    public void setStatus(String s) { status.set(s); }

    public StringProperty studentIdProperty() { return studentId; }
    public StringProperty bookIdProperty() { return bookId; }
    public StringProperty statusProperty() { return status; }
}