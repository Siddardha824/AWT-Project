import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_management";
        String user = "root";
        String password = "awtproject";
        try{
            Connection connection = DriverManager.getConnection(url, user, password);
            String sql = "SELECT * FROM student";
            PreparedStatement stm = connection.prepareStatement(sql);
            ResultSet result = stm.executeQuery();
            // System.out.println(result.getMetaData());
            while(result.next()) {
                System.out.print("Id: " + result.getInt("ID") + "\t");
                System.out.print("Id: " + result.getString("name")+ "\t");
                System.out.println("Id: " + result.getString("email"));

            }
            

        } catch (SQLException e) {
            System.out.println("Cannot connect to Database");
            e.printStackTrace();
        }
    }
}
