import java.util.HashMap;

public class RuleBasedBot {

    private HashMap<String, String> rules = new HashMap<>();

    public RuleBasedBot() {
        rules.put("hod",
                "The Head of the Computer Science and Engineering department at RRCE can be found on the official department page.\nMore info: https://www.rrce.org/department/computer-science-engineering/");

        rules.put("admission",
                "RRCE admissions are through CET, COMEDK, and management quota.\nMore info: https://www.rrce.org/engineering-college-admissions/");

        rules.put("course",
                "RRCE offers multiple engineering programs including CSE.\nMore info: https://www.rrce.org/programs/");

        rules.put("department",
                "RRCE has dedicated departments for each engineering branch.\nMore info: https://www.rrce.org/department/computer-science-engineering/");

        rules.put("placement",
                "RRCE has a strong placement support system.\nMore info: https://www.rrce.org/about-placement/");

        rules.put("contact",
                "You can contact RRCE using the official contact page.\nMore info: https://www.rrce.org/contact-us/");
    }

    public String getResponse(String userInput) {
        userInput = userInput.toLowerCase();

        for (String key : rules.keySet()) {
            if (userInput.contains(key)) {
                return rules.get(key);
            }
        }
        return null;
    }
}
