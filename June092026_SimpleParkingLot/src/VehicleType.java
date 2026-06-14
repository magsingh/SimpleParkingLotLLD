
public enum VehicleType {
	SCOOTER(10, 1),
	CAR(20, 1), //Car occupies 1 parking unit and price for 1 unit is 20
	BUS(50, 2),
	TRUCK(100, 5);
	
	private final int hourlyRate;
	private final int reqParkingUnits;
	
	private VehicleType(int hrRate, int rParkingUnits) {
		hourlyRate = hrRate;
		reqParkingUnits = rParkingUnits;
	}
	
	public int getHourlyRate() {
		return hourlyRate;
	}
	
	public int getReqParkingUnits() {
		return reqParkingUnits;
	}
}
