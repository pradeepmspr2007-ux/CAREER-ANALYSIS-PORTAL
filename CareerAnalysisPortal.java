import java.util.*;

public class CareerAnalysisPortal {
    private static Scanner sc = new Scanner(System.in);
    private static Map<String, Student> studentDB = new HashMap<>();
    private static List<College> colleges = new ArrayList<>();

    public static void main(String[] args) {
        seedColleges();  
        System.out.println("===== Welcome to Career Analysis Portal =====");

        while (true) {
            System.out.println("\n1. Signup & Login");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            // Handle input safely
            int choice = getIntInput();

            switch (choice) {
                case 1 -> signupAndLogin();
                case 2 -> login();
                case 3 -> {
                    System.out.println("Thank you for using the portal!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Safe integer input method (avoids crashes)
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }

    // Signup + Auto-login
    private static void signupAndLogin() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (studentDB.containsKey(username)) {
            System.out.println("Username already exists! Please login.");
            return;
        }
        Student s = new Student(username, password);
        studentDB.put(username, s);
        System.out.println("Signup successful! Logged in as " + username);
        dashboard(s);
    }

    // Normal Login
    private static void login() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (studentDB.containsKey(username)
                && studentDB.get(username).getPassword().equals(password)) {
            Student s = studentDB.get(username);
            System.out.println("Login successful! Welcome, " + username);
            dashboard(s);
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    // Dashboard
    private static void dashboard(Student s) {
        while (true) {
            System.out.println("\n===== Student Dashboard =====");
            System.out.println("1. Update Profile");
            System.out.println("2. View All Colleges");
            System.out.println("3. Search Colleges by Cutoff");
            System.out.println("4. Check Eligibility");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> s.updateProfile(sc);
                case 2 -> showAllColleges();
                case 3 -> searchColleges();
                case 4 -> checkEligibility(s);
                case 5 -> {
                    System.out.println("Logged out successfully!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Show all colleges
    private static void showAllColleges() {
        System.out.println("\n===== College Catalog =====");
        for (College c : colleges) c.display();
    }

    // Search by cutoff
    private static void searchColleges() {
        System.out.print("Enter minimum cutoff %: ");
        int minCutoff = getIntInput();

        System.out.println("\nColleges with cutoff >= " + minCutoff + "%:");
        boolean found = false;
        for (College c : colleges) {
            if (c.getCutoff() >= minCutoff) {
                c.display();
                found = true;
            }
        }
        if (!found) System.out.println("No colleges found for that cutoff.");
    }

    // Eligibility check
    private static void checkEligibility(Student s) {
        System.out.println("\nEligible Colleges:");
        boolean found = false;
        for (College c : colleges) {
            if (s.getMarks() >= c.getCutoff() && s.getBudget() >= c.getFee()) {
                c.display();
                found = true;
            }
        }
        if (!found) System.out.println("No colleges match your profile.");
    }

    // Seed Tamil Nadu colleges
    private static void seedColleges() {
        colleges.add(new College("IIT Madras", "B.Tech CSE", 95, 200000, 90));
        colleges.add(new College("111NIT Trichy", "B.Tech ECE", 90, 150000, 85));
        colleges.add(new College("Anna University", "B.E Mechanical", 80, 60000, 75));
        colleges.add(new College("PSG College of Technology", "B.Tech ECE", 88, 120000, 83));
        colleges.add(new College("Coimbatore Institute of Technology", "B.Tech EEE", 85, 110000, 82));
        colleges.add(new College("SSN College of Engineering", "B.Tech IT", 87, 130000, 80));
        colleges.add(new College("Thiagarajar College of Engineering", "B.E Civil", 82, 95000, 78));
        colleges.add(new College("VIT Vellore", "B.Tech CSE", 90, 195000, 88));
        colleges.add(new College("SRM Institute of Science and Technology", "B.Tech ECE", 85, 250000, 84));
        colleges.add(new College("SASTRA University", "B.Tech Mechanical", 80, 160000, 79));
        colleges.add(new College("Velammal Engineering College", "B.E ECE", 78, 100000, 74));
        colleges.add(new College("Rajalakshmi Engineering College", "B.Tech IT", 76, 120000, 72));
        colleges.add(new College("Kumaraguru College of Technology", "B.Tech CSE", 84, 125000, 81));
        colleges.add(new College("Sri Krishna College of Engineering and Technology", "B.Tech ECE", 82, 110000, 79));
        colleges.add(new College("Amrita Vishwa Vidyapeetham, Coimbatore", "B.Tech AI & ML", 88, 200000, 86));
        colleges.add(new College("Hindustan Institute of Technology and Science", "B.Tech Aeronautical", 77, 170000, 70));
        colleges.add(new College("Loyola-ICAM College of Engineering and Technology", "B.Tech Mechanical", 80, 95000, 75));
        colleges.add(new College("Sri Sairam Engineering College", "B.E ECE", 81, 110000, 78));
        colleges.add(new College("Sri Venkateswara College of Engineering", "B.Tech IT", 84, 120000, 80));
        colleges.add(new College("Panimalar Engineering College", "B.E CSE", 75, 90000, 70));
        colleges.add(new College("Saveetha Engineering College", "B.Tech Biomedical", 80, 135000, 76));
        colleges.add(new College("Meenakshi Sundararajan Engineering College", "B.E EEE", 82, 100000, 79));
        colleges.add(new College("St. Joseph's College of Engineering", "B.Tech IT", 83, 130000, 81));
        colleges.add(new College("Jeppiaar Engineering College", "B.Tech CSE", 78, 115000, 74));
        colleges.add(new College("Mepco Schlenk Engineering College", "B.E ECE", 84, 95000, 82));
        colleges.add(new College("Government College of Technology, Coimbatore", "B.E Mechanical", 86, 50000, 84));
        colleges.add(new College("Sri Eshwar College of Engineering", "B.Tech CSE", 80, 95000, 77));
        colleges.add(new College("Kongu Engineering College", "B.Tech ECE", 85, 105000, 82));
        colleges.add(new College("Karunya Institute of Technology and Sciences", "B.Tech Civil", 78, 160000, 75));
        colleges.add(new College("Bannari Amman Institute of Technology", "B.Tech IT", 86, 120000, 83));
        colleges.add(new College("Sri Ramakrishna Engineering College", "B.Tech ECE", 82, 110000, 80));
        colleges.add(new College("Dr. Mahalingam College of Engineering and Technology", "B.Tech Mechanical", 79, 100000, 76));
        colleges.add(new College("Vel Tech Rangarajan Dr. Sagunthala R&D Institute", "B.Tech CSE", 83, 140000, 78));
        colleges.add(new College("Easwari Engineering College", "B.Tech IT", 84, 115000, 80));
        colleges.add(new College("SRM Valliammai Engineering College", "B.E EEE", 78, 100000, 72));
        colleges.add(new College("KCG College of Technology", "B.Tech CSE", 80, 110000, 76));
        colleges.add(new College("Sri Sairam Institute of Technology", "B.Tech ECE", 81, 120000, 78));
        colleges.add(new College("R.M.K. Engineering College", "B.Tech Mechanical", 82, 125000, 80));
        colleges.add(new College("Panimalar Institute of Technology", "B.Tech IT", 79, 95000, 74));
        colleges.add(new College("Adhiyamaan College of Engineering", "B.E Civil", 75, 95000, 70));
        colleges.add(new College("Vel Tech Multi Tech Dr. Rangarajan Dr. Sakunthala", "B.Tech ECE", 82, 110000, 77));
        colleges.add(new College("Karpagam College of Engineering", "B.Tech CSE", 82, 110000, 78));
        colleges.add(new College("SNS College of Technology", "B.Tech IT", 80, 100000, 77));
        colleges.add(new College("Sri Krishna College of Technology", "B.Tech ECE", 81, 105000, 78));
        colleges.add(new College("Dr. N.G.P. Institute of Technology", "B.Tech CSE", 83, 120000, 80));
        colleges.add(new College("PSNA College of Engineering and Technology", "B.Tech EEE", 79, 95000, 74));
        colleges.add(new College("Government College of Engineering, Salem", "B.E Mechanical", 84, 50000, 80));
        colleges.add(new College("Alagappa Chettiar College of Engineering", "B.E Civil", 83, 55000, 79));
        colleges.add(new College("University College of Engineering, Nagercoil", "B.E EEE", 78, 60000, 74));
        colleges.add(new College("K.S. Rangasamy College of Technology", "B.Tech CSE", 83, 110000, 80));
        colleges.add(new College("K.L.N. College of Engineering", "B.Tech ECE", 82, 100000, 78));
        colleges.add(new College("Government College of Engineering, Tirunelveli", "B.E Mechanical", 84, 55000, 80));
        colleges.add(new College("MIT Campus, Anna University", "B.Tech Aerospace", 93, 160000, 88));
        colleges.add(new College("CEG, Anna University, Chennai", "B.E CSE", 92, 150000, 89));
        colleges.add(new College("ACT Campus, Anna University", "B.Tech Information Technology", 89, 145000, 85));
        
    }
}

// ============================
//        Student Class
// ============================
class Student {
    private String username;
    private String password;
    private int marks;
    private int rank;
    private String category;
    private int budget;

    public Student(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getPassword() { return password; }
    public int getMarks() { return marks; }
    public int getBudget() { return budget; }

    public void updateProfile(Scanner sc) {
        System.out.print("Enter marks (%): ");
        marks = Integer.parseInt(sc.nextLine());
        System.out.print("Enter rank: ");
        rank = Integer.parseInt(sc.nextLine());
        System.out.print("Enter category (GEN/OBC/SC/ST): ");
        category = sc.nextLine();
        System.out.print("Enter budget (per year Rs): ");
        budget = Integer.parseInt(sc.nextLine());
        System.out.println("Profile updated successfully!");
    }
}

// ============================
//        College Class
// ============================
class College {
    private String name;
    private String course;
    private int cutoff;
    private int fee;
    private int placementRate;

    public College(String name, String course, int cutoff, int fee, int placementRate) {
        this.name = name;
        this.course = course;
        this.cutoff = cutoff;
        this.fee = fee;
        this.placementRate = placementRate;
    }

    public int getCutoff() { return cutoff; }
    public int getFee() { return fee; }

    public void display() {
        System.out.println(name + " - " + course +
                " | Cutoff: " + cutoff + "%" +
                " | Fee: " + fee +
                " | Placement: " + placementRate + "%");
    }
}