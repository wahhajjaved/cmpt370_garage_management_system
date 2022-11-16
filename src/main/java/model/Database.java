package model;

import Codecs.EmployeeDataCodec;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoException;
import com.mongodb.client.*;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.UpdateOptions;
import dataStructures.EmployeeData;
import org.bson.BsonDocument;
import org.bson.BsonInt64;
import org.bson.Document;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;
import org.bson.conversions.Bson;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.mongodb.client.model.Filters.eq;
import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;

/**
 * This class is the interface between the model and the MongoDB database. It handles all communication
 * between the database and the application.
 */
public class Database {
	/**
	 * The connection string for the database
	 */
	private static ConnectionString connectionString = new ConnectionString("mongodb://localhost:27017");
	//private static String connectionString = "mongodb://localhost:27017";

	/**
	 * Name of the database for this application
	 */
	private static String dbName = "gmsDB";

	/**
	 * Name of the collection which stores employee personal data
	 */
	private static String edString = "Employees";

	/**
	 * Name of the collection which stores user passwords
	 */
	private static String passString = "Passwords";

	/**
	 * Name of collection which stores the schedules
	 */
	private static String scheduleString = "Schedules";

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
	private static MongoCollection<EmployeeData> edCollection;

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
	 * Config file for the server
	 */
	private static String dbConfigPath = "src/main/resources/dbConfig.cfg";

	/**
	 * mongod path
	 */
	private static String mongodPath = "MongoDB/Server/6.0/bin/mongod.exe";

	private Database() {
	}


	private static Map<String, Object> toMap(EmployeeData employeeData){
		Map<String, Object> map = new HashMap<>();
		map.put("id", employeeData.getId());
		map.put("firstName", employeeData.getFirstName() );
		map.put("midName", employeeData.getMidName() );
		map.put("lastName", employeeData.getLastName() );
		map.put("phone", employeeData.getPhone() );
		map.put("email", employeeData.getEmail() );
		map.put("dob", employeeData.getDob().toString() );
		map.put("sin", employeeData.getSin() );
		map.put("employeeType", employeeData.getEmployeeType() );
		return map;

	}

	/**
	 * Sets up the connection to the local database server.
	 * This method must be called before any other method of this class is used.
	 * @param path the path to the mongod config file. A null value connects to the default
	 *             config file src/main/resources/dbConfig.cfg
	 * @precon  the mongod config file is valid
	 * @postcon the database server has been started using the settings in the given config file
	 * @return true if everything was initialized and the database ping was successful.
	 * 		   False if an error was encountered during initialization
	 */
	public static boolean init(String path){
		if(mongoClient != null && database != null && edCollection != null &&
				scheduleCollection != null && passCollection != null )
			return true;

		//start the server
		try {
			if(path != null)
			server = new ProcessBuilder(mongodPath,
					"-f", path).inheritIO().start();
			else
				server = new ProcessBuilder(mongodPath,
						"-f", dbConfigPath).inheritIO().start();

		} catch (IOException e) {
			return false;
		}

		mongoClient = MongoClients.create(connectionString);

		//Initialize the fields
		database = mongoClient.getDatabase(dbName);
		edCollection = database.getCollection(edString, EmployeeData.class)
				.withCodecRegistry(CodecRegistries.fromCodecs(new EmployeeDataCodec()));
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
	 * @throws IllegalStateException if called before the server has been started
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
		//precons
		if(Database.mongoClient == null || Database.database == null || Database.edCollection == null ||
				Database.scheduleCollection == null || Database.passCollection == null ||
				Database.server == null || !server.isAlive() )
			throw new IllegalStateException("Call Database.init() before calling this method");
		if(employee == null)
			throw new IllegalArgumentException("Employee null");

		//upsert the document
		Document filter = new Document();
		filter.append("id", employee.getId());
		Document updates = (Document)(toMap(employee));

		Document document = new Document(toMap(employee));
		System.out.println(Database.edCollection.updateOne(eq("id",
						employee.getId()),document ,
						new UpdateOptions().upsert(true)));
		return true;



}
	/**
	 * Gets an employee's information from the database
	 * @param id ID of employee whose data needs to be pulled
	 * @precon database has been initialized, id is not null, id is not empty
	 * @postcon employee data has been retrieved from the database and the database has not been modified
	 * @return information associated with the id. If a given id was not found in the database, then null
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if parameter is null or empty string
	 */
	public static EmployeeData readEmployee(String id){
		//precons
		if(Database.mongoClient == null || Database.database == null || Database.edCollection == null ||
				Database.scheduleCollection == null || Database.passCollection == null ||
				Database.server == null || !server.isAlive() )
			throw new IllegalStateException("Call Database.init() before calling this method");
		if(id == null || id.trim().isEmpty())
			throw new IllegalArgumentException("id invalid");

		//query database
		Document document  = Database.database.getCollection("Employees").find(eq("id", id)).first();
		if(document == null)
			return null;

		EmployeeData ed = new EmployeeData(
				document.get("id", String.class),
				document.get("firstName", String.class),
				document.get("midName", String.class) == null ? "" : document.get("midName", String.class),
				document.get("lastName", String.class),
				document.get("phone", String.class),
				document.get("email", String.class) == null ? "" : document.get("email", String.class),
				document.get("dob", String.class),
				document.get("sin", String.class),
				document.get("employeeType", String.class));
		return ed;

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
