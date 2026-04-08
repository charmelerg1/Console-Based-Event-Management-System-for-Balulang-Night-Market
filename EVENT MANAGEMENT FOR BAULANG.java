import java.util.*; 
 
public class NightMarketSystem { 
 
    static Scanner sc = new Scanner(System.in); 
 
       static boolean[] stalls = new boolean[10]; // false = available 
    static String[] vendors = new String[10]; 
 
    static List<String> performers = new ArrayList<>(); 
 
    public static void main(String[] args) { 
 
        boolean running = true; 
 
        while (running) { 
 
            // MAIN MENU 
            System.out.println("\n=== MAIN MENU ==="); 
            System.out.println("1. Stall Selection"); 
            System.out.println("2. Payment"); 
            System.out.println("3. Register Performer"); 
            System.out.println("4. Event Highlights"); 
            System.out.println("5. Exit"); 
 
            System.out.print("Enter choice: "); 
            int choice = sc.nextInt(); 
            sc.nextLine(); 
 
            switch (choice) { 
 
                case 1: 
                    stallSelection(); 
                    break; 
 
                case 2: 
                    stallPayment(); 
                    break; 
 
                case 3: 
                    performerRegistration(); 
                    break; 
 
                case 4: 
                    eventHighlights(); 
                    break; 
 
                case 5: 
                    System.out.println("Closing system..."); 
                    running = false; 
                    break; 
 
                default: 
                    System.out.println("Invalid Info"); 
            } 
        } 
    } 
 
    // ========================= 
    // STALL SELECTION 
    // ========================= 
    static void stallSelection() { 
 
        System.out.println("\n--- Stall Selection ---"); 
 
        // Retrieve + Display stall list 
        for (int i = 1; i < stalls.length; i++) { 
            System.out.println("Stall " + i + ": " + (stalls[i] ? "Occupied" : "Available")); 
        } 
 
        System.out.print("Input Stall Number: "); 
        int stallNum = sc.nextInt(); 
        sc.nextLine(); 
 
        if (stallNum < 1 || stallNum >= stalls.length) { 
            System.out.println("Invalid stall number."); 
            return; 
        } 
 
        // Check availability 
        if (!stalls[stallNum]) { 
            System.out.print("Enter your name: "); 
            String name = sc.nextLine(); 
 
            stalls[stallNum] = true; 
            vendors[stallNum] = name; 
 
            System.out.println("Stall is available for you!"); 
            System.out.println("Stall Number: " + stallNum); 
            System.out.println("Vendor Name: " + name); 
 
        } else { 
            System.out.println("Show Occupied Info"); 
            System.out.println("Vendor: " + vendors[stallNum]); 
        } 
    } 
 
    // ========================= 
    // STALL PAYMENT 
    // ========================= 
    static void stallPayment() { 
 
        System.out.println("\n--- Stall Payment ---"); 
 
        System.out.print("Enter Vendor Name: "); 
        String name = sc.nextLine(); 
 
        int stallIndex = -1; 
 
        for (int i = 0; i < vendors.length; i++) { 
            if (name.equalsIgnoreCase(vendors[i])) { 
                stallIndex = i; 
                break; 
            } 
        } 
 
        // Check if vendor exists 
        if (stallIndex == -1) { 
            System.out.println("Vendor does not exist!"); 
            return; 
        } 
 
        System.out.println("Select payment method:"); 
        System.out.println("1. Cash"); 
        System.out.println("2. GCash"); 
 
        int method = sc.nextInt(); 
        sc.nextLine(); 
 
        if (method == 1) { 
            // CASH 
            System.out.print("Input payment amount: "); 
            double amount = sc.nextDouble(); 
 
            System.out.println("Recording payment..."); 
            System.out.println("Payment successful!"); 
 
        } else if (method == 2) { 
            // GCASH 
            System.out.print("Enter GCash Number: "); 
            String number = sc.nextLine(); 
 
            System.out.print("Enter PIN: "); 
            String pin = sc.nextLine(); 
 
            System.out.print("Enter Amount: "); 
            double amount = sc.nextDouble(); 
 
            System.out.println("Processing..."); 
            System.out.println("Payment Successful!"); 
 
        } else { 
            System.out.println("Invalid Info"); 
        } 
    } 
 
    // ========================= 
    // PERFORMER REGISTRATION 
    // ========================= 
    static void performerRegistration() { 
 
        System.out.println("\n--- Performer Registration ---"); 
 
        System.out.print("Enter Name: "); 
        String name = sc.nextLine(); 
 
        System.out.print("Enter Date: "); 
        String date = sc.nextLine(); 
 
        System.out.print("Enter Time: "); 
        String time = sc.nextLine(); 
 
        String entry = name + " - " + date + " - " + time; 
 
        // Check if same schedule exists 
        boolean conflict = false; 
 
        for (String p : performers) { 
            if (p.contains(date) && p.contains(time)) { 
                conflict = true; 
                break; 
            } 
        } 
 
        if (conflict) { 
            System.out.println("Schedule conflict!"); 
            System.out.println("Displaying available slots..."); 
        } else { 
            performers.add(entry); 
            System.out.println("Registration Saved!"); 
        } 
 
        // Display performers per day 
        System.out.println("\nPerformers:"); 
        for (String p : performers) { 
            System.out.println(p); 
        } 
    } 
 
    // ========================= 
    // EVENT HIGHLIGHTS 
    // ========================= 
    static void eventHighlights() { 
 
        System.out.println("\n--- Event Highlights ---"); 
        System.out.println("Display highlights..."); 
        System.out.println("Night Market with food, music, and performances!"); 
    } 
} 
 
