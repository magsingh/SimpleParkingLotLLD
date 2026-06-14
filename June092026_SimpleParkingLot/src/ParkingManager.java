import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ParkingManager {
	private List<ParkingSpot> parkingLot;
	private final int TOTAL_SPOTS_FOR_SCOOTERS = 5;
	private final int TOTAL_SPOTS_FOR_CARS = 2;
	private final int TOTAL_SPOTS_FOR_BUS = 2;
	private final int TOTAL_SPOTS_FOR_TRUCK = 4;

	public ParkingManager() {
		parkingLot = new ArrayList<ParkingSpot>();
		int i = 0;
		int j = TOTAL_SPOTS_FOR_SCOOTERS;
		for (; i < TOTAL_SPOTS_FOR_SCOOTERS; i++) {
			ParkingSpot pSpot = new ParkingSpot(i+1, VehicleType.SCOOTER);
			parkingLot.add(pSpot);
		}
		
		j += TOTAL_SPOTS_FOR_CARS;
		for (; i < j; i++) {
			ParkingSpot pSpot = new ParkingSpot(i+1, VehicleType.CAR);
			parkingLot.add(pSpot);
		}
		
		j += TOTAL_SPOTS_FOR_BUS;
		for (; i < j; i++) {
			ParkingSpot pSpot = new ParkingSpot(i+1, VehicleType.BUS);
			parkingLot.add(pSpot);
		}
		
		j += TOTAL_SPOTS_FOR_TRUCK;
		for (; i < j; i++) {
			ParkingSpot pSpot = new ParkingSpot(i+1, VehicleType.TRUCK);
			parkingLot.add(pSpot);
		}
		
		System.out.println("Parking Lot opened with " + j + " parking spots.");
		System.out.println("    Scooter/bike: " + TOTAL_SPOTS_FOR_SCOOTERS);
		System.out.println("    Cars: " + TOTAL_SPOTS_FOR_CARS);
		System.out.println("    Bus: " + TOTAL_SPOTS_FOR_BUS);
		System.out.println("    Truck: " + TOTAL_SPOTS_FOR_TRUCK);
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
		for (ParkingSpot pSpot : parkingLot) {
			if(pSpot.isFree() && pSpot.getForVehicleType() == vType) return true;
		}
		return false;
	}
	
	public void parkVehicle(Vehicle v) {
		System.out.println("Checking availability for " + v.getVehicleType() + ": " + v.getVehicleNo());
		if (!isParkingAvailableForVehicleType(v.getVehicleType())) {
			System.out.println("Sorry, parking unavailable at the moment for " + v.getVehicleType());
			return;
		}
		
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.isFree() && pSpot.getForVehicleType() == v.getVehicleType()) {
				pSpot.parkVehicle(v);
				return;
			}
		}
	}
	
	public void removeVehicle(String vehicleNo) {
		System.out.println("Removing vehicle: " + vehicleNo);
		
		for (ParkingSpot pSpot : parkingLot) {
			if (pSpot.getVehicle() != null && pSpot.getVehicle().getVehicleNo().equals(vehicleNo)) {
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
				if (pSpot.getVehicle() != null) {
					System.out.println(pSpot.getVehicle().getVehicleNo() + " removed from parking spot ID " + pSpot.getParkingSpotId());
					pSpot.removeVehicle();
					return;
				}
			}
		}
		System.out.println("Error! Incorrect parking spot ID, kindly recheck!");
	}
	
	public int getAvailableSpots() {
		int availableSpotsScooter = 0;
		int availableSpotsCar = 0;
		int availableSpotsBus = 0;
		int availableSpotsTruck= 0;
		
		for (ParkingSpot pSpot : parkingLot) {
			if(pSpot.isFree()) {
				switch (pSpot.getForVehicleType()) {
				case VehicleType.SCOOTER:
					availableSpotsScooter++;
					break;
					
				case VehicleType.CAR:
					availableSpotsCar++;
					break;
					
				case VehicleType.BUS:
					availableSpotsBus++;
					break;
					
				case VehicleType.TRUCK:
					availableSpotsTruck++;
					break;
					
				default:
						throw new IllegalArgumentException("Unexpected value: " + pSpot.getForVehicleType());
				}
			}
		}
		
		int availableSpots = availableSpotsScooter + availableSpotsCar + availableSpotsBus + availableSpotsTruck;
		System.out.println("\n>>>>> Available spots = " + availableSpots);
		System.out.println("    Scooter/Bike = " + availableSpotsScooter);
		System.out.println("    Car = " + availableSpotsCar);
		System.out.println("    Bus = " + availableSpotsBus);
		System.out.println("    Truck = " + availableSpotsTruck);
		return availableSpots;
	}
	
}