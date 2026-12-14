import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main extends JFrame {
    private final List<Student> students = new ArrayList<>();
    private final DefaultTableModel model;
    private final JTable table;
    private final JTextField idF = new JTextField(), nameF = new JTextField(), lastF = new JTextField(), searchF = new JTextField();
    private final JComboBox<Integer> courseBox = new JComboBox<>(new Integer[]{1, 2, 3, 4});
    private final JLabel statsLbl = new JLabel();

    public Main() {
        // Boshlang'ich talabalar ro'yxati
        students.add(new Student(1001, "Jahongir", "Haydarov", 2));
        students.add(new Student(1002, "Malika", "Karimova", 1));
        students.add(new Student(1003, "Sardor", "Toshpulatov", 3));
        students.add(new Student(1004, "Nilufar", "Rasulova", 4));

        setTitle("Talabalarni Boshqarish Tizimi");
        setSize(920, 540);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Yuqori sarlavha paneli
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(15, 118, 110));
        top.setBorder(new EmptyBorder(14, 20, 14, 20));
        JLabel title = new JLabel("TALABALARNI BOSHQARISH TIZIMI");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        statsLbl.setForeground(Color.WHITE);
        top.add(title, BorderLayout.WEST);
        top.add(statsLbl, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // 2. Markaziy qidiruv va jadval paneli
        JPanel searchP = new JPanel(new BorderLayout(8, 0));
        searchP.add(new JLabel("Qidirish (ID, ism yoki familiya): "), BorderLayout.WEST);
        searchP.add(searchF, BorderLayout.CENTER);
        JButton searchB = btn("Qidirish", new Color(15, 118, 110));
        JButton resetB = btn("Barchasi", new Color(71, 85, 105));
        searchB.addActionListener(e -> refresh(searchF.getText().trim()));
        resetB.addActionListener(e -> { searchF.setText(""); refresh(""); });
        JPanel sBtns = new JPanel(new GridLayout(1, 2, 5, 0));
        sBtns.add(searchB); sBtns.add(resetB);
        searchP.add(sBtns, BorderLayout.EAST);

        model = new DefaultTableModel(new String[]{"Talaba ID", "Ism", "Familiya", "Kurs"}, 0);
        table = new JTable(model);
        table.setRowHeight(28);
        JButton delB = btn("Tanlangan Talabani O'chirish", new Color(220, 38, 38));
        delB.addActionListener(e -> deleteStudent());

        JPanel center = new JPanel(new BorderLayout(6, 6));
        center.setBorder(new EmptyBorder(0, 10, 10, 0));
        center.add(searchP, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        center.add(delB, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        // 3. O'ng qo'shish va tahrirlash paneli
        JPanel right = new JPanel(new GridLayout(6, 2, 6, 8));
        right.setPreferredSize(new Dimension(280, 0));
        right.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 0, 10, 10),
                BorderFactory.createTitledBorder("Talaba Qo'shish / Tahrirlash")
        ));
        JButton saveB = btn("Saqlash", new Color(16, 185, 129));
        JButton clearB = btn("Tozalash", new Color(100, 116, 139));
        saveB.addActionListener(e -> saveStudent());
        clearB.addActionListener(e -> clearFields());

        right.add(new JLabel("Talaba ID:")); right.add(idF);
        right.add(new JLabel("Ism:")); right.add(nameF);
        right.add(new JLabel("Familiya:")); right.add(lastF);
        right.add(new JLabel("Kurs:")); right.add(courseBox);
        right.add(new JLabel()); right.add(new JLabel());
        right.add(clearB); right.add(saveB);
        add(right, BorderLayout.EAST);

        refresh("");
    }

    private JButton btn(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c); b.setForeground(Color.WHITE); b.setFocusPainted(false);
        return b;
    }

    private void saveStudent() {
        try {
            int id = Integer.parseInt(idF.getText().trim());
            String fn = nameF.getText().trim(), ln = lastF.getText().trim();
            int cr = (Integer) courseBox.getSelectedItem();
            if (id <= 0 || fn.isEmpty() || ln.isEmpty()) throw new Exception();

            Student ex = students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
            if (ex != null) {
                ex.setFirstName(fn); ex.setLastName(ln); ex.setCourse(cr);
                JOptionPane.showMessageDialog(this, "ID " + id + " ma'lumotlari yangilandi!");
            } else {
                students.add(new Student(id, fn, ln, cr));
                JOptionPane.showMessageDialog(this, "Yangi talaba ro'yxatga qo'shildi!");
            }
            clearFields(); refresh("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "ID raqam va barcha maydonlarni to'g'ri kiriting!");
        }
    }

    private void deleteStudent() {
        int r = table.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this, "Jadvaldan talabani tanlang!"); return; }
        int id = (int) model.getValueAt(r, 0);
        students.removeIf(s -> s.getId() == id);
        refresh("");
    }

    private void clearFields() {
        idF.setText(""); nameF.setText(""); lastF.setText(""); courseBox.setSelectedIndex(0);
    }

    private void refresh(String query) {
        model.setRowCount(0);
        String q = query.toLowerCase();
        for (Student s : students) {
            if (q.isEmpty() || String.valueOf(s.getId()).contains(q)
                    || s.getFirstName().toLowerCase().contains(q)
                    || s.getLastName().toLowerCase().contains(q)) {
                model.addRow(new Object[]{s.getId(), s.getFirstName(), s.getLastName(), s.getCourse() + "-kurs"});
            }
        }
        statsLbl.setText("Jami talabalar: " + students.size() + " ta");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
