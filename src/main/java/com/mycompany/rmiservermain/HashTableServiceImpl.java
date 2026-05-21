/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rmiservermain;

/**
 *
 * @author kalmi
 */
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

// Η κλάση  υλοποιεί το Interface HashTableService
// Περιέχει τον πίνακα key-value και τις μεθόδους insert, delete, search
public class HashTableServiceImpl extends UnicastRemoteObject implements HashTableService {

    // Πίνακας κατακερματισμού κοινως για όλους τους clinets
    private HashMap<Integer, Integer> hashTable;

    
    protected HashTableServiceImpl() throws RemoteException {
        super();  // Απαραίτητο για RMI
        hashTable = new HashMap<>(1 << 20); //  2^20 μεγεθος συμφωνα με την εργασια
    }

    @Override
    public int insert(int B, int G) throws RemoteException {
        if (!hashTable.containsKey(B)) {
            hashTable.put(B, G);
            return 1; // επιτυχία
        } else {
            return 0; // αποτυχία
        }
    }

    @Override
    public int delete(int B) throws RemoteException {
        if (hashTable.containsKey(B)) {
            hashTable.remove(B);
            return 1;
        } else {
            return 0;
        }
    }

    @Override
    public int search(int B) throws RemoteException {
        return hashTable.getOrDefault(B, 0);
    }
}
