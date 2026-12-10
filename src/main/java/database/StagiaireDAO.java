/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

//Stagiaire DAO (Data Access Object) كلاص مسؤولة عن التعامل مع قاعدة البيانات بما فيها إضافةوعرض مع التعديل او الحذف 
package database;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author Bilal
 */
public class StagiaireDAO {
    public static void ajouterStagiaire(
    String nom,
    String prenom,
    String specialite,
    String section,
    String groupe){
String sql = "INSERT INTO stagiaire " + "(nom,prenom,specialite,section,groupe)"+
        "VALUES (?,?,?,?,?)";
    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps= con.prepareStatement(sql)){
        ps.setString(1,nom);
        ps.setString(2,prenom);
        ps.setString(3,specialite);
        ps.setString(4,section);
        ps.setString(5,groupe);
        ps.executeUpdate();
        System.out.println("Stagiaire ajoute!");  
    } catch (SQLException e){
        e.printStackTrace();
        
       }       
    }
// select : Consulter les  Stagiaire  عرض جميع المتربصين الموجودين في قاعدةالبيانات  
public static void afficherStagiaire(){
    String sql="select * from stagiaire";
    Connection con = DatabaseConnection.getConnection();
             if (con == null){
                  System.out.println("Connection impossible!");
                  return;
              }
            try (con;
                  PreparedStatement ps= con.prepareStatement(sql);
                  ResultSet rs =ps.executeQuery()){
                  while (rs.next()){
                  System.out.println("ID:"+ rs.getInt("id"));
                  System.out.println("NOM:"+ rs.getString("nom"));
                  System.out.println("PRENOM:"+ rs.getString("prenom"));
                  System.out.println("SPECIALITE:"+ rs.getString("specialite"));
                  System.out.println("SECTION:"+ rs.getString("section"));
                  System.out.println("GROUPE:"+ rs.getString("GROUPE"));
                  System.out.println("------------------------------------");
                  }
} catch (SQLException e){
    e.printStackTrace();
}
}
// UPDATE method modifierStagiaire تعديل معلومات المتربص في قاعدة البيانات 
public static void modifierStagiaire(String nom , String prenom,String specialite, String section ,String groupe,int id){
    String sql=" UPDATE stagiaire SET " 
            + " nom = COALESCE( ?,nom ),"
            + " prenom = COALESCE (?,prenom),"
            + " specialite = COALESCE (?,specialite),"
            + " section = COALESCE (?,section),"
            + " groupe = COALESCE (?,groupe)"
            + " WHERE id =?";
    Connection con = DatabaseConnection.getConnection();
             if (con == null){
                  System.out.println("Connection impossible!");
                  return;
              }
            try ( PreparedStatement ps= con.prepareStatement(sql)){
                  ps.setString(1, nom);
                  ps.setString(2, prenom);
                  ps.setString(3, specialite);
                  ps.setString(4, section);
                  ps.setString(5, groupe);
                  ps.setInt(6, id);
                  int resultat=ps.executeUpdate();
                  if (resultat>0){
                      System.out.println("Stagiaire modifié!");
                  }else{
                   System.out.println("Stagiaire Introuvable!");
            }
               
} catch (SQLException e){
    e.printStackTrace();
}
}
// Delete حذف متربص
public static void supprimerStagiaire(int id) {

    String sql = "DELETE FROM stagiaire WHERE id = ?";

    Connection con = DatabaseConnection.getConnection();

    if (con == null) {
        System.out.println("Connexion impossible !");
        return;
    }

    try (con;
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        int resultat = ps.executeUpdate();

        if (resultat > 0) {
            System.out.println("Stagiaire supprimé !");
        } else {
            System.out.println("Stagiaire introuvable !");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public static String afficherStagiairesPourTCP() {

    String sql = "SELECT * FROM stagiaire";

    StringBuilder resultat = new StringBuilder();

    Connection con = DatabaseConnection.getConnection();

    if (con == null) {
        return "Erreur de connexion a la base de donnees";
    }

    try (con;
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        boolean existe = false;

        while (rs.next()) {

            existe = true;

            resultat.append("ID: ")
                    .append(rs.getInt("id"))
                    .append("\n");

            resultat.append("NOM: ")
                    .append(rs.getString("nom"))
                    .append("\n");

            resultat.append("PRENOM: ")
                    .append(rs.getString("prenom"))
                    .append("\n");

            resultat.append("SPECIALITE: ")
                    .append(rs.getString("specialite"))
                    .append("\n");

            resultat.append("SECTION: ")
                    .append(rs.getString("section"))
                    .append("\n");

            resultat.append("GROUPE: ")
                    .append(rs.getString("groupe"))
                    .append("\n");

            resultat.append("--------------------\n");
        }

        if (!existe) {
            return "Aucun stagiaire trouve.";
        }

        return resultat.toString();

    } catch (SQLException e) {

        return "Erreur SQL: " + e.getMessage();
    }
}}
