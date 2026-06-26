package com.rahul;

class Book {
    int BookID;
    String BookName;
    String AuthorName;

    public int getBookID() {
        return BookID;
    }

    public void setBookID(int bookID) {
        BookID = bookID;
    }

    public String getBookName() {
        return BookName;
    }

    public void setBookName(String bookName) {
        BookName = bookName;
    }

    public String getAuthorName() {
        return AuthorName;
    }

    public void setAuthorName(String authorName) {
        AuthorName = authorName;
    }
}

public class task_demo4 {
    public static void main(String[] args) {

        Book obj = new Book();

        obj.setAuthorName("LORD KRISHNA");
        obj.setBookID(23476);
        obj.setBookName("BHAGVATGEETA");

        System.out.println(obj.getBookID());
        System.out.println(obj.getBookName());
        System.out.println(obj.getAuthorName());
    }
}