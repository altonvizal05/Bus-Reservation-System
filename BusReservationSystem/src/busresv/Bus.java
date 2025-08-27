package busresv;

public class Bus {
	private int busId;
    private String busName;
    private String driverName;
    private String source;
    private String destination;
    private String duration;
    private int totalSeats;

    public Bus(int busId, String busName, String driverName, String source, String destination, String duration, int totalSeats) {
        this.busId = busId;
        this.busName = busName;
        this.driverName = driverName;
        this.source = source;
        this.destination = destination;
        this.duration = duration;
        this.totalSeats = totalSeats;
    }

    public int getBusId() { 
    	return busId;
    }
    public String getBusName() {
    	return busName;
    }
    public String getDriverName() { 
    return driverName; 
    }
    public String getSource() {
    	return source;
    }
    public String getDestination() {
    	return destination; 
    }
    public String getDuration() {
    	return duration; 
    }
    public int getTotalSeats() { 
    	return totalSeats; 
    }

	@Override
	public String toString() {
		return "Bus [busId=" + busId + ", busName=" + busName + ", driverName=" + driverName + ", source=" + source
				+ ", destination=" + destination + ", duration=" + duration + ", totalSeats=" + totalSeats + "]";
	}

 
}
