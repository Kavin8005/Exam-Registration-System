import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        JFrame f = new JFrame("Smart Online Exam Registration System");
        f.setSize(850, 700);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.getContentPane().setBackground(new Color(235, 245, 255));

        JLabel title = new JLabel("Smart Online Exam Registration System");
        title.setBounds(120, 20, 600, 40);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        f.add(title);

        JLabel college = new JLabel("KAVIN COLLEGE OF ENGINEERING");
        college.setBounds(210, 60, 400, 30);
        college.setFont(new Font("Arial", Font.BOLD, 18));
        f.add(college);

        JLabel nameLbl = new JLabel("Student Name:");
        nameLbl.setBounds(80, 120, 150, 30);
        f.add(nameLbl);

        JTextField name = new JTextField();
        name.setBounds(250, 120, 350, 30);
        f.add(name);

        JLabel regLbl = new JLabel("Register No:");
        regLbl.setBounds(80, 170, 150, 30);
        f.add(regLbl);

        JTextField reg = new JTextField();
        reg.setBounds(250, 170, 350, 30);
        f.add(reg);

        JLabel deptLbl = new JLabel("Department:");
        deptLbl.setBounds(80, 220, 150, 30);
        f.add(deptLbl);

        String[] departments = {"B.Tech IT", "CSE", "ECE", "EEE", "MECH", "CIVIL"};
        JComboBox<String> dept = new JComboBox<>(departments);
        dept.setBounds(250, 220, 350, 30);
        f.add(dept);

        JLabel semLbl = new JLabel("Semester:");
        semLbl.setBounds(80, 270, 150, 30);
        f.add(semLbl);

        String[] semesters = {"1", "2", "3", "4", "5", "6", "7", "8"};
        JComboBox<String> sem = new JComboBox<>(semesters);
        sem.setBounds(250, 270, 350, 30);
        f.add(sem);

        JLabel examLbl = new JLabel("Exam Type:");
        examLbl.setBounds(80, 320, 150, 30);
        f.add(examLbl);

        String[] exams = {"Internal Exam", "Semester Exam", "Arrear Exam", "Model Exam"};
        JComboBox<String> exam = new JComboBox<>(exams);
        exam.setBounds(250, 320, 350, 30);
        f.add(exam);

        JLabel subLbl = new JLabel("Subject:");
        subLbl.setBounds(80, 370, 150, 30);
        f.add(subLbl);

        JTextField subject = new JTextField();
        subject.setBounds(250, 370, 350, 30);
        f.add(subject);

        JLabel feeLbl = new JLabel("Fee Status:");
        feeLbl.setBounds(80, 420, 150, 30);
        f.add(feeLbl);

        String[] fees = {"Paid", "Not Paid"};
        JComboBox<String> fee = new JComboBox<>(fees);
        fee.setBounds(250, 420, 350, 30);
        f.add(fee);

        JLabel photo = new JLabel("PHOTO");
        photo.setBounds(670, 160, 100, 120);
        photo.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        photo.setHorizontalAlignment(SwingConstants.CENTER);
        f.add(photo);

        JTextArea output = new JTextArea();
        output.setBounds(80, 540, 690, 90);
        output.setEditable(false);
        output.setFont(new Font("Arial", Font.PLAIN, 15));
        f.add(output);

        JButton register = new JButton("Register");
        register.setBounds(120, 480, 130, 35);
        f.add(register);

        JButton clear = new JButton("Clear");
        clear.setBounds(320, 480, 130, 35);
        f.add(clear);

        JButton hallTicket = new JButton("Generate Hall Ticket");
        hallTicket.setBounds(520, 480, 190, 35);
        f.add(hallTicket);

        final String[] details = {""};

        register.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (name.getText().isEmpty() || reg.getText().isEmpty() || subject.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Please fill all required fields!");
                    return;
                }

                String hallTicketNo = "HT" + reg.getText() + sem.getSelectedItem();

                details[0] =
                        "Hall Ticket No: " + hallTicketNo + "\n" +
                        "Student Name: " + name.getText() + "\n" +
                        "Register No: " + reg.getText() + "\n" +
                        "Department: " + dept.getSelectedItem() + "\n" +
                        "Semester: " + sem.getSelectedItem() + "\n" +
                        "Exam Type: " + exam.getSelectedItem() + "\n" +
                        "Subject: " + subject.getText() + "\n" +
                        "Fee Status: " + fee.getSelectedItem() + "\n" +
                        "Exam Date: 25-05-2026\n" +
                        "Registered Time: " + LocalDateTime.now();

                output.setText("Registration Successful!\n\n" + details[0]);

                try {
                    FileWriter regWriter = new FileWriter("Registrations.txt", true);
                    regWriter.write("\n-----------------------------\n");
                    regWriter.write(details[0]);
                    regWriter.write("\n");
                    regWriter.close();
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(f, "Error saving registration record!");
                }
            }
        });

        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                name.setText("");
                reg.setText("");
                subject.setText("");
                output.setText("");
                details[0] = "";
            }
        });

        hallTicket.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (details[0].isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Please register first!");
                    return;
                }

                if (fee.getSelectedItem().equals("Not Paid")) {
                    JOptionPane.showMessageDialog(f, "Hall Ticket cannot be generated. Fee not paid!");
                    return;
                }

                try {
                    FileWriter writer = new FileWriter("HallTicket.txt");

                    writer.write("SMART ONLINE EXAM REGISTRATION SYSTEM\n");
                    writer.write("------------- HALL TICKET -------------\n\n");
                    writer.write(details[0]);
                    writer.write("\n\nStatus: Approved");

                    writer.close();

                    JOptionPane.showMessageDialog(f, "Hall Ticket Generated Successfully!");

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(f, "Error generating hall ticket!");
                }
            }
        });

        f.setVisible(true);
    }
}