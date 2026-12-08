import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    static String projectName = "Exam Seating & Invigilator Allocator";

    static StudentManager studentManager = new StudentManager();
    static SessionManager sessionManager = new SessionManager();
    static SeatAllocator seatAllocator = new SeatAllocator();
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Invigilator> invigilators = new ArrayList<>();

    static InvigilatorAllocator invigilatorAllocator = new InvigilatorAllocator();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        rooms.addAll(Room.loadRooms());
        invigilators.addAll(Invigilator.loadInvigilators());

        for (ExamSession s : ExamSession.loadSessions()) {
            sessionManager.addSession(s); // add to the in-memory list only
        }

        try (Connection connection = DatabaseConnection.getConnection()) {

            System.out.println(
                    "MySQL connected successfully!");

        } catch (SQLException e) {

            System.out.println(
                    "Database connection failed!");

            e.printStackTrace();
        }

        displayMainMenu();

        sc.close();

    }

    static int getMenuChoice() {

    try {
        return Integer.parseInt(sc.nextLine().trim());

    } catch (NumberFormatException e) {
        return -1;
    }
}
        static void displayMainMenu() {

    while (true) {

        System.out.println("\n========================================");
        System.out.println("   EXAM SEATING & INVIGILATOR ALLOCATOR");
        System.out.println("========================================");

        System.out.println("\n============= MAIN MENU =============");

        System.out.println("1. Add");
        System.out.println("2. View");
        System.out.println("3. Other Operations");
        System.out.println("4. Allocation");
        System.out.println("5. Reports");
        System.out.println("6. Exit");

        System.out.print("\nEnter your choice: ");

        int choice = getMenuChoice();

        switch (choice) {

            case 1:
                addMenu();
                break;

            case 2:
                viewMenu();
                break;

            case 3:
                otherOperationsMenu();
                break;

            case 4:
                allocationMenu();
                break;

            case 5:
                reportsMenu();
                break;

            case 6:
                System.out.println("Exiting project...");
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}

static void addMenu() {

    while (true) {

        System.out.println("\n============= ADD MENU =============");

        System.out.println("1. Add Student");
        System.out.println("2. Add Room");
        System.out.println("3. Add Invigilator");
        System.out.println("4. Add Exam Session");
        System.out.println("5. Back to Main Menu");

        System.out.print("\nEnter your choice: ");

        int choice = getMenuChoice();

        switch (choice) {

            case 1:
                addStudent();
                return ;

            case 2:
                addRoom();
                return ;

            case 3:
                addInvigilator();
                return ;

            case 4:
                addExamSession();
                return ;

            case 5:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}

static void viewMenu() {

    while (true) {

        System.out.println("\n============= VIEW MENU =============");

        System.out.println("1. View Students");
        System.out.println("2. View Rooms");
        System.out.println("3. View Invigilators");
        System.out.println("4. View Exam Sessions");
        System.out.println("5. View Overflow Students");
        System.out.println("6. Back to Main Menu");

        System.out.print("\nEnter your choice: ");

        int choice = getMenuChoice();

        switch (choice) {

            case 1:
                studentManager.displayStudents();
                return ;

            case 2:
                viewRooms();
                return ;

            case 3:
                viewInvigilators();
                return ;

            case 4:
                sessionManager.displaySessions();
                return ;

            case 5:
                studentManager.displayOverflowStudents();
                return ;

            case 6:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}


static void otherOperationsMenu() {

    while (true) {

        System.out.println("\n========= OTHER OPERATIONS =========");

        System.out.println("1. Search Student");
        System.out.println("2. Remove Student");
        System.out.println("3. View Sorted Roll Numbers");
        System.out.println("4. View Unique Branches");
        System.out.println("5. Search Exam Session");
        System.out.println("6. Generate Session Report");
        System.out.println("7. Back to Main Menu");

        System.out.print("\nEnter your choice: ");

        int choice = getMenuChoice();

        switch (choice) {

            case 1:
                searchStudent();
                return ;

            case 2:
                removeStudent();
                return ;

            case 3:
                studentManager.displaySortedRollNumbers();
                return ;

            case 4:
                studentManager.displayBranches();
                return ;

            case 5:
                searchExamSession();
                return ;

            case 6:
                System.out.println(sessionManager.generateReport());
                return ;

            case 7:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}

static void allocationMenu() {

    System.out.println("\n============= ALLOCATION =============");

    System.out.println("1. Allocate Seating (Single Session)");
    System.out.println("2. Allocate Seating (All Sessions)");
    System.out.println("3. Display Current Seating Chart");
    System.out.println("4. Allocate Invigilators");
    System.out.println("5. View Invigilator Allocations");
    System.out.println("6. View Saved Seating Allocations");
    System.out.println("7. Back to Main Menu");

    System.out.print("\nEnter your choice: ");

    int choice = getMenuChoice();

    switch (choice) {

        case 1:
            allocateSeating();
            break;

        case 2:
            allocateAllSeating();
            break;

        case 3:
            displaySeatingCharts();
            break;

        case 4:
            allocateInvigilators();
            break;

        case 5:
            invigilatorAllocator.displayAllAssignments();
            break;

        case 6:
            displaySavedSeatingAllocations();
            break;

        case 7:
            return;

        default:
            System.out.println("Invalid choice!");
    }
}

static void reportsMenu() {

    while (true) {

        System.out.println("\n============= REPORTS =============");

        System.out.println("1. System Dashboard");
        System.out.println("2. Seating Report");
        System.out.println("3. Invigilator Duty Report");
        System.out.println("4. Back to Main Menu");

        System.out.print("\nEnter your choice: ");

        int choice = getMenuChoice();

        switch (choice) {

            case 1:
                displayDashboard();
                return ;

            case 2:
                displaySeatingReport();
                return ;

            case 3:
                displayInvigilatorDutyReport();
                return ;

            case 4:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}
    // Add a student with validation
    static void addStudent() {

        System.out.print("Enter Roll Number: ");
        String rollNo = sc.nextLine().trim();

        if (!InputValidator.isNotEmpty(rollNo)
                || !InputValidator.isValidRollNo(rollNo)) {
            System.out.println("Invalid roll number!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        if (!InputValidator.isValidName(name)) {
            System.out.println("Invalid name! Use letters and spaces only.");
            return;
        }

        System.out.print("Enter Branch: ");
        String branch = InputValidator.normalize(sc.nextLine());

        if (!InputValidator.isNotEmpty(branch)) {
            System.out.println("Branch cannot be empty!");
            return;
        }

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine().trim();

        if (!InputValidator.isNotEmpty(subject)) {
            System.out.println("Subject cannot be empty!");
            return;
        }

        Student student = new Student(rollNo, name, branch, subject);

        if (studentManager.addStudent(student)) {
            // System.out.println("Student added successfully!");
        } else {
            System.out.println("Duplicate roll number!");
        }
    }

    // Add a room
    static void addRoom() {

        System.out.print("Enter Room ID: ");
        String roomId = sc.nextLine().trim();

        for (Room room : rooms) {
            if (room.getRoomId().equalsIgnoreCase(roomId)) {
                System.out.println("Room ID already exists!");
                return;
            }
        }

        System.out.print("Enter rows: ");
        String rowInput = sc.nextLine();

        System.out.print("Enter columns: ");
        String columnInput = sc.nextLine();

        // Validate numbers before conversion
        if (!InputValidator.isPositiveNumber(rowInput)
                || !InputValidator.isPositiveNumber(columnInput)) {
            System.out.println("Rows and columns must be positive integers!");
            return;
        }

        // Wrapper conversion
        Integer rows = Integer.valueOf(rowInput);
        Integer columns = Integer.valueOf(columnInput);

        Room room = new Room(roomId, rows, columns);

        if (Room.saveRoom(room)) {
            rooms.add(room);
            System.out.println("Room added and saved successfully!");
        } else {
            System.out.println("Room was not added.");
        }
    }

    // Add an invigilator
    static void addInvigilator() {

        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();

        if (!InputValidator.isValidName(name)) {
            System.out.println("Invalid name!");
            return;
        }

        System.out.println("Types: Senior Faculty, Faculty, Lab Assistant");
        System.out.print("Enter type: ");
        String type = sc.nextLine().trim();

        System.out.print("Enter duties completed: ");
        String dutyInput = sc.nextLine();

        if (!dutyInput.matches("\\d+")) {
            System.out.println("Duties must be a number!");
            return;
        }

        Integer duties = Integer.valueOf(dutyInput);

        if (duties < 0) {
            System.out.println("Duties cannot be negative!");
            return;
        }

        Invigilator invigilator = new Invigilator(name, type, duties);

        if (invigilator.getMaxDuties() == 0) {
            System.out.println("Invalid invigilator type!");
            return;
        }

        if (duties > invigilator.getMaxDuties()) {
            System.out.println("Warning: Duties exceed the limit!");
        }

        if (Invigilator.saveInvigilator(invigilator)) {
            invigilators.add(invigilator);
            System.out.println("Invigilator added successfully!");
        }
    }

    // Search student
    static void searchStudent() {

        System.out.print("Enter roll number: ");
        String rollNo = sc.nextLine().trim();

        Student student = studentManager.searchStudent(rollNo);

        if (student != null) {
            student.displayStudent();
        } else {
            System.out.println("Student not found.");
        }
    }

    // Remove student
    static void removeStudent() {

        System.out.print("Enter roll number: ");
        String rollNo = sc.nextLine().trim();

        if (studentManager.removeStudent(rollNo)) {
            // System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Add exam session
    static void addExamSession() {

        System.out.print("Enter subject: ");
        String subject = sc.nextLine().trim();

        if (!InputValidator.isNotEmpty(subject)) {
            System.out.println("Subject cannot be empty!");
            return;
        }

        System.out.print("Enter date (DD-MM-YYYY): ");
        String date = sc.nextLine().trim();

        System.out.print("Enter time slot: ");
        String timeSlot = sc.nextLine().trim();

        if (!InputValidator.isNotEmpty(date)
                || !InputValidator.isNotEmpty(timeSlot)) {
            System.out.println("Date and time cannot be empty!");
            return;
        }

        ExamSession session = new ExamSession(subject, date, timeSlot);

        if (sessionManager.addSession(session)) {
            ExamSession.saveSession(session);
            System.out.println("Exam session added successfully!");
        } else {
            System.out.println("Duplicate exam session!");
        }
    }

    // Search session by subject
    static void searchExamSession() {

        System.out.print("Enter subject: ");
        String subject = sc.nextLine().trim();

        sessionManager.searchBySubject(subject);
    }

    // Display rooms
    static void viewRooms() {

        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
            return;
        }

        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    // Display invigilators
    static void viewInvigilators() {

        if (invigilators.isEmpty()) {
            System.out.println("No invigilators available.");
            return;
        }

        for (Invigilator invigilator : invigilators) {
            invigilator.displayInvigilator();
        }
    }

    /// Allocates students across available rooms.
    // Allocates seating for one selected exam session.
    // Allocate seating for one selected session
static void allocateSeating() {

    ArrayList<ExamSession> sessions = sessionManager.getSessions();

    if (sessions.isEmpty()) {
        System.out.println("No exam sessions available!");
        return;
    }

    System.out.println("\n===== AVAILABLE EXAM SESSIONS =====");

    for (int i = 0; i < sessions.size(); i++) {

        ExamSession session = sessions.get(i);

        System.out.println(
                (i + 1) + ". " +
                session.getSubject() + " | " +
                session.getDate() + " | " +
                session.getTimeSlot());
    }

    System.out.print("\nSelect exam session: ");

    int choice = getMenuChoice();

    if (choice < 1 || choice > sessions.size()) {
        System.out.println("Invalid session choice!");
        return;
    }

    allocateSeatingForSession(sessions.get(choice - 1));
}

static boolean allocateSeatingForSession(ExamSession selectedSession) {

    String selectedSubject = selectedSession.getSubject();

    ArrayList<Student> allStudents = studentManager.getStudents();

    if (allStudents.isEmpty() || rooms.isEmpty()) {

        System.out.println("Students or rooms are unavailable!");
        return false;
    }

    // Find students belonging to this exam subject.

    ArrayList<Student> sessionStudents = new ArrayList<>();

    for (Student student : allStudents) {

        if (student.getSubject().equalsIgnoreCase(selectedSubject)) {
            sessionStudents.add(student);
        }
    }

    if (sessionStudents.isEmpty()) {

        System.out.println("No students registered for " + selectedSubject);

        return false;
    }

    // Clear previous in-memory seating.

    studentManager.clearOverflowStudents();

    for (Room room : rooms) {

        String[][] seats = room.getSeats();

        for (int row = 0; row < seats.length; row++) {

            for (int col = 0; col < seats[row].length; col++) {

                seats[row][col] = null;
            }
        }
    }

    int studentIndex = 0;

    System.out.println("\nAllocating seating for: " + selectedSubject);

    System.out.println("Total students: " + sessionStudents.size());

    // Allocate students room by room.

    for (Room room : rooms) {

        if (studentIndex >= sessionStudents.size()) {
            break;
        }

        int groupSize = Math.min(
                room.getCapacity(),
                sessionStudents.size() - studentIndex);

        boolean allocated = false;

        while (groupSize > 0) {

            ArrayList<Student> group = new ArrayList<>();

            for (int i = 0; i < groupSize; i++) {

                group.add(sessionStudents.get(studentIndex + i));
            }

            ArrayList<Student> allocatedStudents =
                    new ArrayList<>(seatAllocator.allocateSeats(room, group));

            if (allocatedStudents.size() == group.size()) {

                System.out.println(
                        "Allocated " + groupSize +
                        " students in " + room.getRoomId());

                studentIndex += groupSize;

                allocated = true;

                break;
            }

            groupSize--;
        }

        if (!allocated) {

            System.out.println(
                    "Unable to allocate students in " + room.getRoomId());
        }
    }

    // Handle overflow students.

    while (studentIndex < sessionStudents.size()) {

        studentManager.addToOverflow(
                sessionStudents.get(studentIndex));

        studentIndex++;
    }

    // Save allocation in MySQL.

    boolean saved = saveSeatingAllocation(selectedSession);

    if (!saved) {

        System.out.println("Database saving failed!");

        return false;
    }

    int overflow = studentManager.getOverflowCount();

    int seated = sessionStudents.size() - overflow;

    System.out.println("\n===== ALLOCATION COMPLETED =====");

    System.out.println("Subject: " + selectedSubject);

    System.out.println("Total Students: " + sessionStudents.size());

    System.out.println("Students Seated: " + seated);

    System.out.println("Overflow Students: " + overflow);

    System.out.println("Seating saved in MySQL successfully!");

    return true;
}

static void allocateAllSeating() {

    ArrayList<ExamSession> sessions = sessionManager.getSessions();

    if (sessions.isEmpty()) {

        System.out.println("No exam sessions available!");

        return;
    }

    int successful = 0;
    int failed = 0;

    System.out.println("\n===== ALLOCATING ALL EXAM SESSIONS =====");

    for (ExamSession session : sessions) {

        System.out.println("\n==================================");

        System.out.println("Subject: " + session.getSubject());

        System.out.println("Date: " + session.getDate());

        System.out.println("Time: " + session.getTimeSlot());

        System.out.println("==================================");

        boolean result = allocateSeatingForSession(session);

        if (result) {
            successful++;
        } else {
            failed++;
        }
    }

    System.out.println("\n========== FINAL SUMMARY ==========");

    System.out.println("Total Sessions: " + sessions.size());

    System.out.println("Successful Allocations: " + successful);

    System.out.println("Failed Allocations: " + failed);

    System.out.println("==================================");
}

    // Save generated seating allocation in MySQL
static boolean saveSeatingAllocation(ExamSession session) {

    String findSessionSQL =
            "SELECT id FROM exam_sessions "
          + "WHERE subject = ? AND exam_date = ? AND time_slot = ?";

    String deleteOldAllocationSQL =
            "DELETE FROM seating_allocations WHERE session_id = ?";

    String insertAllocationSQL =
            "INSERT INTO seating_allocations (session_id) VALUES (?)";

    String insertStudentSQL =
            "INSERT INTO student_seating "
          + "(allocation_id, roll_no, room_id, seat_row, column_number) "
          + "VALUES (?, ?, ?, ?, ?)";

    try (Connection connection = DatabaseConnection.getConnection()) {

        connection.setAutoCommit(false);

        try {

            // STEP 1: Find the database ID of selected exam session.

            int sessionId;

            try (PreparedStatement ps =
                    connection.prepareStatement(findSessionSQL)) {

                ps.setString(1, session.getSubject());
                ps.setString(2, session.getDate());
                ps.setString(3, session.getTimeSlot());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException(
                                "Exam session not found in database!");
                    }

                    sessionId = rs.getInt("id");
                }
            }

            // STEP 2: Remove previous allocation for this session.
            // ON DELETE CASCADE removes its previous seating records
            // and invigilator assignments too.

            try (PreparedStatement ps =
                    connection.prepareStatement(deleteOldAllocationSQL)) {

                ps.setInt(1, sessionId);
                ps.executeUpdate();
            }

            // STEP 3: Create a new seating allocation.

            int allocationId;

            try (PreparedStatement ps =
                    connection.prepareStatement(
                            insertAllocationSQL,
                            Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, sessionId);
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (!rs.next()) {
                        throw new SQLException(
                                "Could not generate allocation ID!");
                    }

                    allocationId = rs.getInt(1);
                }
            }

            // STEP 4: Prepare student seating insertion.

            int totalStudentsSaved = 0;

            try (PreparedStatement ps =
                    connection.prepareStatement(insertStudentSQL)) {

                for (Room room : rooms) {

                    String[][] seats = room.getSeats();

                    for (int row = 0; row < seats.length; row++) {

                        for (int col = 0; col < seats[row].length; col++) {

                            String rollNo = seats[row][col];

                            // Ignore empty seats.
                            if (rollNo == null) {
                                continue;
                            }

                            ps.setInt(1, allocationId);
                            ps.setString(2, rollNo);
                            ps.setString(3, room.getRoomId());

                            // Store positions starting from 1.
                            ps.setInt(4, row + 1);
                            ps.setInt(5, col + 1);

                            ps.addBatch();

                            totalStudentsSaved++;
                        }
                    }
                }

                if (totalStudentsSaved == 0) {
                    throw new SQLException(
                            "No students were allocated!");
                }

                ps.executeBatch();
            }

            // STEP 5: Commit all database changes.

            connection.commit();

            System.out.println("\nSeating saved successfully in MySQL!");
            System.out.println("Allocation ID: " + allocationId);
            System.out.println("Students saved: " + totalStudentsSaved);

            return true;

        } catch (SQLException e) {

            connection.rollback();

            System.out.println("Seating allocation could not be saved.");
            System.out.println("Transaction rolled back.");
            System.out.println(e.getMessage());

            return false;
        }

    } catch (SQLException e) {

        System.out.println("Database error while saving seating.");
        System.out.println(e.getMessage());

        return false;
    }
}
static void displaySavedSeatingAllocations() {

    String sql =
            "SELECT sa.allocation_id, " +
            "es.subject, es.exam_date, es.time_slot, " +
            "s.roll_no, s.name, " +
            "ss.room_id, ss.seat_row, ss.column_number " +

            "FROM seating_allocations sa " +

            "JOIN exam_sessions es " +
            "ON sa.session_id = es.id " +

            "JOIN student_seating ss " +
            "ON sa.allocation_id = ss.allocation_id " +

            "JOIN students s " +
            "ON ss.roll_no = s.roll_no " +

            "ORDER BY sa.allocation_id, " +
            "ss.room_id, ss.seat_row, ss.column_number";

    try (Connection con = DatabaseConnection.getConnection();

         PreparedStatement ps = con.prepareStatement(sql);

         ResultSet rs = ps.executeQuery()) {

        boolean found = false;

        System.out.println("\n========== SAVED SEATING ALLOCATIONS ==========");

        while (rs.next()) {

            found = true;

            System.out.printf(
                    "Allocation ID: %d | Subject: %s | Date: %s | Time: %s%n",
                    rs.getInt("allocation_id"),
                    rs.getString("subject"),
                    rs.getString("exam_date"),
                    rs.getString("time_slot")
            );

            System.out.printf(
                    "Roll No: %s | Name: %s | Room: %s | Row: %d | Column: %d%n",
                    rs.getString("roll_no"),
                    rs.getString("name"),
                    rs.getString("room_id"),
                    rs.getInt("seat_row"),
                    rs.getInt("column_number")
            );

            System.out.println("-----------------------------------------------");
        }

        if (!found) {

            System.out.println("No saved seating allocations found!");
        }

    } catch (SQLException e) {

        System.out.println("Error retrieving saved allocations!");

        e.printStackTrace();
    }
}

    // Displays the seating arrangement of all rooms
   static void displaySeatingCharts() {

    if (rooms.isEmpty()) {
        System.out.println("No rooms available!");
        return;
    }

    boolean occupiedRoomFound = false;

    for (Room room : rooms) {

        String[][] seats = room.getSeats();

        int occupied = 0;

        // Count occupied seats
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] != null) {
                    occupied++;
                }
            }
        }

        // Skip completely empty rooms
        if (occupied == 0) {
            continue;
        }

        occupiedRoomFound = true;

        System.out.println("\n================================");
        System.out.println("Room: " + room.getRoomId());
        System.out.println("Students: " + occupied);
        System.out.println("================================");

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == null) {
                    System.out.print("[ EMPTY ] ");
                } else {
                    System.out.print("[ " + seats[i][j] + " ] ");
                }
            }

            System.out.println();
        }
    }

    if (!occupiedRoomFound) {
        System.out.println("No seating allocations available!");
    }
}

    // Allocates invigilators for the selected exam session
    static void allocateInvigilators() {

        if (invigilators.isEmpty()) {
            System.out.println("No invigilators available!");
            return;
        }

        if (rooms.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }

        ArrayList<ExamSession> sessions = sessionManager.getSessions();

        if (sessions.isEmpty()) {
            System.out.println("No exam sessions available!");
            return;
        }

        // Display sessions with index numbers
        System.out.println("\n===== AVAILABLE EXAM SESSIONS =====");

        for (int i = 0; i < sessions.size(); i++) {
            ExamSession session = sessions.get(i);

            System.out.println((i + 1) + ". "
                    + session.getSubject() + " | "
                    + session.getDate() + " | "
                    + session.getTimeSlot());
        }

        System.out.print("Select exam session number: ");

        int sessionChoice;

        try {
            sessionChoice = Integer.valueOf(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid selection!");
            return;
        }

        if (sessionChoice < 1 || sessionChoice > sessions.size()) {
            System.out.println("Invalid session number!");
            return;
        }

        ExamSession selectedSession = sessions.get(sessionChoice - 1);

        AtomicBoolean allocatedAny = new AtomicBoolean(false);

        ArrayList<Thread> allocationThreads = new ArrayList<>();

        // Create one worker thread for each room that has students.
        for (Room room : rooms) {

            String[][] seats = room.getSeats();
            int studentCount = 0;

            // Count students in the room.
            for (int row = 0; row < seats.length; row++) {
                for (int col = 0; col < seats[row].length; col++) {

                    if (seats[row][col] != null) {
                        studentCount++;
                    }
                }
            }

            // Do not create a worker for an empty room.
            if (studentCount == 0) {
                continue;
            }

            final Room roomForTask = room;
            final int studentsForTask = studentCount;

            // PHASE 8: Define the task using Runnable.
            Runnable allocationTask = new Runnable() {

                @Override
                public void run() {

                    boolean success;

                    /*
                     * PHASE 9:
                     * Synchronization prevents multiple threads
                     * from accessing the allocator simultaneously.
                     */
                    synchronized (invigilatorAllocator) {

                        success = invigilatorAllocator.allocate(
                                roomForTask,
                                selectedSession,
                                invigilators,
                                studentsForTask);
                    }

                    // Thread-safe update of the shared result.
                    if (success) {
                        allocatedAny.set(true);
                    }
                }
            };

            // Create a separate worker thread for this room.
            Thread worker = new Thread(
                    allocationTask,
                    "Allocation-" + room.getRoomId());

            // Normal thread priority.
            worker.setPriority(Thread.NORM_PRIORITY);

            // Non-daemon thread.
            worker.setDaemon(false);

            allocationThreads.add(worker);

            // Start the worker thread.
            worker.start();
        }

        /*
         * PHASE 8:
         * The main thread waits until all allocation workers finish.
         */
        for (Thread worker : allocationThreads) {

            try {

                worker.join();

            } catch (InterruptedException e) {

                // Request interruption of all allocation workers.
                for (Thread runningWorker : allocationThreads) {
                    runningWorker.interrupt();
                }

                // Restore the main thread's interrupted status.
                Thread.currentThread().interrupt();

                System.out.println(
                        "Waiting for allocation was interrupted.");

                return;
            }
        }

        // Display the final allocation result.
        if (allocatedAny.get()) {

            System.out.println(
                    "Concurrent allocation process completed.");

        } else {

            System.out.println(
                    "No invigilator allocation was completed.");
        }
    }

    // Displays overall project statistics
    static void displayDashboard() {

        // Count registered students
        int totalStudents = studentManager.getStudents().size();

        // Count registered rooms
        int totalRooms = rooms.size();

        // Calculate total room capacity
        int totalCapacity = 0;

        for (Room room : rooms) {
            totalCapacity += room.getCapacity();
        }

        // Count exam sessions and invigilators
        int totalSessions = sessionManager.getSessions().size();
        int totalInvigilators = invigilators.size();

        // Display dashboard
        System.out.println("\n========== SYSTEM DASHBOARD ==========");

        System.out.printf("%-28s: %d%n",
                "Total Students", totalStudents);

        System.out.printf("%-28s: %d%n",
                "Total Rooms", totalRooms);

        System.out.printf("%-28s: %d%n",
                "Total Room Capacity", totalCapacity);

        System.out.printf("%-28s: %d%n",
                "Total Exam Sessions", totalSessions);

        System.out.printf("%-28s: %d%n",
                "Total Invigilators", totalInvigilators);

        System.out.println("======================================");
    }

    // Displays seating details and statistics for all rooms
    static void displaySeatingReport() {

        if (rooms.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }

        int totalCapacity = 0;
        int totalSeated = 0;

        System.out.println("\n========== SEATING REPORT ==========");

        for (Room room : rooms) {

            String[][] seats = room.getSeats();

            int occupied = 0;

            // Count occupied seats
            for (int row = 0; row < seats.length; row++) {

                for (int col = 0; col < seats[row].length; col++) {

                    if (seats[row][col] != null) {
                        occupied++;
                    }
                }
            }

            int capacity = room.getCapacity();
            int emptySeats = capacity - occupied;

            totalCapacity += capacity;
            totalSeated += occupied;

            // Display room information
            System.out.println("\n------------------------------------");

            System.out.println("Room ID       : " + room.getRoomId());

            System.out.println("Rows          : " + room.getRows());

            System.out.println("Columns       : " + room.getColumns());

            System.out.println("Capacity      : " + capacity);

            System.out.println("Students      : " + occupied);

            System.out.println("Empty Seats   : " + emptySeats);

            // Display seating chart
            System.out.println("\nSeating Chart:");

            for (int row = 0; row < seats.length; row++) {

                for (int col = 0; col < seats[row].length; col++) {

                    if (seats[row][col] == null) {

                        System.out.printf("[ %-10s ]", "EMPTY");

                    } else {

                        System.out.printf("[ %-10s ]", seats[row][col]);
                    }
                }

                System.out.println();
            }
        }

        // Calculate overall statistics
        int totalStudents = studentManager.getStudentCount();

        int overflowStudents = studentManager.getOverflowCount();

        int emptySeats = totalCapacity - totalSeated;

        System.out.println("\n========== OVERALL SUMMARY ==========");

        System.out.println("Registered Students : " + totalStudents);

        System.out.println("Total Room Capacity : " + totalCapacity);

        System.out.println("Students Seated     : " + totalSeated);

        System.out.println("Empty Seats         : " + emptySeats);

        System.out.println("Overflow Students   : " + overflowStudents);

        // Display overflow student details
        if (overflowStudents > 0) {

            System.out.println("\n========== OVERFLOW DETAILS ==========");

            studentManager.displayOverflowStudents();

        } else {

            System.out.println("\nNo overflow students.");
        }

        System.out.println("======================================");
    }

    // Displays duty information for all invigilators
    static void displayInvigilatorDutyReport() {

        if (invigilators.isEmpty()) {
            System.out.println("No invigilators available!");
            return;
        }

        int totalDuties = 0;
        int totalMaxDuties = 0;
        int totalRemainingDuties = 0;

        System.out.println("\n========== INVIGILATOR DUTY REPORT ==========");

        System.out.printf(
                "%-20s %-20s %-15s %-15s %-15s%n",
                "Name",
                "Type",
                "Completed",
                "Maximum",
                "Remaining");

        System.out.println(
                "--------------------------------------------------------------------------");

        for (Invigilator invigilator : invigilators) {

            int completed = invigilator.getDutiesSoFar();

            int maximum = invigilator.getMaxDuties();

            int remaining = Math.max(0, maximum - completed);

            totalDuties += completed;
            totalMaxDuties += maximum;
            totalRemainingDuties += remaining;

            System.out.printf(
                    "%-20s %-20s %-15d %-15d %-15d%n",
                    invigilator.getName(),
                    invigilator.getType(),
                    completed,
                    maximum,
                    remaining);
        }

        System.out.println(
                "--------------------------------------------------------------------------");

        System.out.println("\n========== OVERALL SUMMARY ==========");

        System.out.println("Total Invigilators      : " + invigilators.size());

        System.out.println("Total Completed Duties : " + totalDuties);

        System.out.println("Total Duty Capacity    : " + totalMaxDuties);

        System.out.println("Remaining Duty Capacity: " + totalRemainingDuties);

        System.out.println("=====================================");
    }

}
