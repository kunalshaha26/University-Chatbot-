import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SharnbasvaChatbot {

    // Knowledge base map to store university information
    private static final Map<String, String> knowledgeBase = new HashMap<>();

    public static void main(String[] args) {
        // 1. Initialize the chatbot's knowledge
        initializeKnowledgeBase();

        // 2. Start the chat interface
        Scanner scanner = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println("   Welcome to Sharnbasva University Chatbot");
        System.out.println("=================================================");
        System.out.println("I can help you with info on Courses, Admissions, Contact, and Location.");
        System.out.println("Type 'exit' to quit.");
        
        while (true) {
            System.out.print("\nUser: ");
            String userInput = scanner.nextLine().trim().toLowerCase();

            if (userInput.equals("exit") || userInput.equals("quit") || userInput.equals("bye")) {
                System.out.println("Bot: Thank you for visiting Sharnbasva University. Goodbye!");
                break;
            }

            String response = getBotResponse(userInput);
            System.out.println("Bot: " + response);
        }
        scanner.close();
    }

    // Populates the database with information gathered from the university
    private static void initializeKnowledgeBase() {
        
        // General Info
        knowledgeBase.put("about", 
            "Sharnbasva University is a private university located in Kalaburagi, Karnataka. " +
            "Established in 2017, it is the first private university in the Hyderabad-Karnataka region. " +
            "It offers courses in Engineering, Business, Architecture, and more.");

        // Courses
        knowledgeBase.put("courses", 
            "We offer a wide range of programs:\n" +
            "   - UG: B.Tech (CSE, Civil, E&E, E&C, Mech, AI&DS), B.Arch, BBM, BCA, BBA\n" +
            "   - PG: M.Tech, MBA, MCA, M.Sc, M.Com, M.A.\n" +
            "   - Doctoral: Ph.D. programs in Engineering, Science, and Management.");
        
        // Engineering Specific
        knowledgeBase.put("engineering", 
            "Our Faculty of Engineering & Technology offers B.Tech in:\n" +
            "   1. Computer Science & Engineering\n" +
            "   2. Artificial Intelligence & Data Science\n" +
            "   3. Civil Engineering\n" +
            "   4. Electronics & Communication\n" +
            "   5. Electrical & Electronics\n" +
            "   6. Mechanical Engineering");

        // Admissions
        knowledgeBase.put("admission", 
            "Admissions for 2025-26 are generally based on merit and entrance exams.\n" +
            "   - Engineering: Based on KCET, COMEDK, or University Entrance.\n" +
            "   - MBA/MCA: Based on PGCET or KMAT.\n" +
            "   - Architecture: Based on NATA scores.\n" +
            "   For specific forms, please visit the admission office.");

        // Contact Info
        knowledgeBase.put("contact", 
            "You can reach us at:\n" +
            "   - Phone: 08472-277854 / 9243219188\n" +
            "   - Email: info@suk.edu.in / registrar@sharnbasvauniversity.edu.in\n" +
            "   - Hours: Tue-Sun from 10:00 AM to 5:00 PM");

        // Location / Address
        knowledgeBase.put("address", 
            "Sharnbasva University,\n" +
            "   Sharnbasveshwara Institutions Campus,\n" +
            "   Vidya Nagar, Kalaburagi (Gulbarga) – 585103,\n" +
            "   Karnataka, India.");
        
        // Website
        knowledgeBase.put("website", 
            "Our official websites are:\n" +
            "   - https://suk.edu.in\n" +
            "   - https://sharnbasvauniversity.edu.in");
    }

    // Logic to match user keywords to the knowledge base
    private static String getBotResponse(String input) {
        
        if (input.contains("hello") || input.contains("hi") || input.contains("hey")) {
            return "Hello! How can I assist you today?";
        }
        
        // Search for keywords in the user input
        if (input.contains("course") || input.contains("program") || input.contains("degree")) {
            if (input.contains("engineering") || input.contains("b.tech")) {
                return knowledgeBase.get("engineering");
            }
            return knowledgeBase.get("courses");
        }
        
        if (input.contains("admission") || input.contains("apply") || input.contains("entrance") || input.contains("fees")) {
            return knowledgeBase.get("admission");
        }
        
        if (input.contains("contact") || input.contains("phone") || input.contains("email") || input.contains("call")) {
            return knowledgeBase.get("contact");
        }
        
        if (input.contains("address") || input.contains("location") || input.contains("where") || input.contains("map")) {
            return knowledgeBase.get("address");
        }

        if (input.contains("about") || input.contains("history") || input.contains("what is")) {
            return knowledgeBase.get("about");
        }

        if (input.contains("website") || input.contains("link") || input.contains("url")) {
            return knowledgeBase.get("website");
        }

        // Default response if no keyword matches
        return "I'm sorry, I didn't understand that. Please ask about 'Courses', 'Admissions', 'Contact', or 'Address'.";
    }
}
