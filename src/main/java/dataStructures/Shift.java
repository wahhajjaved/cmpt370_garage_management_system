package dataStructures;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Shift implements Comparable<Shift> {
	LocalDate date;
	LocalDateTime startTime;
	LocalDateTime endTime;

	public Shift(LocalDate date, LocalDateTime startTime, LocalDateTime endTime) {
		this.date = date;
		this.startTime = startTime;
		this.endTime = endTime;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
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


