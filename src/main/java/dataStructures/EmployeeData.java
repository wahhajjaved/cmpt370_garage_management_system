package dataStructures;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class EmployeeData implements Comparable<EmployeeData>{
    String id;
    String firstName;
    String midName;
    String lastName;
    String phone;
    String email;
    LocalDate dob;
    String sin;
    String employeeType;

    public EmployeeData(String id, String firstName, String midName, String lastName, String phone, String email,
                        LocalDate dob, String sin, String employeeType) {
        this.id = id;
        this.firstName = firstName;
        this.midName = midName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.dob = dob;
        this.sin = sin;
        this.employeeType = employeeType;
    }


    public EmployeeData(String id, String firstName, String midName, String lastName, String phone, String email,
                        String dob, String sin, String employeeType) {

         this(id, firstName, midName, lastName, phone, email,
                LocalDate.parse(dob), sin, employeeType);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMidName() {
        return midName;
    }

    public void setMidName(String midName) {
        this.midName = midName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getSin() {
        return sin;
    }

    public void setSin(String sin) {
        this.sin = sin;
    }

    public String getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
    }


    @Override
    public int compareTo(EmployeeData o) {
        if(o == null)
            throw new NullPointerException();


        if( this.id.equals(o.id)  &&
            this.firstName.equals (o.firstName) &&
            this.midName.equals( o.midName) &&
            this.lastName.equals ( o.lastName ) &&
            this.phone.equals (o.phone) &&
            this.email.equals(o.email) &&
            this.dob.equals(o.dob) &&
            this.sin.equals(o.sin) &&
            this.employeeType.equals(o.employeeType) )
            return 0;
        else
            return -1;
    }

    @Override
    public String toString() {
        return "EMPLOYEE DATA:\n"
                + " FirstName: " + this.firstName + "\n"
                + " LastName: " + this.lastName + "\n"
                + " PhoneNumber: " + this.phone + "\n"
                + " Email: " + this.email + "\n"
                + " Date Of Birth: " + this.dob+ "\n"
                + " Social Insurance Number: " + this.sin+ "\n"
                + " Employee Type: " + this.employeeType + "\n";
    }

    public String tocsv(){
        return "EMPLOYEE DATA:\n"
                + " FirstName: " + this.firstName + "\n"
                + " LastName: " + this.lastName + "\n"
                + " PhoneNumber: " + this.phone + "\n"
                + " Email: " + this.email + "\n"
                + " Date Of Birth: " + this.dob+ "\n"
                + " Social Insurance Number: " + this.sin+ "\n"
                + " Employee Type: " + this.employeeType + "\n";
    }

}


