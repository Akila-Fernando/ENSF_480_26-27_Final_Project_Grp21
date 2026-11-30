package boundary.utility;
import control.FlightAgentController;
import entity.Flight;
import java.awt.BorderLayout;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
// Displays flight schedules without allowing the agent to modify flights.
public class FlightSchedulePanel extends JPanel {
    private final FlightAgentController controller;
    private DefaultTableModel tableModel;
    private static final DateTimeFormatter FORMAT=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    public FlightSchedulePanel(FlightAgentController controller){this.controller=controller;setupUI();refreshTable();}
    // Set up a read-only, sortable table and a manual refresh button.
    private void setupUI(){setLayout(new BorderLayout());tableModel=new DefaultTableModel(new String[]{"ID","Flight","Route","Aircraft","Departure","Arrival","Status"},0){public boolean isCellEditable(int r,int c){return false;}};JTable table=new JTable(tableModel);table.setAutoCreateRowSorter(true);add(new JScrollPane(table),BorderLayout.CENTER);JPanel buttons=new JPanel();JButton refresh=new JButton("Refresh");refresh.addActionListener(e->refreshTable());buttons.add(refresh);add(buttons,BorderLayout.SOUTH);}
    // Clear old rows and retrieve the latest flights through the controller.
    public void refreshTable(){tableModel.setRowCount(0);for(Flight f:controller.getAllFlights())tableModel.addRow(new Object[]{f.getFlightID(),f.getFlightName(),f.getRoute(),f.getAircraft(),f.getDepartureTime().format(FORMAT),f.getArrivalTime().format(FORMAT),f.getStatus()});}
}
