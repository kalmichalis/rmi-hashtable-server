/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rmiservermain;

/**
 *
 * @author kalmi
 */
import java.rmi.Remote;
import java.rmi.RemoteException;

// Interface για το RMI server
// οριζουμε τις απομακρυσμένες μεθόδους που μπορούν να καλέσουν οι clients
public interface HashTableService extends Remote {

    // Εισαγωγή στοιχείου B, G
    int insert(int B, int G) throws RemoteException;

    // Διαγραφή στοιχείου με κλειδί B
    int delete(int B) throws RemoteException;

    // Αναζήτηση στοιχείου με κλειδί B
    int search(int B) throws RemoteException;
}
