import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SmartChatbotUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private RetrievalBot bot;
    private String username;

    public SmartChatbotUI() {

        bot = new RetrievalBot();

        username = JOptionPane.showInputDialog(this, "Enter your name:");
        if (username == null || username.trim().isEmpty()) {
            username = "User";
        }

        setTitle("RRCE College Chatbot");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== LOGO =====
        ImageIcon icon = new ImageIcon(System.getProperty("user.dir") + "/rrce_logo.png");
        Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(img));
        logo.setHorizontalAlignment(JLabel.CENTER);

        JPanel topPanel = new JPanel();
        topPanel.add(logo);
        add(topPanel, BorderLayout.NORTH);

        // ===== CHAT AREA (GUARANTEED) =====
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 5, 5));

        JButton adm = new JButton("Admissions");
        JButton dept = new JButton("Department");
        JButton fees = new JButton("Fees");
        JButton fac = new JButton("Facilities");
        JButton place = new JButton("Placements");

        buttonPanel.add(adm);
        buttonPanel.add(dept);
        buttonPanel.add(fees);
        buttonPanel.add(fac);
        buttonPanel.add(place);

        add(buttonPanel, BorderLayout.WEST);

        // ===== INPUT =====
        JPanel bottomPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        JButton sendBtn = new JButton("Send");

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendBtn, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== EVENTS =====
        sendBtn.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        adm.addActionListener(e ->
                botSay("Admissions info: https://www.rrce.org/engineering-college-admissions/")
        );

        dept.addActionListener(e ->
                botSay("CSE Department: https://www.rrce.org/department/computer-science-engineering/")
        );

        fees.addActionListener(e ->
                botSay("Fee details are available during admission enquiry.")
        );

        fac.addActionListener(e ->
                botSay("RRCE provides labs, library, hostels, transport and sports facilities.")
        );

        place.addActionListener(e ->
                botSay("Placements: https://www.rrce.org/about-placement/")
        );

        setVisible(true);

        // ✅ GUARANTEED WELCOME MESSAGE
        botSay("Hi " + username + ", I am the RRCE College Chatbot. How can I help you?");
    }

    // ===== SEND MESSAGE =====
    private void sendMessage() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) return;

        chatArea.append(username + ": " + text + "\n");
        inputField.setText("");

        String reply = bot.getResponse(text);
        chatArea.append("Bot: " + reply + "\n\n");

        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    // ===== BOT MESSAGE =====
    private void botSay(String message) {
        chatArea.append("Bot: " + message + "\n\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SmartChatbotUI::new);
    }
}
