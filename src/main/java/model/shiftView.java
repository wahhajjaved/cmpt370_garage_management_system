package model;

public class shiftView {
    public String startTime;
    public String endTime;
    public String date;
    public String name;

    @Override
    public String toString() {
        return "Employee: "+name + "Date: "+ date +" Shift Start time: "+ startTime + ":00"+ " Shift End Time: "+endTime+":00" ;
    }
}
