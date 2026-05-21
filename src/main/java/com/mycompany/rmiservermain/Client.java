/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rmiservermain;

/**
 *
 * @author kalmi
 */
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

// κλαση του client που συνδέεται στον RMIserver και καλεί απομακρυσμένες μεθόδους
public class Client {

    public static void main(String[] args) {

        try {
            // συνδεση  στο RMI registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // ληψη αντικειμένου remote
            HashTableService service = (HashTableService) registry.lookup("HashTableService");

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("Dwse entoli:");
                System.out.println("1 B G  (insert)");
                System.out.println("2 B    (delete)");
                System.out.println("3 B    (search)");
                System.out.println("0 0    (exit)");

                String input = scanner.nextLine();
                String[] parts = input.split(" ");

                int A = Integer.parseInt(parts[0]);

                if (A == 0) {
                    System.out.println("Eksodos...");
                    break;
                }

                int result = 0;

                if (A == 1) {
                    int B = Integer.parseInt(parts[1]);
                    int G = Integer.parseInt(parts[2]);
                    result = service.insert(B, G);
                } else if (A == 2) {
                    int B = Integer.parseInt(parts[1]);
                    result = service.delete(B);
                } else if (A == 3) {
                    int B = Integer.parseInt(parts[1]);
                    result = service.search(B);
                }

                System.out.println("Apantisi server: " + result);
            }

            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
