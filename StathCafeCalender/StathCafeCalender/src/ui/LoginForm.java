package ui;

import dao.UserDAO;
import model.User;
import model.Guest;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    private JButton btnGuest, btnAdmin;

    public LoginForm() {

        setTitle("STRATHCAFE CALENDAR LOGIN");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        
        setLayout(new BorderLayout());

        
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(0, 51, 102)); 
        leftPanel.setPreferredSize(new Dimension(380, 0));
        leftPanel.setLayout(new GridBagLayout());

        
        // Insert Logo Here
JLabel logoLabel = new JLabel();

ImageIcon logo = new ImageIcon("C:/Users/chauh/Downloads/logo.jpg");
Image img = logo.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
logoLabel.setIcon(new ImageIcon(img));

leftPanel.add(logoLabel);


        
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);

        // Title
        JLabel title = new JLabel("STRATHCAFE CALENDER LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(40, 0, 10, 0));

        JLabel welcome = new JLabel("Welcome back!");
        welcome.setFont(new Font("Arial", Font.ITALIC, 14));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        // BUTTON STYLING
        btnGuest = new JButton("Sign in as Guest");
        btnAdmin = new JButton("Sign in as Admin");

        Font btnFont = new Font("Arial", Font.BOLD, 16);

        styleButton(btnGuest, btnFont);
        styleButton(btnAdmin, btnFont);

        // Button panel
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new GridLayout(2, 1, 20, 20));
        btnPanel.setBackground(Color.WHITE);
        btnPanel.setMaximumSize(new Dimension(400, 200));

        btnPanel.add(btnGuest);
        btnPanel.add(btnAdmin);

        // Add to right panel
        rightPanel.add(title);
        rightPanel.add(welcome);
        rightPanel.add(btnPanel);

        // ADD BOTH PANELS
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

       
        btnGuest.addActionListener(e -> guestLogin());
        btnAdmin.addActionListener(e -> adminLogin());
    }

    
    private void styleButton(JButton btn, Font font) {
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setBorder(BorderFactory.createLineBorder(new Color(0, 51, 102), 2));
        btn.setPreferredSize(new Dimension(300, 60));
    }

 
    private void guestLogin() {
        String username = JOptionPane.showInputDialog("Enter Username:");
        String email = JOptionPane.showInputDialog("Enter Email:");
        if (username != null && email != null) {
            Guest guest = new Guest(username, email);
            this.dispose();
            new CalendarUI(guest).setVisible(true);
        }
    }

    private void adminLogin() {
        JPanel panel = new JPanel(new GridLayout(2, 2));
        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();

        panel.add(new JLabel("Username:"));
        panel.add(txtUser);
        panel.add(new JLabel("Password:"));
        panel.add(txtPass);

        int result = JOptionPane.showConfirmDialog(this, panel, "Admin Login", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                UserDAO dao = new UserDAO();
                User user = dao.login(txtUser.getText(), new String(txtPass.getPassword()));

                if (user != null) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                    this.dispose();
                    new CalendarUI(user).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials!");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }


    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}
