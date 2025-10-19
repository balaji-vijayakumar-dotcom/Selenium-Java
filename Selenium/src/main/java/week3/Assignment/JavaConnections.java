package week3.Assignment;

public class JavaConnections extends MySqlConnection {

	public void executeQuery(String query) {

		System.out.println("Executing query: " + query);
	}
	
	 public static void main(String[] args) {
	        
	        JavaConnections javaConnections = new JavaConnections();

	   
	        javaConnections.connect();
	        
	        javaConnections.executeUpdate("UPDATE users SET name = 'John' WHERE id = 1");

	        javaConnections.executeQuery("SELECT * FROM users");

	        javaConnections.disconnect();
	    }

	@Override
	public int executeUpdate() {
		// TODO Auto-generated method stub
		return 0;
	}

}
