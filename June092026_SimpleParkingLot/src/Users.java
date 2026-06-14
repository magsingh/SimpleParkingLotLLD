
public class Users {

	public static void main(String[] args) {
		Vehicle car1 = new Vehicle("C-DL1C1234", VehicleType.CAR);
		Vehicle bus1 = new Vehicle("B-HR26FP3536", VehicleType.BUS);
		Vehicle truck1 = new Vehicle("T-KR22V866", VehicleType.TRUCK);
		Vehicle bike1 = new Vehicle("S-MH98H7486", VehicleType.SCOOTER);
		
		ParkingManager parkingMgr = new ParkingManager();
		
		parkingMgr.getAvailableSpots();
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(car1);
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bus1);
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(truck1);
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bike1);
		
		parkingMgr.getAvailableSpots();
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("C-DL1C1234");
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("C-DL1C1234"); //Should return false since this car not parked anymore
		
		parkingMgr.getAvailableSpots();
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bike1);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("B-HR26FP3537");//Incorrect vehicle no.
		
		parkingMgr.getAvailableSpots();
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(car1);
		
		parkingMgr.getAvailableSpots();
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle(3);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle(5);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("C-DL1C1234");
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("");
		
		parkingMgr.getAvailableSpots();
		
		Vehicle bus2 = new Vehicle("B-HR26FP3547", VehicleType.BUS);
		Vehicle bus3 = new Vehicle("B-HR26FP3548", VehicleType.BUS);
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bus2);
		parkingMgr.getAvailableSpots();
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bus3);
	}

}
