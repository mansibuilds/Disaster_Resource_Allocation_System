import javax.swing.*;
import java.awt.*;

public class main {

    public static void main(String args[]) {

        JFrame frame = new JFrame();
        frame.setTitle("Disaster Resource Allocation System");
        frame.setSize(1200, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Main Panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 247, 244));

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(245, 247, 244));
        header.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 20));

        JLabel heading = new JLabel("Disaster Resource Dashboard");
        heading.setFont(new Font("Trebuchet MS", Font.BOLD, 27));
        heading.setForeground(new Color(40, 55, 48));

        JLabel subtitle = new JLabel(
            "Emergency Response & Resource Management"
        );
        subtitle.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
        subtitle.setForeground(new Color(110, 120, 112));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(new Color(245, 247, 244));

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(6));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(145, 55, 55));
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("");
        logo.setFont(new Font("Trebuchet MS", Font.BOLD, 19));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(30, 10, 35, 10));

        sidebar.add(logo);

        // Sidebar Button Method
        JButton dashboardButton = createButton("Dashboard");
        JButton areasButton = createButton("Affected Areas");
        JButton resourceButton = createButton("Resources");
        JButton allocationButton = createButton("Allocation");
        JButton reportButton = createButton("Reports");

        sidebar.add(dashboardButton);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(areasButton);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(resourceButton);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(allocationButton);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(reportButton);

        // Button Actions
        areasButton.addActionListener(e ->
            AffectedareaFORM.main(new String[]{})
        );

        resourceButton.addActionListener(e ->
            ResourceForm.main(new String[]{})
        );

        allocationButton.addActionListener(
            e-> AllocationForm.main(new String[]{})
        );

        reportButton.addActionListener(
            e -> ReportForm.main(new String[]{})
        );

        // ================= DASHBOARD CONTENT =================

        JPanel content = new JPanel();
        content.setBackground(new Color(245, 247, 244));
        content.setLayout(new BorderLayout(15, 20));
        content.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 30, 30)
        );

        JLabel welcome = new JLabel("Welcome to Disaster Management");
        welcome.setFont(new Font("Trebuchet MS", Font.BOLD, 23));
        welcome.setForeground(new Color(52, 78, 65));

        JLabel description = new JLabel(
            "Monitor affected areas and manage emergency resources efficiently."
        );
        description.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));

        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(new Color(245, 247, 244));

        welcomePanel.add(welcome);
        welcomePanel.add(Box.createVerticalStrut(10));
        welcomePanel.add(description);

        // ================= SUMMARY CARDS =================

        JPanel cards = new JPanel(new GridLayout(2, 2, 20, 20));
        cards.setBackground(new Color(245, 247, 244));

        cards.add(createCard("Affected Areas", "0",
            "Registered disaster locations"));

        cards.add(createCard("Available Resources", "0",
            "Total available stock"));

        cards.add(createCard("Total Allocations", "0",
            "Resources distributed"));

        cards.add(createCard("Pending Requests", "0",
            "Resources still required"));

        JPanel centerPanel = new JPanel(new BorderLayout(20, 30));
        centerPanel.setBackground(new Color(245, 247, 244));

        centerPanel.add(welcomePanel, BorderLayout.NORTH);
        centerPanel.add(cards, BorderLayout.CENTER);

        content.add(centerPanel, BorderLayout.CENTER);

        // ================= ADD COMPONENTS =================

        panel.add(sidebar, BorderLayout.WEST);
        panel.add(header, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);

        frame.add(panel);

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
    }

    // Sidebar Button Design
    public static JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Trebuchet MS", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(145, 55, 55));

        button.setMaximumSize(new Dimension(210, 48));
        button.setPreferredSize(new Dimension(210, 48));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(
            BorderFactory.createEmptyBorder(10, 20, 10, 10)
        );

        return button;
    }

    // Dashboard Card Design
    public static JPanel createCard(
        String title, String value, String description
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(225, 230, 225), 1
            ),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Trebuchet MS", Font.BOLD, 17));
        titleLabel.setForeground(new Color(80, 95, 85));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Trebuchet MS", Font.BOLD, 34));
        valueLabel.setForeground(new Color(52, 78, 65));

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(new Font("Trebuchet MS", Font.PLAIN, 13));
        descriptionLabel.setForeground(Color.GRAY);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(18));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(descriptionLabel);

        return card;
    }
}
