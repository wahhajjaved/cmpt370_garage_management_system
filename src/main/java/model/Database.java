package model;

import Codecs.DatabaseCodecProvider;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoException;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import dataStructures.EmployeeData;
import dataStructures.Shift;
import dataStructures.Shiftv2;
import org.bson.BsonDocument;
import org.bson.BsonInt64;
import org.bson.Document;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.conversions.Bson;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

import static com.mongodb.client.model.Filters.eq;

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
	private static MongoCollection<Shiftv2> scheduleCollection;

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

		CodecRegistry codecRegistry = CodecRegistries.fromRegistries(
				CodecRegistries.fromProviders(new DatabaseCodecProvider()),
				MongoClientSettings.getDefaultCodecRegistry() );

		//Initialize the fields
		database = mongoClient.getDatabase(dbName);
		edCollection = database.getCollection(edString, EmployeeData.class)
				.withCodecRegistry(codecRegistry);
		scheduleCollection = database.getCollection(scheduleString, Shiftv2.class)
				.withCodecRegistry(codecRegistry);;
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
		Bson filter = Filters.eq("id", employee.getId());
		ReplaceOptions replaceOptions = new ReplaceOptions().upsert(true);
		UpdateResult result = Database.edCollection.replaceOne(filter,employee,replaceOptions);
		System.out.println("\n\n" + result + "\n\n");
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
	//TODO change to get information about multiple employees at once
	// public static Map<String id, List<EmployeeData> readEmployee(List<String id>, List<String> fields)
	public static EmployeeData readEmployee(String id){
		//precons
		if(Database.mongoClient == null || Database.database == null || Database.edCollection == null ||
				Database.scheduleCollection == null || Database.passCollection == null ||
				Database.server == null || !server.isAlive() )
			throw new IllegalStateException("Call Database.init() before calling this method");
		if(id == null || id.trim().isEmpty())
			throw new IllegalArgumentException("id invalid");

		EmployeeData ed = edCollection.find(eq("id", id)).first();

		return ed;
	}

	public static List<EmployeeData> readAllEmployees(){
		//precons
		if(Database.mongoClient == null || Database.database == null || Database.edCollection == null ||
				Database.scheduleCollection == null || Database.passCollection == null ||
				Database.server == null || !server.isAlive() )
			throw new IllegalStateException("Call Database.init() before calling this method");


		List<EmployeeData> employeeDataList = new ArrayList<>();
		edCollection.find().into(employeeDataList);
		return employeeDataList;
	}

	/**
	 * Gets the shifts for employees
	 * empty id list gets shifts for all employees
	 * @param ids the id of the employees
	 * @param start the start date of the query range
	 * @param end the end date of the query range
	 * @precon database has been initialized, start and end are not null
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if any parameters are null
	 * @return a list of shifts that for the requested employees
	 * 			missing ids in the result mean no shifts for that id were found
	 */
	public static List<Shiftv2> readShifts(List<String> ids, LocalDate start, LocalDate end){
		if(Database.mongoClient == null || Database.database == null || Database.edCollection == null ||
				Database.scheduleCollection == null || Database.passCollection == null ||
				Database.server == null || !server.isAlive() )
			throw new IllegalStateException("Call Database.init() before calling this method");
		if(ids == null || start == null || end == null)
			throw new IllegalArgumentException("invalid parameters");

		List<Shiftv2> shifts = new ArrayList<>();
		MongoIterable<Shiftv2> findIterable;
		//run the query
		Bson filter = Filters.and(
				Filters.gte("date", start.toString()),
				Filters.lte("date", end.toString()));
		findIterable = scheduleCollection.find(filter);

		if(ids.isEmpty()) {
			findIterable.into(shifts);
		}
		else {
			for(Shiftv2 s : findIterable) {
				if(ids.contains(s.getId()))
					shifts.add(s);
				}
			}
		return shifts;
	}

	/**
	 * Adds shifts to the database
	 * @param shifts shifts to add into the database.
	 * @precon database has been initialized, shifts is not null or empty
	 * @postcon the new shifts have been upserted in the database
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if shifts is null or empty
	 * @return true if the data was inserted
	 */
	public static boolean updateShifts(List<Shiftv2> shifts){
		if(Database.mongoClient == null || Database.database == null || Database.edCollection == null ||
				Database.scheduleCollection == null || Database.passCollection == null ||
				Database.server == null || !server.isAlive() )
			throw new IllegalStateException("Call Database.init() before calling this method");
		if(shifts == null || shifts.isEmpty() )
			throw new IllegalArgumentException("invalid parameters");

		for(Shiftv2 shift : shifts){
			Bson filter =  Filters.and(Arrays.asList(
					Filters.and(Filters.eq("id", shift.getId()),
					Filters.eq("date", shift.getStartTime().toLocalDate().toString()))));

			//Bson f1 = Filters.eq("id", shift.getId());
			//Bson f2 = Filters.eq("date", shift.getStartTime().toLocalDate().toString());


			ReplaceOptions replaceOptions = new ReplaceOptions().upsert(true);
			UpdateResult result = Database.scheduleCollection.replaceOne(filter,shift,replaceOptions);
			System.out.println("\n\n" + result + "\n\n");
		}

		return true;
	}


	/**
	 * deletes all shifts for particular employees for the specified dates
	 * to delete all shifts between the specified date, pass an empty id list
	 * @param ids the ids of the employees
	 * @param start start date of the query
	 * @param end end date of the query
	 * @precon database has been initialized, parameters are not null,
	 * @postcon shifts for the employee between the start and end dates, inclusive, have deleted
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if any parameters are null
	 * @return false if an error was encountered
	 */
	public static boolean deleteShifts(List<String> ids, LocalDate start, LocalDate end){
		if(Database.mongoClient == null || Database.database == null || Database.edCollection == null ||
				Database.scheduleCollection == null || Database.passCollection == null ||
				Database.server == null || !server.isAlive() )
			throw new IllegalStateException("Call Database.init() before calling this method");
		if(ids == null || start == null || end == null )
			throw new IllegalArgumentException("invalid parameters");

		if(ids.isEmpty()){
			Bson filter =  Filters.and(Arrays.asList(
					Filters.and(
							Filters.gte("date", start.toString()),
							Filters.lte("date", end.toString())
					)));
			//ReplaceOptions replaceOptions = new ReplaceOptions().upsert(true);
			DeleteResult result = Database.scheduleCollection.deleteMany(filter);
			System.out.println("\n\n" + result + "\n\n");
		}
		else{
			for(String id : ids){
				Bson filter =  Filters.and(Arrays.asList(
						Filters.and(
								Filters.eq("id", id),
								Filters.gte("date", start.toString()),
								Filters.lte("date", end.toString()))));

				//ReplaceOptions replaceOptions = new ReplaceOptions().upsert(true);
				DeleteResult result = Database.scheduleCollection.deleteOne(filter);
				System.out.println("\n\n" + result + "\n\n");
			}
		}

		return true;
	}


	/*******************************************************************************************
	 * 			LEFT OVER METHODS. UNLIKELY TO BE IMPLEMENTED
	 ******************************************************************************************/

	/**
	 * deletes all shifts between the specified dates inclusively
	 * @param start start date of the query
	 * @param end end date of the query
	 * @precon database has been initialized, id is not null,
	 * @postcon shifts for all employees between the start and end dates, inclusive,
	 * 		have been deleted
	 * 		valid start and null end will delete shifts only on the start date
	 * 		null start and null end deletes all shifts for the current week
	 * 		null start and valid end deletes all shifts from the current date upto end
	 * @throws IllegalStateException if called before the server has been started
	 * @throws IllegalArgumentException if shifts is null
	 * @return
	 */
	public static boolean deleteShifts(LocalDate start, LocalDate end){
		return false;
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

	/**
	 * Gets all the scheduled shifts between the given time frame.
	 * null values for start and end will get shifts for the current week.
	 * valid start and null end get shifts between start and start + 1 week inclusive
	 * null start and valid end gets all shifts between today and end inclusive
	 * @param start start date of the query range
	 * @param end end date of the query range
	 * @precon database has been initialized.
	 * @throws IllegalStateException if called before the server has been started
	 * @return a map where the key is a date, and the value is a list
	 * 			of all shifts scheduled for that day
	 */
	public static Map<LocalDate,List<Shift>> getShifts(LocalDate start, LocalDate end){
		return null;
	}


}
