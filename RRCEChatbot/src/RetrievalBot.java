import java.util.Random;

public class RetrievalBot {

    private Random random = new Random();

    // ---------- TEMPLATE HELPERS ----------
    private String pick(String[] arr) {
        return arr[random.nextInt(arr.length)];
    }

    // ---------- GENERIC PHRASES ----------
    private String greet() {
        String[] g = {
                "Sure! ",
                "Of course. ",
                "Happy to help. ",
                "Here’s the information you’re looking for. "
        };
        return pick(g);
    }

    private String end() {
        String[] e = {
                " Let me know if you need anything else.",
                " Feel free to ask more questions.",
                " I’m here to help you anytime.",
                ""
        };
        return pick(e);
    }

    // ---------- MAIN RESPONSE ----------
    public String getResponse(String input) {

        input = input.toLowerCase();

        if (input.contains("hi") || input.contains("hello")) {
            String[] replies = {
                    "Hello! How can I assist you with RRCE?",
                    "Hi there! Ask me anything about RRCE.",
                    "Welcome! I’m here to help you with college information."
            };
            return pick(replies);
        }

        if (input.contains("admission")) {
            return greet()
                    + "You can find complete admission details on the official RRCE website: "
                    + "https://www.rrce.org/engineering-college-admissions/"
                    + end();
        }

        if (input.contains("department") || input.contains("cse")) {
            return greet()
                    + "The Computer Science and Engineering department details are available here: "
                    + "https://www.rrce.org/department/computer-science-engineering/"
                    + end();
        }

        if (input.contains("placement")) {
            return greet()
                    + "RRCE has a dedicated placement cell. You can check placement information at: "
                    + "https://www.rrce.org/about-placement/"
                    + end();
        }

        if (input.contains("fees")) {
            return greet()
                    + "Fee details are usually shared during the admission enquiry process."
                    + end();
        }

        if (input.contains("facilities")) {
            return greet()
                    + "RRCE offers well-equipped labs, library facilities, hostels, transportation, and sports infrastructure."
                    + end();
        }

        if (input.contains("contact")) {
            return greet()
                    + "You can contact RRCE using the details provided here: "
                    + "https://www.rrce.org/contact-us/"
                    + end();
        }

        if (input.contains("program") || input.contains("course")) {
            return greet()
                    + "The list of programs offered by RRCE can be found here: "
                    + "https://www.rrce.org/programs/"
                    + end();
        }

        // ---------- FALLBACK (GENERATIVE STYLE) ----------
        String[] fallback = {
                "I’m still learning. Could you please ask about admissions, departments, or placements?",
                "Sorry, I don’t have information on that yet. Try asking about RRCE admissions or facilities.",
                "That’s a good question! Currently, I can help with college-related administrative information."
        };

        return pick(fallback);
    }
}


