import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Register extends Form{
    public Register(String title){
        super("Register");
        addGuiComponents();
    }
    private void addGuiComponents(){
        JLabel registerLabel = new JLabel("Register");
        registerLabel.setBounds(0,25,520,100);
        registerLabel.setFont(new Font("Dialog", Font.BOLD, 40));
        registerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        registerLabel.setForeground(Constants.TEXT_COLOR);
        add(registerLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(30,140,400,25);
        usernameLabel.setForeground(Constants.TEXT_COLOR);
        usernameLabel.setFont(new Font("Dialog",Font.BOLD,18));


        JTextField usernameField = new JTextField();
        usernameField.setBounds(30,175,450,55);
        usernameField.setBackground(Constants.SECONDARY_COLOR);
        usernameField.setForeground(Constants.TEXT_COLOR);
        usernameField.setFont(new Font("Dialog",Font.BOLD,24));

        add(usernameLabel);
        add(usernameField);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(30,245,400,25);
        passwordLabel.setForeground(Constants.TEXT_COLOR);
        passwordLabel.setFont(new Font("Dialog",Font.BOLD,18));


        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(30,275,450,55);
        passwordField.setBackground(Constants.SECONDARY_COLOR);
        passwordField.setForeground(Constants.TEXT_COLOR);
        passwordField.setFont(new Font("Dialog",Font.BOLD,24));

        add(passwordLabel);
        add(passwordField);

        JLabel passwordLabel2 = new JLabel("Confirm Password:");
        passwordLabel2.setBounds(30,355,400,25);
        passwordLabel2.setForeground(Constants.TEXT_COLOR);
        passwordLabel2.setFont(new Font("Dialog",Font.BOLD,18));


        JPasswordField passwordField2 = new JPasswordField();
        passwordField2.setBounds(30,385,450,55);
        passwordField2.setBackground(Constants.SECONDARY_COLOR);
        passwordField2.setForeground(Constants.TEXT_COLOR);
        passwordField2.setFont(new Font("Dialog",Font.BOLD,24));

        add(passwordLabel2);
        add(passwordField2);


        JButton registerButton = new JButton("register");
        registerButton.setFont(new Font("Dialog",Font.BOLD,18));
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.setBounds(125,550,250,50);
        registerButton.setBackground(Constants.TEXT_COLOR);
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                String repassword = new String(passwordField2.getPassword());

                if(validateUserInputs(username, password, repassword)){
                    if(MYJDBC.register(username,password)) {
                        Register.this.dispose();
                        LoginFormGUI loginFormGUI = new LoginFormGUI("");
                        loginFormGUI.setVisible(true);
                        JOptionPane.showMessageDialog(loginFormGUI, "Registered Account Succesfully");
                    }else {
                        JOptionPane.showMessageDialog(Register.this,
                                "Error: Username already taken");
                    }
                }else {
                    JOptionPane.showMessageDialog(Register.this,
                            "Error username must have atleast 3 characters "+
                            "passwords must match");

                }



            }
        });
        add(registerButton);

        JLabel loginLabel = new JLabel("Already have an Account? Login Here");
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginLabel.setForeground(Constants.TEXT_COLOR);
       loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Register.this.dispose();
                new LoginFormGUI("").setVisible(true);
            }
        });

        loginLabel.setBounds(125,600,250,30);
        add(loginLabel);
        loginLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

    }
    private boolean validateUserInputs(String username,String password ,String repassword){
        if(username.length() == 0 || repassword.length() == 0) return false;
        if(username.length() < 3)return false;
        if(!password.equals(repassword))return false;

        return true;
    }
}
