package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {

    private List<Book> catalog = new ArrayList<>();



    public void addBook(Book book) {
        catalog.add(book);

    }

    public void takeBook(String title){
        for(Book book:catalog){
            if(!title.equals(book.getTitle())) {
                throw new ItemNotFoundException("Такой книги нет " + title);

            }
            while(book.getAvailableCopies() > 0){
                if(book.getTitle().equals(title)) {
                    book.setAvailableCopies(book.getAvailableCopies() - 1);
                    System.out.println("Книга забрана");
                    break;
                }
            }
            if (book.getAvailableCopies() <= 0) {
                throw new NoAvailableCopiesException("Копий больше нет " + book.getAvailableCopies());

            }

        }


    }

    public void returnBook(String title){

        for(Book book:catalog){
            if(!title.equals(book.getTitle())) {
                throw new ItemNotFoundException("Такой книги нет " + title);
            }
            while(book.getAvailableCopies() >= 0){
                if(book.getTitle().equals(title)) {
                    book.setAvailableCopies(book.getAvailableCopies() + 1);
                    System.out.println("Книга забрана");
                    break;
                }

            }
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

    public void setPublicationCount(List<Book> catalog) {
        this.catalog = catalog;
    }

    public void setCatalog(List<Book> catalog) {
        this.catalog = catalog;
    }

}
