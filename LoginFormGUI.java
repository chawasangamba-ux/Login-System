import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginFormGUI extends Form{
    public LoginFormGUI(String title){
        super("LOGIN SYSTEM");
        addGuiComponents();
    }
    private void addGuiComponents(){
   JLabel loginLabel = new JLabel("Login");
   loginLabel.setBounds(0,25,520,100);
   loginLabel.setFont(new Font("Dialog", Font.BOLD, 40));
   loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
   loginLabel.setForeground(Constants.TEXT_COLOR);
   add(loginLabel);

   JLabel usernameLabel = new JLabel("Username:");
   usernameLabel.setBounds(30,150,400,25);
   usernameLabel.setForeground(Constants.TEXT_COLOR);
   usernameLabel.setFont(new Font("Dialog",Font.BOLD,18));


   JTextField usernameField = new JTextField();
        usernameField.setBounds(30,185,450,55);
        usernameField.setBackground(Constants.SECONDARY_COLOR);
        usernameField.setForeground(Constants.TEXT_COLOR);
        usernameField.setFont(new Font("Dialog",Font.BOLD,24));

        add(usernameLabel);
        add(usernameField);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(30,335,400,25);
        passwordLabel.setForeground(Constants.TEXT_COLOR);
        passwordLabel.setFont(new Font("Dialog",Font.BOLD,18));


        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(30,365,450,55);
        passwordField.setBackground(Constants.SECONDARY_COLOR);
        passwordField.setForeground(Constants.TEXT_COLOR);
        passwordField.setFont(new Font("Dialog",Font.BOLD,24));

        add(passwordLabel);
        add(passwordField);
        JButton loginButton = new JButton("Login");

        loginButton.setFont(new Font("Dialog",Font.BOLD,18));
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginButton.setBounds(125,520,250,50);
        loginButton.setBackground(Constants.TEXT_COLOR);
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
           if(MYJDBC.ValidateLogin(username, password)){
               JOptionPane.showMessageDialog(LoginFormGUI.this,"Login successful");
               new Admin("").setVisible(true);
           }else{
               JOptionPane.showMessageDialog(LoginFormGUI.this,"Login faled");
           }

            }
        });
        add(loginButton);

        JLabel registerLabel = new JLabel("Not a User? Register Here");
        registerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        registerLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerLabel.setForeground(Constants.TEXT_COLOR);

        registerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                   LoginFormGUI.this.dispose();
                   new Register("").setVisible(true);
            }
        });
        registerLabel.setBounds(125,600,250,30);
        add(registerLabel);

        }
    }

