package week3.Assignment;

public interface DatabaseConnections {
	
	public void connect();
    public void disconnect();
    public void executeUpdate(String query);

}
