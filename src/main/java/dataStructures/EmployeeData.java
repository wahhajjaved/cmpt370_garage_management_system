package dataStructures;

import java.util.Date;

public class EmployeeData implements Comparable{
    String id;
    String firstName;
    String midName;
    String lastName;
    String phone;
    String email;
    Date dob;
    String sin;
    String employeeType;

    public EmployeeData(String id, String firstName, String midName, String lastName, String phone, String email, Date dob,
                        String sin, String employeeType) {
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

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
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

    public String toString (){
        return firstName+ lastName+" date of birth"+ "gender"+ employeeType + sin;
    }

    @Override
    public int compareTo(Object o) {
        if(o == null)
            throw new NullPointerException();
        if(!this.equals(o.getClass()))
            throw new ClassCastException();

        EmployeeData c = (EmployeeData) o;
        if( this.id.equals(c.id)  &&
            this.firstName.equals (c.firstName) &&
            this.midName.equals( c.midName) &&
            this.lastName.equals ( c.lastName ) &&
            this.phone.equals (c.phone) &&
            this.email.equals(c.email) &&
            this.dob.equals(c.dob) &&
            this.sin.equals(c.sin) &&
            this.employeeType.equals(c.employeeType) )
            return 0;
        else
            return -1;
    }
}

