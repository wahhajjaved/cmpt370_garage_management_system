package dataStructures;

import interfaces.PasswordManager;

public class User implements PasswordManager {
    private EmployeeData associatedEmployee;
    private String employeeType;
    private String userName;
    private String password;
    private String accessToken;
    private Boolean created;



    public void setEmployeeType() {
        this.employeeType = this.associatedEmployee.getEmployeeType();
    }

    public String getEmployeeType() {
        return this.employeeType;
    }


    @Override
    public EmployeeData getAssociatedEmployee() {
        return this.associatedEmployee;
    }

    @Override
    public void setAssociatedEmployee(EmployeeData name) {
        this.associatedEmployee = name;
    }

    @Override
    public void setUsername(String id) {
        this.userName = id;
    }

    @Override
    public String getUsername() {
        return this.userName;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public void setPassword(String password) {
        this.password = password;
    }


    public String getAccessToken() {
        return accessToken;
    }

    @Override
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    public Boolean getCreated() {
        return this.created;
    }

    @Override
    public void setCreated(Boolean created) {
        this.created = created;
    }


}
