CREATE TABLE IF NOT EXISTS owners (
                                      id UUID PRIMARY KEY,
                                      full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(255)
    );

CREATE TABLE IF NOT EXISTS cars (
                                    id UUID PRIMARY KEY,
                                    number_plate VARCHAR(20) UNIQUE NOT NULL,

    model VARCHAR(100),
    color VARCHAR(50),
    owner_id UUID NOT NULL
    );

CREATE TABLE IF NOT EXISTS parking_spots (
                                             id UUID PRIMARY KEY,
                                             spot_number VARCHAR(10) UNIQUE NOT NULL,
    is_occupied BOOLEAN DEFAULT FALSE,
    current_booking_id UUID
    );

CREATE TABLE IF NOT EXISTS bookings (
                                        id UUID PRIMARY KEY,
                                        car_id UUID NOT NULL,
                                        spot_id UUID NOT NULL,
                                        start_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                        end_time TIMESTAMP,
                                        is_paid BOOLEAN DEFAULT FALSE,
                                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Внешние ключи
ALTER TABLE cars
    ADD CONSTRAINT fk_car_owner
        FOREIGN KEY (owner_id) REFERENCES owners(id) ON DELETE CASCADE;

ALTER TABLE bookings
    ADD CONSTRAINT fk_booking_car
        FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE CASCADE;

ALTER TABLE bookings
    ADD CONSTRAINT fk_booking_spot
        FOREIGN KEY (spot_id) REFERENCES parking_spots(id) ON DELETE CASCADE;

ALTER TABLE parking_spots
    ADD CONSTRAINT fk_spot_booking
        FOREIGN KEY (current_booking_id) REFERENCES bookings(id) ON DELETE SET NULL;