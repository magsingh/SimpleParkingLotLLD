import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ParkingManager {
	private List<ParkingSpot> parkingLot;
	private final int MAX_SPOTS = 3;

	public ParkingManager() {
		parkingLot = new ArrayList<ParkingSpot>();
		for (int i = 0; i < MAX_SPOTS; i++) {
			ParkingSpot pSpot = new ParkingSpot(i+1);
			parkingLot.add(pSpot);
		}
		System.out.println("Parking Lot opened with " + MAX_SPOTS + " parking spots.");
	}
	
	public boolean isFull() {
		for (ParkingSpot parkingSpot : parkingLot) {
			if (parkingSpot.isFree()) {
				System.out.println("Welcome, parking available!");
				return false;
			}
		}
		return true;
	}
	
	public void parkVehicle(Vehicle v) {
		System.out.println("Checking availability for " + v.getVehicleType() + ": " + v.getVehicleNo());
		if (isFull()) {
			System.out.println("Sorry, parking unavailable at the moment!");
			return;
		}
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.isFree()) {
				pSpot.parkVehicle(v);
				return;
			}
		}
	}
	
	public void removeVehicle(String vehicleNo) {
		System.out.println("Removing vehicle: " + vehicleNo);
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getVehicle().getVehicleNo().equals(vehicleNo)) {
				System.out.println(vehicleNo + " removed from parking spot ID " + pSpot.getParkingSpotId());
				pSpot.removeVehicle();
				return;
			}
		}
		System.out.println("Error! Vehicle " + vehicleNo + " not found, kindly check vehicle number!");
	}
	
	public void removeVehicle(int pSpotId) {
		System.out.println("Removing vehicle from parking spot ID: " + pSpotId);
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getParkingSpotId() == pSpotId) {
				System.out.println(pSpot.getVehicle().getVehicleNo() + " removed from parking spot ID " + pSpot.getParkingSpotId());
				pSpot.removeVehicle();
				return;
			}
		}
		System.out.println("Error! Incorrect parking spot ID, kindly recheck!");
	}
}