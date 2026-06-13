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
		System.out.println("Parking Lot opened with " + MAX_SPOTS + " parking spots.\n");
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
		System.out.println("### Checking availability for " + v.getVehicleType() + ": " + v.getVehicleNo());
		if (isFull()) {
			System.out.println("Sorry, parking unavailable at the moment!\n");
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
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getVehicle().getVehicleNo().equals(vehicleNo)) {
				pSpot.removeVehicle();
				System.out.println(vehicleNo + " removed from parking spot ID" + pSpot.getParkingSpotId() + "\n");
				return;
			}
		}
		System.out.println("Error! Vehicle " + vehicleNo + " not found, kindly check vehicle number!\n");
	}
	
	public void removeVehicle(int pSpotId) {
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getParkingSpotId() == pSpotId) {
				System.out.println(pSpot.getVehicle().getVehicleNo() + " removed from " + pSpot.getParkingSpotId() + "\n");
				pSpot.removeVehicle();
				return;
			}
		}
		System.out.println("Error! Incorrect parking spot ID, kindly recheck!\n");
	}
}