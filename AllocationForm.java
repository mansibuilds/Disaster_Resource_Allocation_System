
import javax.swing.*;
import java.awt.*;

public class AllocationForm {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createForm());
    }

    public static void createForm() {

        JFrame frame = new JFrame("Resource Allocation");
        frame.setSize(850, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Color burgundy = new Color(145, 55, 55);
        Color background = new Color(245, 246, 243);

        JLabel title = new JLabel("Resource Allocation", JLabel.CENTER);
        title.setOpaque(true);
        title.setBackground(burgundy);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Trebuchet MS", Font.BOLD, 25));
        title.setPreferredSize(new Dimension(850, 70));

        JTextArea output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 13));
        output.setMargin(new Insets(15, 15, 15, 15));
        output.setText("Click Calculate Allocation to view the results.");

        JButton calculate = new JButton("Calculate Allocation");
        calculate.setBackground(burgundy);
        calculate.setForeground(Color.WHITE);
        calculate.setFont(new Font("Trebuchet MS", Font.BOLD, 15));

        calculate.addActionListener(e -> {

            AllocationCalculator.Calculation data =
                    AllocationCalculator.calculate();

            if (data == null) {
                output.setText(
                    "Cannot calculate allocation.\n\n" +
                    "Please add at least one affected area and save available resources."
                );
                return;
            }

            StringBuilder text = new StringBuilder();

            text.append("          RESOURCE ALLOCATION RESULTS\n");
            text.append("================================================\n\n");

            for (AllocationCalculator.Result r : data.results) {

                text.append("AREA: ").append(r.area.areaName).append("\n");
                text.append("Disaster: ").append(r.area.disastertype).append("\n");
                text.append("Priority: ").append(r.area.calculatePriority()).append("\n\n");

                text.append("Resource       Required   Allocated   Pending\n");
                text.append("------------------------------------------------\n");

                text.append(String.format("Food           %-10d %-11d %d%n",
                        r.area.foodRequired, r.foodAllocated, r.foodPending));

                text.append(String.format("Water          %-10d %-11d %d%n",
                        r.area.waterRequired, r.waterAllocated, r.waterPending));

                text.append(String.format("Medicines      %-10d %-11d %d%n",
                        r.area.medicinesRequired, r.medicinesAllocated,
                        r.medicinesPending));

                text.append(String.format("Rescue Teams   %-10d %-11d %d%n",
                        r.area.rescueTeamsRequired, r.teamsAllocated,
                        r.teamsPending));

                text.append("\n------------------------------------------------\n\n");
            }

            text.append("REMAINING RESOURCES\n");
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
        bottom.add(calculate);

        frame.add(title, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);
        frame.getContentPane().setBackground(background);
        frame.setVisible(true);
    }
}
