/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;

public class ServeurTcp {

    public static void main(String[] args) {

        try {
            ServerSocket serveur = new ServerSocket(5000);

            System.out.println("Serveur demarre...");
            System.out.println("En attente du client...");

            Socket client = serveur.accept();

            System.out.println("Client connecte !");

            BufferedReader entree = new BufferedReader(
                new InputStreamReader(client.getInputStream())
            );

            PrintWriter sortie = new PrintWriter(
                client.getOutputStream(), true
            );

            String demande = entree.readLine();

            System.out.println("Demande recue : " + demande);

            if ("AFFICHER_STAGIAIRES".equals(demande)) {

                String resultat =
                    StagiaireDAO.afficherStagiairesPourTCP();

                sortie.print(resultat);

                if (!resultat.endsWith("\n")) {
                    sortie.println();
                }

                sortie.println("END");

            } else {

                sortie.println("Commande inconnue.");
                sortie.println("END");
            }

            entree.close();
            sortie.close();
            client.close();
            serveur.close();

            System.out.println("Serveur arrete.");

        } catch (IOException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
