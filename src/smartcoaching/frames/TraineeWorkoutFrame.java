package smartcoaching.frames;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import smartcoaching.DBConnection;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import java.io.File;

public class TraineeWorkoutFrame extends JFrame {

    private final Color darkGreen = new Color(57, 69, 46);
    private final Color green = new Color(101, 116, 81);
    private final Color beige = new Color(250, 245, 241);

    private final long purchaseId;
    private final int traineeId;
    private JPanel exercisesPanel;

    public TraineeWorkoutFrame(int traineeId,
            long purchaseId, String planName) {

        this.traineeId = traineeId;
        this.purchaseId = purchaseId;

        setTitle("Smart Coaching - Workout Plan");
        setSize(750, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(beige);

        JLabel title = new JLabel(planName);
        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setForeground(darkGreen);
        title.setBounds(30, 20, 680, 45);
        add(title);

        JLabel subtitle = new JLabel("Your workout exercises");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 15));
        subtitle.setBounds(30, 65, 680, 30);
        add(subtitle);

        exercisesPanel = new JPanel();
        exercisesPanel.setLayout(
                new BoxLayout(exercisesPanel, BoxLayout.Y_AXIS));
        exercisesPanel.setBackground(beige);

        JScrollPane scroll = new JScrollPane(exercisesPanel);
        scroll.setBorder(null);
        scroll.setBounds(30, 110, 675, 420);
        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll);

        JButton back = new JButton("Close");
        back.setBackground(green);
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.setBounds(30, 550, 130, 40);
        add(back);

        back.addActionListener(e -> dispose());
        JButton download = new JButton("Download PDF");
        download.setIcon(new ImageIcon(getClass().getResource("/images/download.png")));
        download.setIconTextGap(10);
        download.setBackground(green);
        download.setForeground(Color.WHITE);
        download.setFocusPainted(false);
        download.setBorderPainted(false);
        download.setBounds(175, 550, 200, 40);
        add(download);
        download.addActionListener(e -> downloadPDF(planName));

        loadExercises();
    }

    private void downloadPDF(String planName) {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Save Workout Plan");
        chooser.setSelectedFile(new File("WorkoutPlan.pdf"));

        if (chooser.showSaveDialog(this)
                != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".pdf")) {
            file = new File(file.getAbsolutePath() + ".pdf");
        }

        if (file.exists() && JOptionPane.showConfirmDialog(
                this, "Replace existing file?",
                "Confirm", JOptionPane.YES_NO_OPTION)
                != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "SELECT e.exercise_name, e.description, "
                + "pe.sets, pe.reps, pe.rest_seconds, pe.instructions "
                + "FROM public.\"Purchase\" pu "
                + "JOIN public.plan_exercise pe "
                + "ON pu.plan_id = pe.plan_id "
                + "JOIN public.exercise e "
                + "ON pe.exercise_id = e.exercise_id "
                + "WHERE pu.purchase_id = ? "
                + "AND pu.trainee_id = ? "
                + "AND LOWER(pu.payment_status) = 'demo' "
                + "ORDER BY pe.exercise_order, pe.plan_exercise_id";

        try (PDDocument document = new PDDocument(); Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, purchaseId);
            ps.setInt(2, traineeId);

            try (ResultSet rs = ps.executeQuery()) {

                int number = 0;

                while (rs.next()) {

                    number++;

                    PDPage page = new PDPage();
                    document.addPage(page);

                    try (PDPageContentStream content
                            = new PDPageContentStream(document, page)) {

                        content.beginText();
                        content.setFont(new PDType1Font(
                                Standard14Fonts.FontName.HELVETICA_BOLD), 24);

                        content.setNonStrokingColor(darkGreen);
                        content.newLineAtOffset(50, 730);
                        content.showText("Smart Coaching");

                        content.setFont(new PDType1Font(
                                Standard14Fonts.FontName.HELVETICA), 12);

                        content.setLeading(20);
                        content.newLine();
                        content.newLine();

                        String[] lines = {
                            "Workout Plan: " + planName,
                            "",
                            "Exercise " + number + ": "
                            + rs.getString("exercise_name"),
                            "",
                            "Sets: " + display(rs.getString("sets")),
                            "Reps: " + display(rs.getString("reps")),
                            "Rest (seconds): "
                            + display(rs.getString("rest_seconds")),
                            "",
                            "Description:",
                            display(rs.getString("description")),
                            "",
                            "Coach Instructions:",
                            display(rs.getString("instructions"))
                        };

                        for (String line : lines) {
                            String clean = line.replaceAll(
                                    "[^\\x20-\\x7E]", " ");

                            while (clean.length() > 75) {
                                content.showText(clean.substring(0, 75));
                                content.newLine();
                                clean = clean.substring(75);
                            }

                            content.showText(clean);
                            content.newLine();
                        }

                        content.endText();
                    }
                }

                if (number == 0) {
                    JOptionPane.showMessageDialog(this,
                            "No exercises available to download.");
                    return;
                }
            }

            document.save(file);

            JOptionPane.showMessageDialog(this,
                    "PDF downloaded successfully!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error downloading PDF.");

            e.printStackTrace();
        }
    }

    private void loadExercises() {

        exercisesPanel.removeAll();

        String sql = "SELECT e.exercise_name, e.description, "
                + "pe.sets, pe.reps, pe.rest_seconds, "
                + "pe.instructions "
                + "FROM public.\"Purchase\" pu "
                + "JOIN public.plan_exercise pe "
                + "ON pu.plan_id = pe.plan_id "
                + "JOIN public.exercise e "
                + "ON pe.exercise_id = e.exercise_id "
                + "WHERE pu.purchase_id = ? "
                + "AND pu.trainee_id = ? "
                + "AND LOWER(pu.payment_status) = 'demo' "
                + "ORDER BY pe.exercise_order, pe.plan_exercise_id";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, purchaseId);
            ps.setInt(2, traineeId);

            try (ResultSet rs = ps.executeQuery()) {

                int number = 0;

                while (rs.next()) {

                    number++;

                    addExerciseCard(
                            number,
                            rs.getString("exercise_name"),
                            rs.getString("description"),
                            rs.getString("sets"),
                            rs.getString("reps"),
                            rs.getString("rest_seconds"),
                            rs.getString("instructions")
                    );
                }

                if (number == 0) {

                    JLabel empty = new JLabel(
                            "No exercises available for this purchase.");

                    empty.setForeground(Color.GRAY);
                    empty.setAlignmentX(Component.CENTER_ALIGNMENT);

                    exercisesPanel.add(Box.createVerticalStrut(40));
                    exercisesPanel.add(empty);
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error loading exercises.");

            e.printStackTrace();
        }

        exercisesPanel.revalidate();
        exercisesPanel.repaint();
    }

    private void addExerciseCard(int number, String name,
            String description, String sets, String reps,
            String rest, String instructions) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel exerciseName = new JLabel(number + ". " + name);
        exerciseName.setFont(new Font("Serif", Font.BOLD, 24));
        exerciseName.setForeground(darkGreen);
        exerciseName.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(exerciseName);

        card.add(Box.createVerticalStrut(10));

        JLabel info = new JLabel(
                "Sets: " + display(sets)
                + "     |     Reps: " + display(reps)
                + "     |     Rest (sec): " + display(rest));

        info.setFont(new Font("SansSerif", Font.BOLD, 15));
        info.setForeground(green);
        info.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(info);

        card.add(Box.createVerticalStrut(12));

        JTextArea text = new JTextArea(
                "Description:\n" + display(description)
                + "\n\nCoach Instructions:\n"
                + display(instructions));

        text.setFont(new Font("SansSerif", Font.PLAIN, 14));
        text.setForeground(Color.DARK_GRAY);
        text.setBackground(Color.WHITE);
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(text);

        exercisesPanel.add(card);
        exercisesPanel.add(Box.createVerticalStrut(12));
    }

    private String display(String value) {

        return value == null || value.trim().isEmpty()
                ? "Not specified" : value;
    }
}
