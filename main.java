package com.example;

import java.util.*;

class Main {
    public static void main(String args[]) throws InterruptedException {

// Object definition ↓ ↓ ↓

        Scanner scan = new Scanner(System.in);              //  Obeject 'scan', needed to scan LOL.
        mail mail_caller = new mail();                      //  Obeject 'mail_caller', to call email mensager sender.
        loading_interface load = new loading_interface();   //  load
        menu start  = new menu();                           //  start menu

// Object definition ↑ ↑ ↑

        String[] container = new String[3];
        boolean verify     = false;

        System.out.println("\n\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                         WELCOME                        ║ ");
        System.out.println("╚════════════════════════════════════════════════════════╝\n\n");

            System.out.print(" > User Name: ");       container[0]  = scan.nextLine();    // not necessary i know.
            System.out.print(" > Email: ");           container[1]  = scan.nextLine();    // indeed, we just need a email.
            System.out.print(" > PassWord: ");        container[2]  = scan.nextLine();    // Must be the google pass key.

        try {
            
            mail_caller.main2(container, verify, scan);        // Calling mail_caller usin container as a parameter, in mail.java, container[1] ➡ email.
            
            load.loading(verify);

            start.manu(scan);
            
        } catch(Exception E) {
            E.printStackTrace();
        }
    }
}
