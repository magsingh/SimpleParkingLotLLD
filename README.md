# SimpleParkingLotLLD

1. Park different vehicles in a parking spot:
    Parking Lot opened with 3 parking spots.

    ### Checking availability for CAR: DL1C1234
    Welcome, parking available!
    CAR: DL1C1234 parked at parking spot ID: 1

    ### Checking availability for BUS: HR26FP3536
    Welcome, parking available!
    BUS: HR26FP3536 parked at parking spot ID: 2

    ### Checking availability for TRUCK: KR22V866
    Welcome, parking available!
    TRUCK: KR22V866 parked at parking spot ID: 3

    ### Checking availability for SCOOTER: MH98H7486
    Sorry, parking unavailable at the moment!

    DL1C1234 removed from parking spot ID1

    ### Checking availability for SCOOTER: MH98H7486
    Welcome, parking available!
    SCOOTER: MH98H7486 parked at parking spot ID: 1

    Error! Vehicle HR26FP3537 not found, kindly check vehicle number!

    ### Checking availability for CAR: DL1C1234
    Sorry, parking unavailable at the moment!

    KR22V866 removed from 3

    Error! Incorrect parking spot ID, kindly recheck!

    ### Checking availability for CAR: DL1C1234
    Welcome, parking available!
    CAR: DL1C1234 parked at parking spot ID: 3

-------------------------------------------------------------------
2. Calculate cost of parking based upon vehicle type

    Parking Lot opened with 3 parking spots.

    --------
    Checking availability for CAR: DL1C1234
    Welcome, parking available!
    CAR: DL1C1234 parked at parking spot ID: 1 Date = 2026-06-13 Time = 16:08:19.091872700

    --------
    Checking availability for BUS: HR26FP3536
    Welcome, parking available!
    BUS: HR26FP3536 parked at parking spot ID: 2 Date = 2026-06-13 Time = 16:08:19.108870100

    --------
    Checking availability for TRUCK: KR22V866
    Welcome, parking available!
    TRUCK: KR22V866 parked at parking spot ID: 3 Date = 2026-06-13 Time = 16:08:19.108870100

    --------
    Checking availability for SCOOTER: MH98H7486
    Sorry, parking unavailable at the moment!

    --------
    Removing vehicle: DL1C1234
    DL1C1234 removed from parking spot ID 1
    Parking duration: 2 hours.
    Ticket cost is INR 40

    --------
    Checking availability for SCOOTER: MH98H7486
    Welcome, parking available!
    SCOOTER: MH98H7486 parked at parking spot ID: 1 Date = 2026-06-13 Time = 16:08:19.121870900

    --------
    Removing vehicle: HR26FP3537
    Error! Vehicle HR26FP3537 not found, kindly check vehicle number!

    --------
    Checking availability for CAR: DL1C1234
    Sorry, parking unavailable at the moment!

    --------
    Removing vehicle from parking spot ID: 3
    KR22V866 removed from parking spot ID 3
    Parking duration: 2 hours.
    Ticket cost is INR 200

    --------
    Removing vehicle from parking spot ID: 5
    Error! Incorrect parking spot ID, kindly recheck!

    --------
    Checking availability for CAR: DL1C1234
    Welcome, parking available!
    CAR: DL1C1234 parked at parking spot ID: 3 Date = 2026-06-13 Time = 16:08:19.127872500

    --------
    Removing vehicle: 
    Error! Vehicle  not found, kindly check vehicle number!

-------------------------------------------------------------------