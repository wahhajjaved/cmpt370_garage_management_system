package dataStructures;

import java.util.Date;

public class Shift {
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
		return "Shift{" +
				"date=" + date +
				", startTime=" + startTime +
				", endTime=" + endTime +
				'}';
	}

}


