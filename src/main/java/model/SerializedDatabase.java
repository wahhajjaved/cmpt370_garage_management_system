package model;

import dataStructures.EmployeeData;
import dataStructures.Shift;
import interfaces.Database;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class SerializedDatabase implements Database, Serializable {

    private static SerializedDatabase instance;
    private Map<String,EmployeeData> employeeData;
    private Map<String, ArrayList<Shift>> shifts;

    private SerializedDatabase() {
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
    private boolean load(){
        try{
            FileInputStream ef = new FileInputStream("employeeData.txt");
            ObjectInputStream i1 = new ObjectInputStream(ef);

            employeeData = (Map<String, EmployeeData>) i1.readObject();
            i1.close();
            ef.close();
        }
        catch (FileNotFoundException e){
            employeeData = new HashMap<>();
            shifts = new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }

        try{
            FileInputStream sf = new FileInputStream("shifts.txt");
            ObjectInputStream si = new ObjectInputStream(sf);

            shifts = (Map<String, ArrayList<Shift>>) si.readObject();
            si.close();
            sf.close();
        }
        catch (FileNotFoundException e){
            shifts = new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * saves data to disk
     */
    public boolean save(){
        try{
            FileOutputStream ef = new FileOutputStream("employeeData.txt");
            ObjectOutputStream eo = new ObjectOutputStream(ef);
            FileOutputStream sf = new FileOutputStream("shifts.txt");
            ObjectOutputStream so = new ObjectOutputStream(sf);

            eo.writeObject(employeeData);
            so.writeObject(shifts);

            eo.close();
            ef.close();
            sf.close();
            so.close();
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

