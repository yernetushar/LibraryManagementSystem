package com.library.app;

import com.library.model.*;
import com.library.service.LibraryService;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to Library System ");

        while (running) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Add Magazine");
            System.out.println("3. Add DVD");
            System.out.println("4. Display All Items");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: "); int bId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: "); String bTitle = sc.nextLine();
                    System.out.print("Enter Author: "); String bAuthor = sc.nextLine();
                    System.out.print("Enter Pages: "); int pages = sc.nextInt();
                    service.addItem(new Book(bId, bTitle, bAuthor, pages));
                    break;

                case 2:
                    System.out.print("Enter ID: "); int mId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: "); String mTitle = sc.nextLine();
                    System.out.print("Enter Author: "); String mAuthor = sc.nextLine();
                    System.out.print("Enter Issue No: "); int issue = sc.nextInt();
                    service.addItem(new Magazine(mId, mTitle, mAuthor, issue));
                    break;

                case 3:
                    System.out.print("Enter ID: "); int dId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: "); String dTitle = sc.nextLine();
                    System.out.print("Enter Author: "); String dAuthor = sc.nextLine();
                    System.out.print("Enter Duration: "); double duration = sc.nextDouble();
                    service.addItem(new DVD(dId, dTitle, dAuthor, duration));
                    break;

                case 4:
                    service.displayAll();
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        sc.close();
    }
}