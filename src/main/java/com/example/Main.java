package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {

        boolean exit = false;

        while (!exit) {
            System.out.println("Добро пожаловать в меню!" + "\n");
            System.out.println("Опция 1: Вывести каталог.");
            System.out.println("Опция 2: Добавить объект. ");
            System.out.println("Опция 3: Выдать объект. ");
            System.out.println("Опция 4: Вернуть объект.");
            System.out.println("Опция 5: Выход. ");

            int choice = getIntUnput();
            Book catalog = null;

            switch (choice) {
                case 1 -> library.listBooks();
                case 2 -> {
                    scanner.nextLine();
                    System.out.println("Введите название книги");

                    String author = scanner.nextLine();
                    System.out.println("Введите имя автора");
                    String title = scanner.nextLine();
                    System.out.println("Кол-во копий");
                    int availableCopies = scanner.nextInt();
                    catalog =  new Book(title, author, availableCopies);

                    if(catalog != null){
                        library.addBook(catalog);
                        System.out.println("Книга добавлена");
                    }

                }
                case 3 -> {

                    try {
                        scanner.nextLine();
                        System.out.println("Введите имя книги");
                        String title = scanner.nextLine();
                        library.takeBook(title);


                    }catch(NoAvailableCopiesException e){
                        System.out.println(e.getMessage());
                    }catch(ItemNotFoundException e){
                        System.out.println(e.getMessage());
                    }

                }
                case 4 -> {
                    try {
                        scanner.nextLine();
                        System.out.println("Введите имя книги");
                        String title = scanner.nextLine();
                        library.returnBook(title);

                    }catch(ItemNotFoundException e){
                        System.out.println(e.getMessage());
                    }

                }
                case 5 -> {
                    exit = true;
                    System.out.println("Всего доброго!!!");
                    break;
                }

                default -> System.out.println("Неверный выбор! Попробуйте снова. ");

            }

        }
        scanner.close();

    }






    private static int getIntUnput(){
        int  input = 0;
        do{
            System.out.println("Введите цифру от 1 - 5 ");
            while(!scanner.hasNextInt()){
                System.out.println("Нужно вести цифру от 1 - 5");
                scanner.next();
            }
            input = scanner.nextInt();
            if(input < 1 || input > 5){
                System.out.println("Попробуйте еще раз");
            }
        }while(input < 1 || input > 5);
        return input;


    }
}