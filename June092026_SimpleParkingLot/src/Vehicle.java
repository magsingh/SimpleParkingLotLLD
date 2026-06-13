
public class Vehicle {

	private String vehicleNo;
	private VehicleType vehicleType;
	
	public Vehicle(String vNo, VehicleType vType) {
		vehicleNo = vNo;
		vehicleType = vType;
	}
	
	public String getVehicleNo() {
		return vehicleNo;
	}
	
	public VehicleType getVehicleType() {
		return vehicleType;
	}
}
