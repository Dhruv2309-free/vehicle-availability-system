-- Dealership
INSERT INTO dealership (name, address, phone) VALUES ('Chandigarh Motors', 'Sector 17, Chandigarh', '0172-1234567');

-- Vehicles
INSERT INTO vehicle (vin, make, model, year, color, mileage, price, dealership_id, created_at) VALUES
('VIN0001','Honda','City',2020,'White',25000,799999.00,1, now()),
('VIN0002','Maruti','Baleno',2019,'Blue',35000,549999.00,1, now()),
('VIN0003','Hyundai','Creta',2021,'Black',15000,1299999.00,1, now());

-- Vehicle statuses
INSERT INTO vehicle_status (vehicle_id, status, available, location, notes, last_updated) VALUES
(1, 'Available', true, 'Showroom Floor', 'Ready for test drive', now()),
(2, 'Maintenance', false, 'Service Bay 2', 'Engine check', now()),
(3, 'Reserved', false, 'Lot A', 'Customer booking for 2025-11-12', now());
