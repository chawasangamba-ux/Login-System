import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Admin extends Form{
    public Admin(String title){
        super("Admin");
        jTabel();
    }
    private void jTabel(){
     String [] columns ={"License plate","Entry Time","Drivers name","contact number"};
        DefaultTableModel tableModel = new DefaultTableModel(columns ,0);
        JTable adminTabel = new JTable(tableModel);
        adminTabel.setBounds(0,25,520,100);
        adminTabel.setFont(new Font("Dialog", Font.BOLD, 20));
        adminTabel.setForeground(Constants.TEXT_COLOR);
        add(adminTabel);


    }

}