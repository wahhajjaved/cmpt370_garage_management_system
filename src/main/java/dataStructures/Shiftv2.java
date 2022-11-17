package dataStructures;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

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
	public int compareTo(Object o) {
		return 0;
	}
}
