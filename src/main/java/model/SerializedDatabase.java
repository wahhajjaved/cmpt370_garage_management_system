package model;

import dataStructures.EmployeeData;
import dataStructures.Shift;
import interfaces.Database;

import java.io.*;
import java.util.ArrayList;

public final class SerializedDatabase implements Database, Serializable {

    private static SerializedDatabase instance;
    private ArrayList<EmployeeData> employeeData;
    private ArrayList<Shift> shifts;

    private SerializedDatabase() {
        employeeData = new ArrayList<>();
        shifts = new ArrayList<>();
        load();
    }

    public static SerializedDatabase getInstance(){
        if(instance == null){
            instance = new SerializedDatabase();
        }
        return instance;
    }

    public ArrayList<EmployeeData> getEmployeeData() {
        return employeeData;
    }

    public ArrayList<Shift> getShifts() {
        return shifts;
    }

    /**
     * Loads data from disk
     */
    private void load(){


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
