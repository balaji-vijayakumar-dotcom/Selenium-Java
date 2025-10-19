package week3.Assignment;

public abstract class MySqlConnection implements DatabaseConnection {

	public void connect() {

		System.out.println("Connected to MySQL database");
	}

	public void disconnect() {

		System.out.println("Disconnected from MySQL database");
	}

	public void executeUpdate(String query) {

		System.out.println("Executing update query: " + query);

	}

	public abstract void executeQuery(String query);

}
