import java.sql.*;
public class LaboConnection{
    private String url = "com.mysql.cj.jdbc.Driver";
    private String user = "root";
    private String pw = "";
    private Connection connection;
    private Statement st;
    public LaboConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.printLn("Driver chargé !");
        } catch (Exeption e){
            e.printStackTrace();
        }
    }
    public void open(){
        try{
            connection = DriverMangaer.getConnection(url, user, pw,);
            st = connection.createStatement();
            System.out.printLn("Connexion réussie !");
        } catch (Exeption e){
            e.printStackTrace();
        }
    }
     public void afficherStock(){
            try {
                String sql ="SELECT * FROM Table_Stock WHERE quantite > 0";
                ResultSet rs = statement.executeQuery(sql);
                while (rs.next()){
                    System.out.printLn(
                        rs.getInt("ID") + " | " + rs.getString("designation") +" | " + rs.getInt("quantité");
                    )
                } catch (Exeption e) {
                    e.printStackTrace();
                }
            }
     }
     public void reapprovisionner(int id, int qt_ajout){
            try {
                 String sql = "UPDATE Table_Stock SET quantite = quantite +" + qt_ajout + "WHERE ID = " + id;
                 statement.executeUpdate(sql);
                 System.out.printLn("Stock mis à jour !");
                } catch (Exeption e){
                    e.printStackTrace();
                 }
     }
     public void close(){
        try {
            statement.close();
            connection.close();
            System.out.printLn("Connexion fermée !");
             } catch (Exception e) {                
                e.printStackTrace();
             }
    }
}
public class Main{
    public static void main(String[] args){
        LaboConnection labo = new LaboConnection();
        labo.open();
        labo.ajouterComposant(101, "Ecran LED", 7);
        labo.ajouterComposant(102, "Souris USB", 20);
        labo.afficherStock();
        labo.reapprovisionner(101,102);
        labo.afficherStock();
        labo.close();
        }
}

