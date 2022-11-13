package model;

import com.mongodb.MongoException;
import com.mongodb.client.*;
import com.mongodb.client.MongoDatabase;
import dataStructures.EmployeeData;
import org.bson.BsonDocument;
import org.bson.BsonInt64;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.io.IOException;
import java.util.List;

/**
 * This class is the interface between the model and the MongoDB database. It handles all communication
 * between the database and the application.
 */
public class Database {
	/**
	 * The connection string for the database
	 */
	private static String connectionString = "mongodb://localhost:27017";

	/**
	 * Name of the database for this application
	 */
	private static String dbName = "gmsDB";

	/**
	 * Name of the collection which stores employee personal data
	 */
	private static String edString = "Employee Data";

	/**
	 * Name of the collection which stores user passwords
	 */
	private static String passString = "Passwords";

	/**
	 * Name of collection which stores the schedules
	 */
	private static String scheduleString = "Schedule";

	/**
	 * A mongo client which connects to the server
	 */
	private static MongoClient mongoClient;

	/**
	 * Connection to a database inside the mongo server
	 */
	private static MongoDatabase database;

	/**
	 * The employee data collection
	 */
	private static MongoCollection<Document> edCollection;

	/**
	 * The schedule collection
	 */
	private static MongoCollection<Document> scheduleCollection;

	/**
	 * The password collection
	 */
	private static MongoCollection<Document> passCollection;

	/**
	 * The server process
	 */
	private static Process server;

	/**
	 * dbpath for the server
	 */
	private static String dbPath = "--dbpath=src/main/resources/database";

	/**
	 * dbpath for the test server
	 */
	private static String testDBPath = "--dbpath=src/test/resources/database";

	/**
	 * mongod path
	 */
	private static String mongodPath = "MongoDB/Server/6.0/bin/mongod.exe";

	private Database() {
	}

	/**
	 * Constructs the instance of this class and sets up the connection to the database server.
	 * This method must be called before any other method of this class is used.
	 * @param mode 0 for normal mode, 1 for unit testing
	 * @return true if everything was initialized. False if an error was encountered during initialization
	 */
	public static boolean init(int mode){
		if(mongoClient != null && database != null && edCollection != null &&
				scheduleCollection != null && passCollection != null )
			return true;

		//start the server
		try {
			if(mode == 1)
			server = server = new ProcessBuilder(mongodPath,
					testDBPath).inheritIO().start();
			else
				server = server = new ProcessBuilder(mongodPath,
						dbPath).inheritIO().start();

		} catch (IOException e) {
			return false;
		}
		System.out.println(server.isAlive());
		//Initialize the fields
		mongoClient = MongoClients.create(connectionString);
		database = mongoClient.getDatabase(dbName);
		edCollection = database.getCollection(edString);
		scheduleCollection = database.getCollection(scheduleString);
		passCollection = database.getCollection(passString);

		//Test the connection and check that all the collections exist
		try{
			Bson command = new BsonDocument("ping", new BsonInt64(1));
			Document commandResult = database.runCommand(command);
			return true;
		}
		catch (MongoException e){
			return false;
		}
	}

	/**
	 * Shuts down the server. Call this method when the application exits.
	 * Blocks until the server has shut down.
	 */
	public static void exit(){
		server.destroy();
		try {
			server.waitFor();
		} catch (InterruptedException e) {
		}
	}


	/**
	 * Gets employee information from the database
	 * @param id IDs of employees whose data needs to be pulled
	 * @return EmployeeData for employee
	 */
	public static EmployeeData getEmployees(String id){
		return null;
	}

	/**
	 * Gets all the employees stored in the database
	 * @return EmployeeData for all employees
	 */
	public static List<EmployeeData> getAllEmployees(){
		return null;
	}


}
