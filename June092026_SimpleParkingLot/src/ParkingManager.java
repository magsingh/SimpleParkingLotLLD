import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ParkingManager {
	private List<ParkingSpot> parkingLot;
	private final int MAX_SPOTS = 8;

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
	
	public boolean isParkingAvailableForVehicleType(VehicleType vType) {
		int requiredCapacity = vType.getReqParkingUnits();
		for (ParkingSpot pSpot : parkingLot) {
			if(pSpot.isFree()) requiredCapacity--;
			if (requiredCapacity == 0) return true;
		}
		return false;
	}
	
	public void parkVehicle(Vehicle v) {
		System.out.println("Checking availability for " + v.getVehicleType() + ": " + v.getVehicleNo());
		if (!isParkingAvailableForVehicleType(v.getVehicleType())) {
			System.out.println("Sorry, parking unavailable at the moment!");
			return;
		}
		int requiredCapacity = v.getVehicleType().getReqParkingUnits();
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.isFree()) {
				pSpot.parkVehicle(v);
				requiredCapacity--;
				if (requiredCapacity == 0) return;
			}
		}
	}
	
	public void removeVehicle(String vehicleNo) {
		System.out.println("Removing vehicle: " + vehicleNo);
		int requiredCapacity = 0;
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getVehicle() != null && pSpot.getVehicle().getVehicleNo().equals(vehicleNo)) {
				requiredCapacity = pSpot.getVehicle().getVehicleType().getReqParkingUnits();
			}
		}
		
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getVehicle() != null && pSpot.getVehicle().getVehicleNo().equals(vehicleNo)) {
				System.out.println(vehicleNo + " removed from parking spot ID " + pSpot.getParkingSpotId());
				pSpot.removeVehicle();
				requiredCapacity--;
				if (requiredCapacity == 0) return;
			}
		}
		System.out.println("Error! Vehicle " + vehicleNo + " not found, kindly check vehicle number!");
	}
	
	public void removeVehicle(int pSpotId) {
		System.out.println("Removing vehicle from parking spot ID: " + pSpotId);
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getParkingSpotId() == pSpotId) {
				removeVehicle(pSpot.getVehicle().getVehicleNo());				
//				System.out.println(pSpot.getVehicle().getVehicleNo() + " removed from parking spot ID " + pSpot.getParkingSpotId());
//				pSpot.removeVehicle();
				return;
			}
		}
		System.out.println("Error! Incorrect parking spot ID, kindly recheck!");
	}
	
	public int getAvailableSpots() {
		int availableSpots = 0;
		for (ParkingSpot pSpot : parkingLot) {
			if(pSpot.isFree()) availableSpots++;
		}
		
		System.out.println("\n>>>>> Available spots = " + availableSpots);
		return availableSpots;
	}
	
}