package model;

import dataStructures.Vehicle;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/** Test for the Vehicle methods in model
 *
 */
public class ElginTest2 {
    public static void main(String[] args) {

        //suppose 3 capacity garage (3 stalls) initialized with data
        List<Vehicle> customerVehicles = new LinkedList<>();
        Vehicle firstCar = new Vehicle();
        Vehicle secondCar = new Vehicle();
        Vehicle thirdCar = new Vehicle();
        firstCar.setPlateNumber("XXX111");
        firstCar.setVehicleStatus("OC");
        secondCar.setPlateNumber("XXX222");
        thirdCar.setPlateNumber("XXX333");
        secondCar.setVehicleStatus("TIRES");
        thirdCar.setVehicleStatus("LIGHTS");
        customerVehicles.add(firstCar);
        customerVehicles.add(secondCar);
        customerVehicles.add(thirdCar);
        //initialize model stuff
        Model runway = new Model();
        runway.allVehicles = customerVehicles;

        //Testing getVehicle()
        Vehicle expected = firstCar;
        String input;
        input = "XXX111";
        if (runway.getVehicle(input) != expected) {
            System.out.println("getVehicle() Error, expected Vehicle with license plate" + input);
        }

        expected = secondCar;
        input = "XXX222";
        if (runway.getVehicle(input) != expected) {
            System.out.println("getVehicle() Error, expected Vehicle with license plate" + input);
        }
        expected = thirdCar;
        input = "XXX333";
        if (runway.getVehicle(input) != expected) {
            System.out.println("getVehicle() Error, expected Vehicle with license plate" + input);
        }

        //Testing viewAllVehicles()
        System.out.println(runway.viewAllVehicles());
//        if (runway.viewAllVehicles().isEmpty() || runway.viewAllVehicles().equals("All Vehicles," +
//                " (StallNumber of -1 indicates vehicle is not in any stall):" + "\n")  ) {
//            System.out.println("viewAllVehicles() Error");
//        }

        String method;
        //testing addVehicles
        Vehicle target = new Vehicle();
        expected = target;
        method = "addVehicles()";
        runway.addVehicle(target, "XXX000");
        if (expected != runway.getVehicle("XXX000")) {
            System.out.println(method + "Error: expected" + expected.toString() + "to be added to the database") ;
        }

        ///testing removeVehiles()
        expected = null;
        method = "removeVehicles()";
        runway.removeVehicle("XXX000");
        if (runway.getVehicle("XXX000") != expected) {
            System.out.println(method + "Error: expected" + "vehicle" + target.getPlateNumber() + "to be removed from the database");
        }

        //testing getVehicleStatus()
        method = "getVehicleStatus()";
        if (!Objects.equals(runway.getVehicleStatus("XXX111"), firstCar.getVehicleStatus())) {
            System.out.println(method + "Error: Firstcar");
        }
        if (!Objects.equals(runway.getVehicleStatus("XXX222"), secondCar.getVehicleStatus())) {
            System.out.println(method + "Error: Secondcar");
        }
        if (!Objects.equals(runway.getVehicleStatus("XXX333"), thirdCar.getVehicleStatus())) {
            System.out.println(method + "Error: thirdcar");
        }

        //testing updateVehicleStatus()
        method = "updateVehicleStatus()";
        runway.updateVehicleStatus("XXX111", "FIXED");
        if (!Objects.equals(runway.getVehicleStatus("XXX111"), firstCar.getVehicleStatus())) {
            System.out.println(method + "Error: Firstcar");
        }
        runway.updateVehicleStatus("XXX222", "FIXED");
        if (!Objects.equals(runway.getVehicleStatus("XXX222"), secondCar.getVehicleStatus())) {
            System.out.println(method + "Error: Secondcar");
        }
        runway.updateVehicleStatus("XXX333", "FIXED");
        if (!Objects.equals(runway.getVehicleStatus("XXX333"), thirdCar.getVehicleStatus())) {
            System.out.println(method + "Error: thirdcar");
        }

        //testing moveVehicleToStall()
        method = "moveVehicleToStall()";
        String expectedStall;
        String plate;

        plate = "XXX111";
        expectedStall = "1";
        runway.moveVehicleToStall(plate, "1");
        if (!firstCar.getStallNumber().equals(expectedStall)) {
            System.out.println(method + "Error: Car with plate number" + plate + ". Stall expected" + expectedStall);
        }

        plate = "XXX222";
        expectedStall = "2";
        runway.moveVehicleToStall(plate, "2");
        if (!secondCar.getStallNumber().equals(expectedStall)) {
            System.out.println(method + "Error: Car with plate number" + plate + ". Stall expected" + expectedStall);
        }

        plate = "XXX333";
        expectedStall = "3";
        runway.moveVehicleToStall(plate, "3");
        if (!thirdCar.getStallNumber().equals(expectedStall)) {
            System.out.println(method + "Error: Car with plate number" + plate + ". Stall expected" + expectedStall);
        }

        //testing moveVehicleToStall()
        method = "removeVehicleToStall()";

        expectedStall = "-1";

        plate = "XXX111";
        runway.removeVehicleFromStall(plate);
        if (!firstCar.getStallNumber().equals(expectedStall)) {
            System.out.println(method + "Error: Car with plate number" + plate + ". Stall expected" + expectedStall);
        }

        plate = "XXX222";
        runway.removeVehicleFromStall(plate);
        if (!secondCar.getStallNumber().equals(expectedStall)) {
            System.out.println(method + "Error: Car with plate number" + plate + ". Stall expected" + expectedStall);
        }

        plate = "XXX333";
        runway.removeVehicleFromStall(plate);
        if (!thirdCar.getStallNumber().equals(expectedStall)) {
            System.out.println(method + "Error: Car with plate number" + plate + ". Stall expected" + expectedStall);
        }
        System.out.println("TEst COmplete ");


    }



}