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
	 * mongod path
	 */
	private static String mongodPath = "MongoDB/Server/6.0/bin/mongod.exe";

	private Database() {
	}

	/**
	 * Sets up the connection to the local database server.
	 * This method must be called before any other method of this class is used.
	 * @param path determines which database to connect to. A null value connects to the default database
	 *             at src/main/resources/database
	 * @precon path must point to an existing folder
	 * @postcon the database server has been started on localhost
	 * @return true if everything was initialized. False if an error was encountered during initialization
	 */
	public static boolean init(String path){
		if(mongoClient != null && database != null && edCollection != null &&
				scheduleCollection != null && passCollection != null )
			return true;

		//start the server
		try {
			if(path != null)
			server = new ProcessBuilder(mongodPath,
					"--dbpath="+path).inheritIO().start();
			else
				server = new ProcessBuilder(mongodPath,
						dbPath).inheritIO().start();

		} catch (IOException e) {
			return false;
		}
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
	 * @precon server is running
	 * @postcon server process has terminated
	 * @throws IllegalStateException if called before the server has been started	 *
	 */
	public static void exit(){
		server.destroy();
		try {
			server.waitFor();
		} catch (InterruptedException e) {
		}
		mongoClient = null;
		database = null;
		edCollection = null;
		scheduleCollection = null;
		passCollection = null;
	}

	/**
	 * Stores an employee's information into the database. If the employee id already exists in the database
	 * then this method will overwrite the stored data with the given data
	 * @param employee employee information which will be stored in the database
	 * @precon database has been initialized, parameters are not null
	 * @postcon employee information has been stored in the database
	 * @return false if an error was encountered. True otherwise
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if parameter is null
	 */
	public static boolean updateEmployee(EmployeeData employee){
		return false;

}
	/**
	 * Gets an employee's information from the database
	 * @param id ID of employee whose data needs to be pulled
	 * @precon database has been initialized, parameters are not null
	 * @postcon employee data has been retrieved from the database and the database has not been modified
	 * @return information associated with the id. If a given id was not found in the database, then null
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if parameter is null or empty string
	 */
	public static EmployeeData readEmployee(String id){
		return null;
	}

	/**
	 * Removes all information associated with the given id from the database. Should never need to use.
	 * @param id id of the employee
	 * @precon database has been initialized, id is not null or empty
	 * @poscon Employee's personal information and past and future schedule have been removed from the database
	 * @return false if an error was encountered, true otherwise
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if parameter is null or empty string
	 */
	public static boolean deleteID(String id){
		return false;
	}

	/**
	 * Gets all the employees stored in the database
	 * @return EmployeeData for all employees
	 */
	public static List<EmployeeData> getAllEmployees(){
		return null;
	}


}
