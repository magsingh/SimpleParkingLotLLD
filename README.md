# SimpleParkingLotLLD

1. Park different vehicles in a parking spot (Rated 5.5/10 by ChatGPT):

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
2. Calculate cost of parking based upon vehicle type (Rated 7/10 by ChatGPT):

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
3. Vehicles of different types occupy different no. of parking spots (Rated 7.5/10 by ChatGPT):

    Parking Lot opened with 8 parking spots.

    >>>>> Available spots = 8

    --------
    Checking availability for CAR: C-DL1C1234
    CAR: C-DL1C1234 parked at parking spot ID: 1 Date = 2026-06-14 Time = 16:15:06.468789700

    --------
    Checking availability for BUS: B-HR26FP3536
    BUS: B-HR26FP3536 parked at parking spot ID: 2 Date = 2026-06-14 Time = 16:15:06.485618400
    BUS: B-HR26FP3536 parked at parking spot ID: 3 Date = 2026-06-14 Time = 16:15:06.485618400

    --------
    Checking availability for TRUCK: T-KR22V866
    TRUCK: T-KR22V866 parked at parking spot ID: 4 Date = 2026-06-14 Time = 16:15:06.485618400
    TRUCK: T-KR22V866 parked at parking spot ID: 5 Date = 2026-06-14 Time = 16:15:06.485618400
    TRUCK: T-KR22V866 parked at parking spot ID: 6 Date = 2026-06-14 Time = 16:15:06.485618400
    TRUCK: T-KR22V866 parked at parking spot ID: 7 Date = 2026-06-14 Time = 16:15:06.486610500
    TRUCK: T-KR22V866 parked at parking spot ID: 8 Date = 2026-06-14 Time = 16:15:06.486610500

    --------
    Checking availability for SCOOTER: S-MH98H7486
    Sorry, parking unavailable at the moment!

    >>>>> Available spots = 0

    --------
    Removing vehicle: C-DL1C1234
    C-DL1C1234 removed from parking spot ID 1
    Parking duration: 2 hours.
    Ticket cost is INR 40

    --------
    Removing vehicle: C-DL1C1234
    Error! Vehicle C-DL1C1234 not found, kindly check vehicle number!

    >>>>> Available spots = 1

    --------
    Checking availability for SCOOTER: S-MH98H7486
    SCOOTER: S-MH98H7486 parked at parking spot ID: 1 Date = 2026-06-14 Time = 16:15:06.501844300

    --------
    Removing vehicle: B-HR26FP3537
    Error! Vehicle B-HR26FP3537 not found, kindly check vehicle number!

    >>>>> Available spots = 0

    --------
    Checking availability for CAR: C-DL1C1234
    Sorry, parking unavailable at the moment!

    >>>>> Available spots = 0

    --------
    Removing vehicle from parking spot ID: 3
    Removing vehicle: B-HR26FP3536
    B-HR26FP3536 removed from parking spot ID 2
    Parking duration: 2 hours.
    Ticket cost is INR 100
    B-HR26FP3536 removed from parking spot ID 3
    Parking duration: 2 hours.
    Ticket cost is INR 100

    --------
    Removing vehicle from parking spot ID: 5
    Removing vehicle: T-KR22V866
    T-KR22V866 removed from parking spot ID 4
    Parking duration: 2 hours.
    Ticket cost is INR 200
    T-KR22V866 removed from parking spot ID 5
    Parking duration: 2 hours.
    Ticket cost is INR 200
    T-KR22V866 removed from parking spot ID 6
    Parking duration: 2 hours.
    Ticket cost is INR 200
    T-KR22V866 removed from parking spot ID 7
    Parking duration: 2 hours.
    Ticket cost is INR 200
    T-KR22V866 removed from parking spot ID 8
    Parking duration: 2 hours.
    Ticket cost is INR 200

    --------
    Removing vehicle: C-DL1C1234
    Error! Vehicle C-DL1C1234 not found, kindly check vehicle number!

    --------
    Removing vehicle: 
    Error! Vehicle  not found, kindly check vehicle number!

    >>>>> Available spots = 7


