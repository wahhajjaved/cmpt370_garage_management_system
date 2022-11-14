package dataStructures;

import java.util.Date;

public class Shift implements Comparable<Shift> {
	Date date;
	Date startTime;
	Date endTime;

	public Shift(Date date, Date startTime, Date endTime) {
		this.date = date;
		this.startTime = startTime;
		this.endTime = endTime;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	@java.lang.Override
	public java.lang.String toString() {
		return "SHIFT:\n" +
				" Date: " + date + "\n" +
				"  Start: " + startTime +	"  End: " + endTime + "\n";
	}

	@Override
	public int compareTo(Shift o) {
		if (o == null)
			throw new NullPointerException();

		if(date.compareTo(o.date) == 0 &&
		startTime.compareTo(o.startTime) == 0 &&
		endTime.compareTo(o.endTime) == 0)
			return 0;
		else
			return -1;
	}
}


