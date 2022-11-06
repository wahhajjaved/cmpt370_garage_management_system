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
        employeeData = new HashMap<>();
        shifts = new HashMap<>();
        load();
    }

    public static SerializedDatabase getInstance(){
        if(instance == null){
            new SerializedDatabase();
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
    private static boolean load(){
        try{
            FileInputStream f = new FileInputStream("SerializedDatabase.txt");
            ObjectInputStream i = new ObjectInputStream(f);

            instance = (SerializedDatabase) i.readObject();
            i.close();
            f.close();
            return true;
        }
        catch (FileNotFoundException e){
            return false;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * saves data to disk
     */
    public static boolean save(){
        try{
            FileOutputStream f = new FileOutputStream("SerializedDatabase.txt");
            ObjectOutputStream o = new ObjectOutputStream(f);

            o.writeObject(getInstance());

            o.close();
            f.close();
            return true;
        }
        catch (FileNotFoundException e){
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }





}
