package model;

import dataStructures.EmployeeData;
import dataStructures.Shift;
import interfaces.Database;

import java.util.ArrayList;

public final class SerializedDatabase implements Database {

    private static SerializedDatabase instance;
    private ArrayList<EmployeeData> employeeData;
    private ArrayList<Shift> shifts;

    private SerializedDatabase() {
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

}
