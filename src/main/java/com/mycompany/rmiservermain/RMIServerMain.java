/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rmiservermain;

/**
 *
 * @author kalmi
 */
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

// ειναι η κλαση του server που δέχεται τον client
public class RMIServerMain {

    public static void main(String[] args) {
        try {
            // δημιουργια αντικειμενου server
            HashTableServiceImpl service = new HashTableServiceImpl();

            //  RMI registry στην port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // καταχωρηση αντικειμένου με όνομα HashTableService
            registry.rebind("HashTableService", service);

            System.out.println("HashTableService sundethike sth  registry");
            System.out.println("Server einai etoimos...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
