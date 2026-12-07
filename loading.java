package com.example;

public class loading_interface {
    public void loading(boolean verify) throws InterruptedException {

        if(verify == true) {

            Thread.sleep(500);

            System.out.println("localhost login...");
            Thread.sleep(700);

            System.out.println("\n[  DONE  ] Starting system services.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Initializing network interfaces.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Establishing network connection.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Loading system environment.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Reached target System.");
            Thread.sleep(500);

            System.out.println("[  DONE  ] Checking verification --> TRUE.");
            Thread.sleep(500);

            System.out.println("\n[  DONE  ] Build Successfully connected!\n\n");

        } else {

            Thread.sleep(500);

            System.out.println("localhost login...");
            Thread.sleep(700);

            System.out.println("\n[  DONE  ] Starting system services.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Initializing network interfaces.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Establishing network connection.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Loading system environment.");
            Thread.sleep(400);

            System.out.println("[  DONE  ] Reached target System.");
            Thread.sleep(500);

            System.out.println("[  DONE  ] Checking verification --> FALSE.");
            Thread.sleep(500);

            System.out.println("\n[  ERROR  ] Build was not been Successfully connected!\n\n");

        }
    }
}
