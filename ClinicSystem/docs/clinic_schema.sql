Role 4: Database : Islam Safwat - 24100503


CREATE TABLE IF NOT EXISTS patients (
    patient_id   INTEGER PRIMARY KEY,
    name         TEXT NOT NULL,
    contact_info TEXT
);

CREATE TABLE IF NOT EXISTS clinicians (
    clinician_id INTEGER PRIMARY KEY,
    name         TEXT NOT NULL,
    specialty    TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS appointments (
    appointment_id INTEGER PRIMARY KEY,
    patient_id     INTEGER NOT NULL REFERENCES patients(patient_id),
    clinician_id   INTEGER NOT NULL REFERENCES clinicians(clinician_id),
    date           TEXT NOT NULL,
    time           TEXT NOT NULL,
    status         TEXT NOT NULL DEFAULT 'Upcoming'
                   CHECK (status IN ('Upcoming','Completed','Canceled'))
);

-- A clinician can't have two active appointments at the same date & time
CREATE UNIQUE INDEX IF NOT EXISTS no_double_booking
    ON appointments(clinician_id, date, time)
    WHERE status <> 'Canceled';

-- wait_id order = queue order (FIFO)
CREATE TABLE IF NOT EXISTS waiting_list (
    wait_id      INTEGER PRIMARY KEY AUTOINCREMENT,
    clinician_id INTEGER NOT NULL REFERENCES clinicians(clinician_id),
    patient_id   INTEGER NOT NULL REFERENCES patients(patient_id)
);
