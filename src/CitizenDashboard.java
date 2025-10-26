import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

public class CitizenDashboard extends JFrame {
    private int userId;
    private String userName;
    private DefaultTableModel tableModel;

    public CitizenDashboard(int userId, String userName) {
        this.userId = userId; this.userName = userName;
        setTitle("Citizen - " + userName);
        setSize(900,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel top = new JPanel();
        top.add(new JLabel("Logged as: " + userName));
        JButton bRegVehicle = new JButton("Register Vehicle");
        JButton bMyVehicles = new JButton("My Vehicles");
        JButton bApplyOffer = new JButton("Apply for Exchange");
        JButton bExport = new JButton("Export My Vehicles CSV");
        top.add(bRegVehicle); top.add(bMyVehicles); top.add(bApplyOffer); top.add(bExport);
        add(top, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"vehicle_id","plate_no","type","fuel","year","mileage"},0);
        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        bRegVehicle.addActionListener(e -> new VehicleRegistrationFrame(userId).setVisible(true));
        bMyVehicles.addActionListener(e -> refreshList());
        bApplyOffer.addActionListener(e -> new OfferApplicationFrame(userId).setVisible(true));
        bExport.addActionListener(e -> exportCSV());

        refreshList();
    }

    private void refreshList() {
        tableModel.setRowCount(0);
        List<Map<String,Object>> list = VehicleDAO.listByOwner(userId);
        for (Map<String,Object> v : list) {
            tableModel.addRow(new Object[]{
                v.get("vehicle_id"),
                v.get("plate_no"),
                v.get("vehicle_type"),
                v.get("fuel_type"),
                v.get("year"),
                v.get("mileage")
            });
        }
    }

    private void exportCSV() {
        List<Map<String,Object>> list = VehicleDAO.listByOwner(userId);
        if (list.isEmpty()) { Utils.showMsg(this, "Export", "No vehicles to export."); return; }
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("vehicles.csv"));
        int res = fc.showSaveDialog(this);
        if (res != JFileChooser.APPROVE_OPTION) return;
        File f = fc.getSelectedFile();
        try (PrintWriter pw = new PrintWriter(f)) {
            pw.println("vehicle_id,plate_no,vehicle_type,fuel_type,year,mileage");
            for (Map<String,Object> v : list) {
                pw.printf("%d,%s,%s,%s,%d,%d%n",
                    (Integer)v.get("vehicle_id"),
                    v.get("plate_no"),
                    v.get("vehicle_type"),
                    v.get("fuel_type"),
                    (Integer)v.get("year"),
                    (Integer)v.get("mileage"));
            }
            Utils.showMsg(this, "Export", "CSV exported.");
        } catch (Exception ex) { ex.printStackTrace(); Utils.showMsg(this, "Error", "Export failed."); }
    }
}
