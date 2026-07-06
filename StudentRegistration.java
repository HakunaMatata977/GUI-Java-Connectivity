import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class StudentRegistration extends JFrame implements ActionListener {
    JLabel titleLabel, nameLabel, addressLabel, programLabel, genderLabel;
    JTextField nameField, addressField, programField;
    JRadioButton maleButton, femaleButton, otherButton;
    ButtonGroup genderGroup;
    JButton registerButton;
    String host = "jdbc:mysql://localhost:3306/studentdb";
    String user = "root";
    String dbPassword = "root123";
    StudentRegistration() {
        titleLabel = new JLabel("Student Registration");
        titleLabel.setBounds(150, 10, 300, 30);
        add(titleLabel);
        nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(30, 60, 120, 25);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(160, 60, 200, 25);
        add(nameField);
        addressLabel = new JLabel("Student Address:");
        addressLabel.setBounds(30, 100, 120, 25);
        add(addressLabel);
        addressField = new JTextField();
        addressField.setBounds(160, 100, 200, 25);
        add(addressField);
        programLabel = new JLabel("Student Program:");
        programLabel.setBounds(30, 140, 120, 25);
        add(programLabel);
        programField = new JTextField();
        programField.setBounds(160, 140, 200, 25);
        add(programField);
        genderLabel = new JLabel("Student Gender:");
        genderLabel.setBounds(30, 180, 120, 25);
        add(genderLabel);
        maleButton = new JRadioButton("Male");
        maleButton.setBounds(160, 180, 70, 25);
        maleButton.setSelected(true);
        add(maleButton);
        femaleButton = new JRadioButton("Female");
        femaleButton.setBounds(230, 180, 80, 25);
        add(femaleButton);
        otherButton = new JRadioButton("Other");
        otherButton.setBounds(310, 180, 70, 25);
        add(otherButton);
        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderGroup.add(otherButton);
        registerButton = new JButton("Register");
        registerButton.setBounds(160, 230, 100, 30);
        registerButton.addActionListener(this);
        add(registerButton);
        setTitle("Student Registration");
        setSize(420, 320);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String name = nameField.getText();
            String address = addressField.getText();
            String program = programField.getText();
            String gender = "Male";
            if (femaleButton.isSelected()) {
                gender = "Female";
            } else if (otherButton.isSelected()) {
                gender = "Other";
            }
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(host, user, dbPassword);
                String query = "insert into students (name, address, program, gender) values (?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, name);
                pst.setString(2, address);
                pst.setString(3, program);
                pst.setString(4, gender);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Student Registered Successfully");
                nameField.setText("");
                addressField.setText("");
                programField.setText("");
                maleButton.setSelected(true);
                pst.close();
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    public static void main(String[] args) {
        new StudentRegistration();
    }
}