package com.example.demo.util;

public class ConsoleUtil {

    public static void header(String title) {
        System.out.println("\n====================================");
        System.out.println("  " + title);
        System.out.println("====================================");
    }

    public static void success(String msg) {
        System.out.println("[SUCCESS] " + msg);
    }

    public static void error(String msg) {
        System.out.println("[ERROR] " + msg);
    }

    public static void info(String msg) {
        System.out.println("[INFO] " + msg);
    }
}
