package com.activity;

import java.util.Scanner;

public class VideoLauncher {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VideoStore store = new VideoStore();

        int choice;

        do {
            System.out.println("\n========== VIDEO RENTAL INVENTORY ==========");
            System.out.println("1. Add Video");
            System.out.println("2. Check Out Video");
            System.out.println("3. Return Video");
            System.out.println("4. Receive Rating");
            System.out.println("5. List Inventory");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter video name: ");
                    store.addVideo(sc.nextLine());
                    break;

                case 2:
                    System.out.print("Enter video name: ");
                    store.doCheckout(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter video name: ");
                    store.doReturn(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter video name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter rating (1-10): ");
                    int rating = sc.nextInt();
                    sc.nextLine();
                    store.receiveRating(name, rating);
                    break;

                case 5:
                    store.listInventory();
                    break;

                case 6:
                    System.out.println("Thank you for using the Video Rental Inventory System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
