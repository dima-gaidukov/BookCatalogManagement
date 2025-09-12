package com.example;

import java.util.ArrayList;
import java.util.List;
public class Library {

    private List<Book> catalog = new ArrayList<>();

    public void addBook(Book book) {
        catalog.add(book);
    }
    public void takeBook(String title){
        boolean found = false;
        for(Book book:catalog){
            if(book.getTitle().equals(title)) {
                while (book.getAvailableCopies() > 0) {
                    book.setAvailableCopies(book.getAvailableCopies() - 1);
                }
                if (book.getAvailableCopies() == 0) {
                    throw new NoAvailableCopiesException("Копий больше нет " + book.getAvailableCopies());
                }
                System.out.println("Книга забрана");
                found = true;
            }
        }if(!found) {
            throw new ItemNotFoundException("Такой книги нет " + title);
        }
    }
    public void returnBook(String title){
        boolean found = false;
        for(Book book:catalog){
            if(book.getTitle().equals(title)) {
                book.setAvailableCopies(book.getAvailableCopies() + 1);
                System.out.println("Книга забрана");
                found = true;
            }
        }
        if(!found) {
            throw new ItemNotFoundException("Такой книги нет " + title);
        }
    }

    public void listBooks(){

        if(catalog.isEmpty()){
            System.out.println("Список пуст");
            return;
        }
        for(Book book:catalog){
            System.out.println(book);
        }
    }
}
