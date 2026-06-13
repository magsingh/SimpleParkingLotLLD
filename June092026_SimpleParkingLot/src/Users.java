
public class Users {

	public static void main(String[] args) {
		Vehicle car1 = new Vehicle("DL1C1234", VehicleType.CAR);
		Vehicle bus1 = new Vehicle("HR26FP3536", VehicleType.BUS);
		Vehicle truck1 = new Vehicle("KR22V866", VehicleType.TRUCK);
		Vehicle bike1 = new Vehicle("MH98H7486", VehicleType.SCOOTER);
		
		ParkingManager parkingMgr = new ParkingManager();
		parkingMgr.parkVehicle(car1);
		parkingMgr.parkVehicle(bus1);
		parkingMgr.parkVehicle(truck1);
		parkingMgr.parkVehicle(bike1);
		
		parkingMgr.removeVehicle("DL1C1234");
		parkingMgr.parkVehicle(bike1);
		
		parkingMgr.removeVehicle("HR26FP3537");//Incorrect vehicle no.
		parkingMgr.parkVehicle(car1);
		
		parkingMgr.removeVehicle(3);
		parkingMgr.removeVehicle(5);//Incorrect parking spot ID
		parkingMgr.parkVehicle(car1);

	}

}
