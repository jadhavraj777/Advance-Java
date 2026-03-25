
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcCRUDDemo {

	
	//DB Connection details
	
//	static final String URL = "jdbc:mysql//localhost:3306//jdbc_demo";
	static final String URL = "jdbc:mysql://localhost:3306/jdbc_demo";
	static final String USER = "root";
	static final String PASSWORD = "rajsql@123";
	
	
	public static void main(String[]args) {
		
		try {
			
			//1. LOAD  DRIVER (Optional)
//			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2. Establish Connection
			
			Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
			
			
			//CREATE (Insert)
			
			String insertQuery = "INSERT INTO student(name, email) VALUES(?,?)";
			PreparedStatement ps = con.prepareStatement(insertQuery);
			ps.setString(1, "abhishek");
			ps.setString(2, "abhishek12@gmail.com");
			ps.executeUpdate();
			System.out.println("Inserted successfully");
			
			
			//READ(Select)
			
			String selectQuery = "SELECT * FROM student";
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(selectQuery);
			
			System.out.println("\nStudent Records: ");
			while(rs.next()) {
				System.out.println(
						rs.getInt("id")+ " | "+
						rs.getString("name")+ " | "+
						rs.getString("email")
						);
			}
			
			
			//UPDATE
			
			String updateQuery = "UPDATE student SET email=? WHERE id=?";
			PreparedStatement ps2 = con.prepareCall(updateQuery);
			ps2.setString(1, "abhi123@gmail.com");
			ps2.setInt(2, 1);
			ps2.executeUpdate();
			System.out.println("\nUpdated successfully");
			
			
			//DELETE
			
			String deleteQuery = "DELETE FROM student WHERE id=?";
			PreparedStatement ps3 = con.prepareStatement(deleteQuery);
			ps3.setInt(1, 1);
			ps3.executeUpdate();
			System.out.println("Deleted successfully");
			
			
			//Close
			con.close();
			
			
			
			
			con.close();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
