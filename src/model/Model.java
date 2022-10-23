public interface Model {

    /**
     *
     * @param names
     * @return
     */
    boolean verifyLogin(user names);

    /**
     *
     * @return
     */
    DATA getSchedule(startDate, EndDate);
    boolean addShifts(DATA);
    boolean removeShift();
    boolean modifyShift(DATA);
    boolean addEmployee(DATA);
    boolean removeEmployee(DATA);
    addSales(DATA); //add sales history to database
    getSalesHistory(date);
    assignJobs(employee);



}


public interface Printer(){
    printSchedule()
}

public interface Database{
    runQuery(Database, query);

}
