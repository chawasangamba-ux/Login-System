import java.sql.*;
public class MYJDBC {
    public static boolean register(String username,String password) {
        try {
            if(!CheckUser(username)){
            Connection connection = DriverManager.getConnection(Constants.DB_URL,
                    Constants.DB_USERNAME, Constants.DB_PASSWORD);
            PreparedStatement insertUser = connection.prepareStatement(
                    "INSERT INTO "+ Constants.DB_USER_TABLE_NAME +"(username, password)"
                        + "VALUES(?, ?)");

            insertUser.setString(1, username);
            insertUser.setString(2, password);
            insertUser.executeUpdate();
            return true;
            }

    }catch(SQLException e){
           e.printStackTrace();
        }
        return false;
    }
    public static boolean CheckUser(String username){
        try {
            Connection connection = DriverManager.getConnection(Constants.DB_URL,
                    Constants.DB_USERNAME, Constants.DB_PASSWORD);
            PreparedStatement CheckUserExists = connection.prepareStatement(
                    "SELECT * FROM "+ Constants.DB_USER_TABLE_NAME +
                            " WHERE USERNAME = ?"
            );
         CheckUserExists.setString(1,username);
         ResultSet resultSet = CheckUserExists.executeQuery();
         if(!resultSet.isBeforeFirst()){
             return false;
         }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return true;
    } public static boolean ValidateLogin(String username,String password) {
        try {
            Connection connection = DriverManager.getConnection(Constants.DB_URL,
                    Constants.DB_USERNAME, Constants.DB_PASSWORD);
            PreparedStatement validateUser = connection.prepareStatement(
                    "SELECT * FROM " + Constants.DB_USER_TABLE_NAME +
                            " WHERE USERNAME = ? AND PASSWORD = ?" );
            validateUser.setString(1, username);
            validateUser.setString(2, password);
            ResultSet resultSet = validateUser.executeQuery();
            if(!resultSet.isBeforeFirst()){
                return false;
            }

        } catch (SQLException e) {
               e.printStackTrace();
        }
        return true;
    }
}
