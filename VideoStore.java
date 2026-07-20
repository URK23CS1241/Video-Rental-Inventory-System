package com.activity;

import java.util.ArrayList;

public class VideoStore {

    private ArrayList<Video> store = new ArrayList<>();

    // Add video
    public void addVideo(String name) {
        store.add(new Video(name));
        System.out.println("Video \"" + name + "\" added successfully.");
    }

    // Check out video
    public void doCheckout(String name) {
        for (Video video : store) {
            if (video.getName().equalsIgnoreCase(name)) {
                video.doCheckout();
                System.out.println("Video \"" + name + "\" checked out successfully.");
                return;
            }
        }
        System.out.println("Video not found.");
    }

    // Return video
    public void doReturn(String name) {
        for (Video video : store) {
            if (video.getName().equalsIgnoreCase(name)) {
                video.doReturn();
                System.out.println("Video \"" + name + "\" returned successfully.");
                return;
            }
        }
        System.out.println("Video not found.");
    }

    // Receive rating
    public void receiveRating(String name, int rating) {
        for (Video video : store) {
            if (video.getName().equalsIgnoreCase(name)) {
                video.receiveRating(rating);
                System.out.println("Rating " + rating + " has been mapped to the video \"" + name + "\".");
                return;
            }
        }
        System.out.println("Video not found.");
    }

    // Display inventory
    public void listInventory() {
        System.out.println("\n----------------------------------------------");
        System.out.printf("%-20s %-15s %-10s%n", "Video Name", "Checkout", "Rating");
        System.out.println("----------------------------------------------");

        for (Video video : store) {
            System.out.printf("%-20s %-15s %-10d%n",
                    video.getName(),
                    video.getCheckout(),
                    video.getRating());
        }

        System.out.println("----------------------------------------------");
    }
}
