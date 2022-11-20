package dataStructures;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * This class models a shift. It is the updated version of Shift
 */
public class Shiftv2 implements Comparable{

	/**
	 * id of the employee whose shift this is
	 */
	private String id;

	/**
	 * The scheduled start time of the shift
	 */
	private LocalDateTime startTime;

	/**
	 * The scheduled end time of the shift
	 */
	private LocalDateTime endTime;

	/**
	 * All the clock in and clock out time associated with this shift
	 */
	private List<LocalDateTime> punches;

	public Shiftv2(String id, LocalDateTime startTime, LocalDateTime endTime, List<LocalDateTime> punches) {
		this.id = id;
		this.startTime = startTime;
		this.endTime = endTime;
		this.punches = punches;
	}

	public Shiftv2(String id, LocalDateTime startTime, LocalDateTime endTime) {
		this.id = id;
		this.startTime = startTime;
		this.endTime = endTime;
		this.punches = new ArrayList<>();
	}

	public Shiftv2(String id, String startTime, String endTime, List<String> punches){
		this.id = id;
		this.startTime = LocalDateTime.parse(startTime);
		this.endTime = LocalDateTime.parse(endTime);
		this.punches = new ArrayList<>();
		for(String p : punches){
			this.punches.add(LocalDateTime.parse(p));
		}
	}

	public String getId() {
		return id;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public List<LocalDateTime> getPunches() {
		return punches;
	}

	public Shiftv2 setId(String id) {
		this.id = id;
		return this;
	}

	public Shiftv2 setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
		return this;
	}

	public Shiftv2 setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
		return this;
	}

	public Shiftv2 setPunches(List<LocalDateTime> punches) {
		this.punches = punches;
		return this;
	}

	@Override
	public String toString() {
		return "Shiftv2{" +
				"id='" + id + '\'' +
				", startTime=" + startTime +
				", endTime=" + endTime +
				", punches=" + punches +
				'}';
	}

	@Override
	public boolean equals(Object o) {

		if (o == null || getClass() != o.getClass()) return false;

		Shiftv2 shiftv2 = (Shiftv2) o;
		if(		this.id.equals(shiftv2.id)
				&& this.startTime.equals(shiftv2.startTime)
				&& this.endTime.equals(shiftv2.endTime)
				&& this.punches.equals(shiftv2.punches)
		)
			return true;
		return false;
	}


	@Override
	public int compareTo(Object o) {
		return 0;
	}
}
