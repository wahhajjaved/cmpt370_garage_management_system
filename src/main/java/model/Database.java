package model;

import com.mongodb.MongoClient;
import dataStructures.EmployeeData;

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
	private static String EDCollection = "Employee Data";

	/**
	 * Name of the collection which stores user passwords
	 */
	private static String passCollection = "Passwords";

	/**
	 * Name of collection which stores the schedules
	 */
	private static String scheduleCollection = "Schedule";

	/**
	 * A mongo client which connects to the server
	 */
	private static MongoClient mongoClient;

	/**
	 * Connection to a database inside the mongo server
	 */
	private static Database database;


	private Database() {
	}

	/**
	 * Gets employee information from the database
	 * @param id IDs of employees whose data needs to be pulled
	 * @return EmployeeData for employee
	 */
	public static EmployeeData getEmployees(String id){


	}

	/**
	 * Gets all the employees stored in the database
	 * @return EmployeeData for all employees
	 */
	public static List<EmployeeData> getAllEmployees(){

	}


}
