USE flight_reservation;
START TRANSACTION;

-- Additional routes (main database must already be imported).
INSERT INTO Route (origin, destination, distance, status) VALUES ('Calgary', 'Montreal', 3010.00, 'Active');
SET @route5 = LAST_INSERT_ID();
INSERT INTO Route (origin, destination, distance, status) VALUES ('Montreal', 'Calgary', 3010.00, 'Active');
SET @route6 = LAST_INSERT_ID();
INSERT INTO Route (origin, destination, distance, status) VALUES ('Vancouver', 'Los Angeles', 1740.00, 'Active');
SET @route7 = LAST_INSERT_ID();
INSERT INTO Route (origin, destination, distance, status) VALUES ('Los Angeles', 'Vancouver', 1740.00, 'Active');
SET @route8 = LAST_INSERT_ID();
INSERT INTO Route (origin, destination, distance, status) VALUES ('Toronto', 'Halifax', 1290.00, 'Active');
SET @route9 = LAST_INSERT_ID();
INSERT INTO Route (origin, destination, distance, status) VALUES ('Halifax', 'Toronto', 1290.00, 'Active');
SET @route10 = LAST_INSERT_ID();

-- Additional flights and six unique seats per flight.

-- Calgary -> Vancouver
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE601', 1, 1, '2026-12-11 09:00:00', '2026-12-11 10:30:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Vancouver
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE602', 1, 1, '2026-12-16 12:15:00', '2026-12-16 13:45:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Vancouver
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE603', 1, 1, '2026-12-21 15:30:00', '2026-12-21 17:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Vancouver -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE604', 2, 1, '2026-12-12 11:00:00', '2026-12-12 12:30:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Vancouver -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE605', 2, 1, '2026-12-17 14:15:00', '2026-12-17 15:45:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Vancouver -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE606', 2, 1, '2026-12-22 17:30:00', '2026-12-22 19:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Vancouver -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE607', 2, 1, '2026-12-27 20:45:00', '2026-12-27 22:15:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Tokyo -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE608', 3, 3, '2026-12-10 13:00:00', '2026-12-10 23:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Tokyo -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE609', 3, 3, '2026-12-15 16:15:00', '2026-12-16 02:15:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Tokyo -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE610', 3, 3, '2026-12-20 19:30:00', '2026-12-21 05:30:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Tokyo
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE611', 4, 3, '2026-12-11 15:00:00', '2026-12-12 02:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Tokyo
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE612', 4, 3, '2026-12-16 18:15:00', '2026-12-17 05:15:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Tokyo
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE613', 4, 3, '2026-12-21 07:30:00', '2026-12-21 18:30:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 780.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 520.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 340.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Montreal
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE614', @route5, 4, '2026-12-12 17:00:00', '2026-12-12 21:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Montreal
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE615', @route5, 4, '2026-12-17 20:15:00', '2026-12-18 00:15:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Calgary -> Montreal
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE616', @route5, 4, '2026-12-22 09:30:00', '2026-12-22 13:30:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Montreal -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE617', @route6, 4, '2026-12-10 19:00:00', '2026-12-10 23:10:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Montreal -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE618', @route6, 4, '2026-12-15 08:15:00', '2026-12-15 12:25:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Montreal -> Calgary
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE619', @route6, 4, '2026-12-20 11:30:00', '2026-12-20 15:40:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Vancouver -> Los Angeles
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE620', @route7, 1, '2026-12-11 07:00:00', '2026-12-11 10:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Vancouver -> Los Angeles
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE621', @route7, 1, '2026-12-16 10:15:00', '2026-12-16 13:15:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Vancouver -> Los Angeles
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE622', @route7, 1, '2026-12-21 13:30:00', '2026-12-21 16:30:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Los Angeles -> Vancouver
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE623', @route8, 1, '2026-12-12 09:00:00', '2026-12-12 12:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Los Angeles -> Vancouver
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE624', @route8, 1, '2026-12-17 12:15:00', '2026-12-17 15:15:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Los Angeles -> Vancouver
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE625', @route8, 1, '2026-12-22 15:30:00', '2026-12-22 18:30:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Toronto -> Halifax
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE626', @route9, 2, '2026-12-10 11:00:00', '2026-12-10 13:05:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Toronto -> Halifax
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE627', @route9, 2, '2026-12-15 14:15:00', '2026-12-15 16:20:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Toronto -> Halifax
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE628', @route9, 2, '2026-12-20 17:30:00', '2026-12-20 19:35:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Halifax -> Toronto
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE629', @route10, 2, '2026-12-11 13:00:00', '2026-12-11 15:05:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Halifax -> Toronto
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE630', @route10, 2, '2026-12-16 16:15:00', '2026-12-16 18:20:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

-- Halifax -> Toronto
INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE631', @route10, 2, '2026-12-21 19:30:00', '2026-12-21 21:35:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

INSERT INTO Flight (flightName, routeID, aircraftID, departureTime, arrivalTime, status) VALUES ('AE632', 1, 1, '2026-12-27 09:30:00', '2026-12-27 11:00:00', 'Scheduled');
SET @flight = LAST_INSERT_ID();
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1A', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('1B', 'Business', 495.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2A', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('2B', 'Premium Economy', 325.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3A', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());
INSERT INTO Seat (seatNumber, class, price, isAvailable) VALUES ('3B', 'Economy', 185.00, TRUE);
INSERT INTO FlightSeat (flightID, seatID) VALUES (@flight, LAST_INSERT_ID());

COMMIT;
