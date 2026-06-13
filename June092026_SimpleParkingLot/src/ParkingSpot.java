
public class ParkingSpot {
	
	private int parkingSpotId;
	private Vehicle vehicle;
	//TODO: add parking time 
	//TODO: add parking cost calculations

	public ParkingSpot(int spotId) {
		parkingSpotId = spotId;
	}
	
	public boolean isFree() {
		return vehicle == null;
	}
	
	public void parkVehicle(Vehicle vh) {
		if(isFree()) {
			System.out.println(vh.getVehicleType() + ": " + vh.getVehicleNo() + " parked at parking spot ID: " + parkingSpotId + "\n");
			vehicle = vh;
		}
	}
	
	public void removeVehicle() {
		vehicle = null;
	}
	
	//getter fns
	public int getParkingSpotId() {
		return parkingSpotId;
	}
	
	public Vehicle getVehicle() {
		return vehicle;
	}
}
