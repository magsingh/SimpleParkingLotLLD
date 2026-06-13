
public class Users {

	public static void main(String[] args) {
		Vehicle car1 = new Vehicle("DL1C1234", VehicleType.CAR);
		Vehicle bus1 = new Vehicle("HR26FP3536", VehicleType.BUS);
		Vehicle truck1 = new Vehicle("KR22V866", VehicleType.TRUCK);
		Vehicle bike1 = new Vehicle("MH98H7486", VehicleType.SCOOTER);
		
		ParkingManager parkingMgr = new ParkingManager();
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(car1);
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bus1);
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(truck1);
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bike1);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("DL1C1234");
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(bike1);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("HR26FP3537");//Incorrect vehicle no.
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(car1);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle(3);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle(5);//Incorrect parking spot ID
		
		System.out.println("\n--------");
		parkingMgr.parkVehicle(car1);
		
		System.out.println("\n--------");
		parkingMgr.removeVehicle("");
	}

}
