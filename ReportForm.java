
import javax.swing.*;
import java.awt.*;

public class ReportForm {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createForm());
    }

    public static void createForm() {

        JFrame frame = new JFrame("Final Allocation Report");
        frame.setSize(850, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Color burgundy = new Color(145, 55, 55);
        Color background = new Color(245, 246, 243);

        JLabel title = new JLabel("Final Allocation Report", JLabel.CENTER);
        title.setOpaque(true);
        title.setBackground(burgundy);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Trebuchet MS", Font.BOLD, 25));
        title.setPreferredSize(new Dimension(850, 70));

        JTextArea output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 13));
        output.setMargin(new Insets(15, 15, 15, 15));
        output.setText("Click Generate Report to create the final report.");

        JButton generate = new JButton("Generate Report");
        generate.setBackground(burgundy);
        generate.setForeground(Color.WHITE);
        generate.setFont(new Font("Trebuchet MS", Font.BOLD, 15));

        generate.addActionListener(e -> {

            AllocationCalculator.Calculation data =
                    AllocationCalculator.calculate();

            if (data == null) {
                output.setText(
                    "Cannot generate report.\n\n" +
                    "Please add affected areas and save available resources first."
                );
                return;
            }

            StringBuilder text = new StringBuilder();

            text.append("       FINAL DISASTER RESOURCE ALLOCATION REPORT\n");
            text.append("====================================================\n\n");

            for (AllocationCalculator.Result r : data.results) {

                text.append("Area: ").append(r.area.areaName).append("\n");
                text.append("Disaster: ").append(r.area.disastertype).append("\n");
                text.append("Population: ").append(r.area.population).append("\n");
                text.append("Severity: ").append(r.area.severity).append("\n");
                text.append("Priority Score: ").append(r.area.calculatePriority()).append("\n\n");

                text.append("Food Allocated: ").append(r.foodAllocated)
                    .append(" | Pending: ").append(r.foodPending).append("\n");

                text.append("Water Allocated: ").append(r.waterAllocated)
                    .append(" | Pending: ").append(r.waterPending).append("\n");

                text.append("Medicines Allocated: ").append(r.medicinesAllocated)
                    .append(" | Pending: ").append(r.medicinesPending).append("\n");

                text.append("Rescue Teams Allocated: ").append(r.teamsAllocated)
                    .append(" | Pending: ").append(r.teamsPending).append("\n");

                text.append("-----------------------------------------------\n\n");
            }

            text.append("FINAL REMAINING RESOURCES\n");
            text.append("============================\n");
            text.append("Food: ").append(data.remaining.food).append("\n");
            text.append("Water: ").append(data.remaining.water).append("\n");
            text.append("Medicines: ").append(data.remaining.medicines).append("\n");
            text.append("Rescue Teams: ").append(data.remaining.rescueTeams).append("\n");

            output.setText(text.toString());
            output.setCaretPosition(0);
        });

        JPanel bottom = new JPanel();
        bottom.setBackground(background);
        bottom.add(generate);

        frame.add(title, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);
        frame.getContentPane().setBackground(background);
        frame.setVisible(true);
    }
}
