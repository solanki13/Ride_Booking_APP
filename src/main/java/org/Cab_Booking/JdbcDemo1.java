package org.Cab_Booking;
import java.sql.*;
public class JdbcDemo1 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("cl");
            Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/my1", "root", "root");
            Statement st=cn.createStatement();
//PreparedStatement ps=cn.prepareStatement("insert into emp values(?,?)");
//st.executeUpdate("create table emp(eid int(10), ename varchar(22))");
            int a=10;
            String b="rohit";
//st.executeUpdate("insert into emp values(11,'amit')");
            st.executeUpdate("insert into emp values("+a+",'"+b+"')");
            ResultSet rs=st.executeQuery("select * from emp");
            while(rs.next()) {
                System.out.println(rs.getInt(1));
                System.out.println(rs.getString("ename"));
            }
            cn.close();

        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
