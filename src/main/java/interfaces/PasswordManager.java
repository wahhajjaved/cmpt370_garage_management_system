package interfaces;

import dataStructures.EmployeeData;

public interface PasswordManager {


    public EmployeeData getAssociatedEmployee();

    public void setAssociatedEmployee(EmployeeData name);

    public void setUsername(String id);


    public String getUsername();


    public String getPassword();

    public void setPassword(String password);


    public void setAccessToken(String accessToken);

    public Boolean getCreated();


    public void setCreated(Boolean created);


}

