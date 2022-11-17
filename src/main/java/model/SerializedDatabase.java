package model;

import dataStructures.EmployeeData;
import dataStructures.Shift;
import interfaces.Database;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public final class SerializedDatabase implements Database, Serializable {

	private static SerializedDatabase instance;
	private static Map<String,EmployeeData> employeeData;
	private  static Map<String, ArrayList<Shift>> shifts;
	private  static String employeeDataPath = "src/test/resources/employeeData.txt";
	private  static String shiftsPath = "src/test/resources/shifts.txt";


	private SerializedDatabase() {
		employeeData = new HashMap<>();
		shifts = new HashMap<>();
		load();
	}

	public static SerializedDatabase getInstance(){
		if(instance == null){
			instance = new SerializedDatabase();
		}
		return instance;
	}

	public Map<String,EmployeeData> getEmployeeData() {
		return employeeData;
	}

	public Map<String, ArrayList<Shift>> getShifts() {
		return shifts;
	}

	/**
	 * Loads data from disk
	 */
	private static boolean load() {
		File f = new File(employeeDataPath);
		if(f.exists()) {
			try {
				// load employee data
				Scanner scanner = new Scanner(f);
				while (scanner.hasNext()) {
					String id;
					String firstName;
					String midName;
					String lastName;
					String phone;
					String email;
					String dob;
					String sin;
					String employeeType;

					id = scanner.useDelimiter(":").next();
					scanner.useDelimiter(",").next();
					firstName = scanner.useDelimiter(",").next();
					midName = scanner.useDelimiter(",").next();
					lastName = scanner.useDelimiter(",").next();
					phone = scanner.useDelimiter(",").next();
					email = scanner.useDelimiter(",").next();
					dob = scanner.useDelimiter(",").next();
					sin = scanner.useDelimiter(",").next();
					scanner.useDelimiter(".").next();
					employeeType = scanner.useDelimiter("\n").next();
					scanner.useDelimiter(".").next();

					employeeData.put(id, new EmployeeData(id, firstName, midName,
							lastName, phone, email, dob, sin, employeeType));
				}
				scanner.close();
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		}

		f = new File(shiftsPath) ;
		if(f.exists()) {
			//load shifts
			try {
				Scanner scanner = new Scanner(new File(shiftsPath));

				while (scanner.hasNext()) {
					String id;
					String date;
					String startTime;
					String endTime;

					Scanner lineScanner = new Scanner(scanner.nextLine());
					id = lineScanner.useDelimiter(":").next();
					while (lineScanner.hasNext()) {
						lineScanner.useDelimiter(".").next();
						date = lineScanner.useDelimiter(",").next();
						lineScanner.useDelimiter(".").next();
						startTime = lineScanner.useDelimiter(",").next();
						lineScanner.useDelimiter(".").next();
						endTime = lineScanner.useDelimiter(";").next();

						if (!shifts.containsKey(id)) {
							shifts.put(id, new ArrayList<>());
						}
						shifts.get(id).add(new Shift(LocalDate.parse(date), LocalDateTime.parse(startTime),
								LocalDateTime.parse(endTime)));
					}
					lineScanner.close();
				}
				scanner.close();
			}
			catch(FileNotFoundException e){
				e.printStackTrace();
				return false;
			}
		}

		return true;
	}


		/**
	 * saves data to disk
	 */
	public static boolean save(){
		try{
			// save employee data
			FileWriter fw = new FileWriter("src/test/resources/employeeData.txt");
			PrintWriter pw = new PrintWriter(fw);
			for(String k : employeeData.keySet()){
				pw.printf("%s:%s\n", k, employeeData.get(k).toString());
			}
			pw.close();
			fw.close();

			//save shifts
			fw = new FileWriter("src/test/resources/shifts.txt");
			pw = new PrintWriter(fw);
			for(String k : shifts.keySet()){
				pw.printf("%s:", k);
				for(Shift s : shifts.get(k)){
					pw.printf("%s;",s);
				}
				pw.printf("\n");
			}
			pw.close();
			fw.close();
			return true;
		}
		catch (FileNotFoundException e){
			return false;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * for unit testing the load function.
	 */
	public static void resetDB(){
		instance = null;

	}
}

