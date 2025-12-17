import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class AppLauncher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
   new LoginFormGUI("login").setVisible(true);

                //System.out.println(MYJDBC.CheckUser("username"));
                //System.out.println(MYJDBC.register("chawa","1234"));
                //System.out.println(MYJDBC.ValidateLogin("chawa","1234"));
            }
        });


    }
}