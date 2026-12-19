Clinic Appointment System - with SQLite database

Open in IntelliJ IDEA:
1. File > Open > choose this "ClinicSystem" folder (the one with src, lib, docs) > Trust Project.
2. If a yellow bar says "Project JDK is not defined", click "Setup SDK" and pick any JDK 17 or newer.
3. Choose "Main" at the top and press the green Run button.

Check it works:
- The console shows: [Database] Connected to clinic.db
- Add a patient, close the program, run it again: the patient is still there
  and the console shows: [Database] Data loaded from clinic.db

clinic.db is created in this folder on first run. Delete it to start again with the sample data.
docs/ has the database design (PDF) and the SQL schema.
Before submitting: write the team names and IDs at the top of each .java file.
