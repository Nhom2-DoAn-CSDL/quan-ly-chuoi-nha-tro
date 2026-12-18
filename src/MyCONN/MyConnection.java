package MyCONN;
import java.sql.Connection;
import java.sql.DriverManager;


public class MyConnection {
     private  static final String SEVER = "localhost";
     private  static final String DATABASE= "QuanLyChuoiNhaTro";
     private  static final String   USER="sa";
   private static final String   PASSWORD="27122006";
    private static final String URL="jdbc:sqlserver://"+SEVER+":1433;"
           + "databaseName="+DATABASE+";"
            + " encrypt = true ;trustServerCertificate=true;";
    public static Connection getConnection(){
        Connection conn = null;
        try { Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(URL,USER,PASSWORD);
        } catch ( Exception e){
            e.printStackTrace();
        }
        return conn;
    }
  
    public static void main(String[]args){
        Connection conn = MyConnection.getConnection();
        if(conn!=null){
            System.out.println("Đã kết nối thành công");
            
        }
        else {
            System.out.println("Thất bại");
        }
}
}