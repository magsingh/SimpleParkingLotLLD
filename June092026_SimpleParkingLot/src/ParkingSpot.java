import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ParkingSpot {
	
	private int parkingSpotId;
	private Vehicle vehicle;
	private LocalDateTime entryDateTime;
	private VehicleType forVehicleType;
	
	public ParkingSpot(int spotId, VehicleType fVehicleType) {
		parkingSpotId = spotId;
		forVehicleType = fVehicleType;
	}
	
	public boolean isFree() {
		return vehicle == null;
	}
	
	public void parkVehicle(Vehicle vh) {
		if(isFree() && vh.getVehicleType() == forVehicleType) {
			entryDateTime = LocalDateTime.now();
			System.out.println(vh.getVehicleType() + ": " + vh.getVehicleNo() + " parked at parking spot ID: " + parkingSpotId + " Date = " + getEntryDate() + " Time = " + getEntryTime());
			vehicle = vh;
		}
	}
	
	public void removeVehicle() {
		LocalDateTime exitDateTime = LocalDateTime.now();
		Duration parkingDuration = Duration.between(entryDateTime, exitDateTime);
		long hours = (parkingDuration.toMinutes() + 59)/60 + 2;
		System.out.println("Parking duration: " + hours + " hours.\nTicket cost is INR " + (hours * vehicle.getVehicleType().getHourlyRate()));
		
		vehicle = null;
		entryDateTime = null;
	}
	
	//getter fns
	public int getParkingSpotId() {
		return parkingSpotId;
	}
	
	public Vehicle getVehicle() {
		return vehicle;
	}
	
	public LocalDate getEntryDate() {
		return entryDateTime.toLocalDate();
	}
	
	public LocalTime getEntryTime() {
		return entryDateTime.toLocalTime();
	}
	
	public VehicleType getForVehicleType() {
		return forVehicleType;
	}
}