-------------------------------------------------------------------
4. It now models a parking lot in a way that resembles many real-world parking systems:
Dedicated spots for different vehicle categories.
Separation of concerns between parking management and spot behavior.
Vehicle-type-based pricing.
Entry/exit timestamp tracking and billing.
Capacity reporting and inventory visibility
(Rated 8/10 by ChatGPT)

    Parking Lot opened with 13 parking spots.
        Scooter/bike: 5
        Cars: 2
        Bus: 2
        Truck: 4

    >>>>> Available spots = 13
        Scooter/Bike = 5
        Car = 2
        Bus = 2
        Truck = 4

    --------
    Checking availability for CAR: C-DL1C1234
    CAR: C-DL1C1234 parked at parking spot ID: 6 Date = 2026-06-14 Time = 16:51:20.155689

    --------
    Checking availability for BUS: B-HR26FP3536
    BUS: B-HR26FP3536 parked at parking spot ID: 8 Date = 2026-06-14 Time = 16:51:20.166632200

    --------
    Checking availability for TRUCK: T-KR22V866
    TRUCK: T-KR22V866 parked at parking spot ID: 10 Date = 2026-06-14 Time = 16:51:20.166632200

    --------
    Checking availability for SCOOTER: S-MH98H7486
    SCOOTER: S-MH98H7486 parked at parking spot ID: 1 Date = 2026-06-14 Time = 16:51:20.166632200

    >>>>> Available spots = 9
        Scooter/Bike = 4
        Car = 1
        Bus = 1
        Truck = 3

    --------
    Removing vehicle: C-DL1C1234
    C-DL1C1234 removed from parking spot ID 6
    Parking duration: 2 hours.
    Ticket cost is INR 40

    --------
    Removing vehicle: C-DL1C1234
    Error! Vehicle C-DL1C1234 not found, kindly check vehicle number!

    >>>>> Available spots = 10
        Scooter/Bike = 4
        Car = 2
        Bus = 1
        Truck = 3

    --------
    Checking availability for SCOOTER: S-MH98H7486
    SCOOTER: S-MH98H7486 parked at parking spot ID: 2 Date = 2026-06-14 Time = 16:51:20.182555400

    --------
    Removing vehicle: B-HR26FP3537
    Error! Vehicle B-HR26FP3537 not found, kindly check vehicle number!

    >>>>> Available spots = 9
        Scooter/Bike = 3
        Car = 2
        Bus = 1
        Truck = 3

    --------
    Checking availability for CAR: C-DL1C1234
    CAR: C-DL1C1234 parked at parking spot ID: 6 Date = 2026-06-14 Time = 16:51:20.183592200

    >>>>> Available spots = 8
        Scooter/Bike = 3
        Car = 1
        Bus = 1
        Truck = 3

    --------
    Removing vehicle from parking spot ID: 3
    Error! Incorrect parking spot ID, kindly recheck!

    --------
    Removing vehicle from parking spot ID: 5
    Error! Incorrect parking spot ID, kindly recheck!

    --------
    Removing vehicle: C-DL1C1234
    C-DL1C1234 removed from parking spot ID 6
    Parking duration: 2 hours.
    Ticket cost is INR 40

    --------
    Removing vehicle: 
    Error! Vehicle  not found, kindly check vehicle number!

    >>>>> Available spots = 9
        Scooter/Bike = 3
        Car = 2
        Bus = 1
        Truck = 3

    --------
    Checking availability for BUS: B-HR26FP3547
    BUS: B-HR26FP3547 parked at parking spot ID: 9 Date = 2026-06-14 Time = 16:51:20.184982600

    >>>>> Available spots = 8
        Scooter/Bike = 3
        Car = 2
        Bus = 0
        Truck = 3

    --------
    Checking availability for BUS: B-HR26FP3548
    Sorry, parking unavailable at the moment for BUS

-------------------------------------------------------------------