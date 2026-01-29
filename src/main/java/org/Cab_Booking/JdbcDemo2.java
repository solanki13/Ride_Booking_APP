package org.Cab_Booking;
import java.sql.*;
public class JdbcDemo2 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/my1", "root", "root");
//Statement st=cn.createStatement();
            PreparedStatement ps=cn.prepareStatement("insert into user values(?,?)");
            ps.setString(1,"abc@123");
            ps.setString(2, "amit123");
            ps.executeUpdate();
            ResultSet rs=ps.executeQuery("select * from user");
            while(rs.next()) {
                System.out.println(rs.getString(1));
                System.out.println(rs.getString(2));
            }
            cn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

