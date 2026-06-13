
public enum VehicleType {
	SCOOTER(10),
	CAR(20),
	BUS(50),
	TRUCK(100);
	
	private final int hourlyRate;
	
	private VehicleType(int hrRate) {
		hourlyRate = hrRate;
	}
	
	public int getHourlyRate() {
		return hourlyRate;
	}
}
