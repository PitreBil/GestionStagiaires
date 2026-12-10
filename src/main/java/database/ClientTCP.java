/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;

public class ClientTCP {

    public static void main(String[] args) {

        try {
            Socket client = new Socket("localhost", 5000);

            BufferedReader entree = new BufferedReader(
                new InputStreamReader(client.getInputStream())
            );

            PrintWriter sortie = new PrintWriter(
                client.getOutputStream(), true
            );

            sortie.println("AFFICHER_STAGIAIRES");

            System.out.println("Liste des stagiaires :");
            System.out.println("----------------------");

            String ligne;

            while ((ligne = entree.readLine()) != null) {

                if (ligne.equals("END")) {
                    break;
                }

                System.out.println(ligne);
            }

            entree.close();
            sortie.close();
            client.close();

        } catch (IOException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }
}