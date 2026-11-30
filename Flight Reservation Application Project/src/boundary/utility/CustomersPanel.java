package boundary.utility;
import control.FlightAgentController;
import entity.User;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class CustomersPanel extends JPanel {
    private final FlightAgentController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private List<User> customers;
    public CustomersPanel(FlightAgentController controller){this.controller=controller;setupUI();refreshTable();}
    private void setupUI(){
        setLayout(new BorderLayout());
        tableModel=new DefaultTableModel(new String[]{"ID","First Name","Last Name","Username","Email","Date of Birth","Address"},0){public boolean isCellEditable(int r,int c){return false;}};
        table=new JTable(tableModel);table.setAutoCreateRowSorter(true);add(new JScrollPane(table),BorderLayout.CENTER);
        JPanel buttons=new JPanel();JButton add=new JButton("Add"),edit=new JButton("Edit"),delete=new JButton("Delete");
        add.addActionListener(e->showCustomerForm(null));edit.addActionListener(e->{User u=selected();if(u!=null)showCustomerForm(u);});delete.addActionListener(e->deleteCustomer());
        buttons.add(add);buttons.add(edit);buttons.add(delete);add(buttons,BorderLayout.SOUTH);
    }
    public void refreshTable(){try{customers=controller.getAllCustomers();tableModel.setRowCount(0);for(User u:customers)tableModel.addRow(new Object[]{u.getUserID(),u.getFirstName(),u.getLastName(),u.getUsername(),u.getEmailAddress(),dob(u),u.getAddress()});}catch(Exception e){JOptionPane.showMessageDialog(this,e.getMessage());}}
    private String dob(User u){return u.getDateOfBirth()==null?"":new java.text.SimpleDateFormat("dd-MM-yyyy").format(u.getDateOfBirth());}
    private User selected(){int row=table.getSelectedRow();if(row<0){JOptionPane.showMessageDialog(this,"Please select a customer first.");return null;}return customers.get(table.convertRowIndexToModel(row));}
    private void showCustomerForm(User u){
        JTextField first=new JTextField(),last=new JTextField(),username=new JTextField(),email=new JTextField(),address=new JTextField(),birth=new JTextField();JPasswordField password=new JPasswordField();
        if(u!=null){first.setText(u.getFirstName());last.setText(u.getLastName());username.setText(u.getUsername());email.setText(u.getEmailAddress());address.setText(u.getAddress());birth.setText(dob(u));}
        JPanel form=new JPanel(new GridLayout(0,2,5,5));String[] labels={"First name:","Last name:","Username:",u==null?"Password:":"New password (optional):","Email:","Address:","Date of birth (DD-MM-YYYY):"};JComponent[] fields={first,last,username,password,email,address,birth};for(int i=0;i<labels.length;i++){form.add(new JLabel(labels[i]));form.add(fields[i]);}
        while(JOptionPane.showConfirmDialog(this,form,u==null?"Add Customer":"Edit Customer",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION){String error=controller.saveCustomer(u,first.getText().trim(),last.getText().trim(),username.getText().trim(),new String(password.getPassword()),email.getText().trim(),address.getText().trim(),birth.getText().trim());showResult(error,"Customer saved.");if(error==null)return;}
    }
    private void deleteCustomer(){User u=selected();if(u!=null&&JOptionPane.showConfirmDialog(this,"Delete customer and associated reservations/payments?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)showResult(controller.deleteUser(u.getUserID()),"Customer deleted.");}
    private void showResult(String error,String success){if(error!=null)JOptionPane.showMessageDialog(this,error,"Error",JOptionPane.ERROR_MESSAGE);else{JOptionPane.showMessageDialog(this,success);refreshTable();}}
}
