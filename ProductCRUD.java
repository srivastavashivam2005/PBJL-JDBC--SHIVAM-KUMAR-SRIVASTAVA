import java.sql.*;
import java.util.*;

public class ProductCRUD {
    static String url = "jdbc:mysql://localhost:3306/testdb";
    static String user = "root";
    static String password = "yourpassword";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {
            con.setAutoCommit(false);
            while (true) {
                System.out.println("\n1.Insert 2.View 3.Update 4.Delete 5.Exit");
                int ch = sc.nextInt();
                if (ch == 5) break;
                switch (ch) {
                    case 1:
                        System.out.print("Enter ProductID, Name, Price, Quantity: ");
                        int id = sc.nextInt(); String name = sc.next(); double price = sc.nextDouble(); int qty = sc.nextInt();
                        PreparedStatement ps1 = con.prepareStatement("INSERT INTO Product VALUES(?,?,?,?)");
                        ps1.setInt(1, id); ps1.setString(2, name); ps1.setDouble(3, price); ps1.setInt(4, qty);
                        ps1.executeUpdate(); con.commit(); break;
                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM Product");
                        while (rs.next()) System.out.println(rs.getInt(1)+" | "+rs.getString(2)+" | "+rs.getDouble(3)+" | "+rs.getInt(4));
                        break;
                    case 3:
                        System.out.print("Enter ProductID to update and new price: ");
                        id = sc.nextInt(); price = sc.nextDouble();
                        PreparedStatement ps2 = con.prepareStatement("UPDATE Product SET Price=? WHERE ProductID=?");
                        ps2.setDouble(1, price); ps2.setInt(2, id);
                        ps2.executeUpdate(); con.commit(); break;
                    case 4:
                        System.out.print("Enter ProductID to delete: ");
                        id = sc.nextInt();
                        PreparedStatement ps3 = con.prepareStatement("DELETE FROM Product WHERE ProductID=?");
                        ps3.setInt(1, id);
                        ps3.executeUpdate(); con.commit(); break;
                    default: System.out.println("Invalid choice");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
