package week3.Assignment;

public class JavaConnection {

	public void connect() {

		System.out.println("Connecting to the database...");

	}

	public void disconnect() {

		System.out.println("Disconnecting from the database...");

	}

	public int executeUpdate() {
		System.out.println("Executing update query...");
		int rowsAffected = 0;
		return rowsAffected;
	}

	public static void main(String[] args) {

		JavaConnection javaConnection = new JavaConnection();

		javaConnection.connect();

		int rowsAffected = javaConnection.executeUpdate();
		System.out.println("Rows affected: " + rowsAffected);

		javaConnection.disconnect();

	}

}
