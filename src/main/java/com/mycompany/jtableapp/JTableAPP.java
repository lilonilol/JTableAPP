package com.mycompany.jtableapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.text.SimpleDateFormat;
import java.util.Date;

public class JTableAPP {
    
    private static JLabel lblPhoto;
    private static JLabel lblName;
    private static JLabel lblGroup;
    private static JLabel lblGrade;
    private static JLabel lblDate;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Информационная система: Журнал Студентов");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 600); 
        frame.setLocationRelativeTo(null); 
        frame.setLayout(new BorderLayout());

        String[] columns = {"№", "ФИО Студента", "Группа", "Оценка"};

        String[][] data = {
            {"1", "Магомедов Шамиль Ахмедович", "ИСиП-1", "5"},
            {"2", "Алиева Патимат Расуловна", "ИСиП-2", "4"},
            {"3", "Гаджиев Мурад Омарович", "ИСиП-3", "3"},
            {"4", "Ибрагимова Аминат Алиевна", "ИСиП-4", "н"},
            {"5", "Курбанов Руслан Заурович", "ИСиП-5", "2"},
            {"6", "Рамазанов Арсен Исламович", "ОиБАС-1", "5"},
            {"7", "Омарова Зарема Магомедовна", "ОиБАС-2", "4"},
            {"8", "Сулейманов Саид Гаджиевич", "ОиБАС-3", "3"},
            {"9", "Муртазалиева Саида Ибрагимовна", "ОиБАС-4", "н"},
            {"10", "Абдулаев Гаджимурад Расулович", "ИСиП-1", "4"},
            {"11", "Исмаилова Мадина Шамильевна", "ИСиП-2", "5"},
            {"12", "Нурмагомедов Хабиб Абдулманапович", "ИСиП-3", "5"},
            {"13", "Магомедалиев Умар Тагирович", "ИСиП-4", "2"},
            {"14", "Гаджимагомедова Айшат Омаровна", "ОиБАС-1", "4"},
            {"15", "Каримов Тимур Русланович", "ОиБАС-2", "3"}
        };

        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);
        
        table.setRowHeight(35); 
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(204, 242, 240)); 
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(230, 235, 240));

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                if (column == 0 || column == 3) {
                    setHorizontalAlignment(JLabel.CENTER);
                } else {
                    setHorizontalAlignment(JLabel.LEFT);
                }
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                }
                return c;
            }
        });

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(43, 58, 66)); 
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 40));

        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(1).setPreferredWidth(260);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(60);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setPreferredSize(new Dimension(350, 600));
        infoPanel.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, new Color(220, 225, 230)));

        JPanel wrapper = new JPanel();
        wrapper.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        wrapper.setBackground(Color.WHITE);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);

        lblPhoto = new JLabel();
        lblPhoto.setAlignmentX(Component.CENTER_ALIGNMENT);
        updatePhotoPlaceholder("?"); 

        lblName = new JLabel("Выберите студента");
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblName.setForeground(new Color(43, 58, 66));
        lblName.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblGroup = new JLabel("Группа: —");
        lblGroup.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblGroup.setForeground(Color.GRAY);
        lblGroup.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblGrade = new JLabel("Оценка: —");
        lblGrade.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblGrade.setForeground(new Color(0, 150, 136));
        lblGrade.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblDate = new JLabel("Дата проверки: —");
        lblDate.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblDate.setForeground(Color.LIGHT_GRAY);
        lblDate.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(lblPhoto);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(lblName);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPanel.add(lblGroup);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPanel.add(lblGrade);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPanel.add(lblDate);

        wrapper.add(contentPanel);
        infoPanel.add(wrapper);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    String name = (String) table.getValueAt(selectedRow, 1);
                    String group = (String) table.getValueAt(selectedRow, 2);
                    String grade = (String) table.getValueAt(selectedRow, 3);
                    
                    String currentDate = new SimpleDateFormat("dd.MM.yyyy HH:mm").format(new Date());

                    lblName.setText("<html><center>" + name + "</center></html>");
                    lblGroup.setText("Специальность: " + group);
                    lblGrade.setText("Текущая оценка: [ " + grade + " ]");
                    lblDate.setText("Дата фиксации: " + currentDate);

                    String[] parts = name.split(" ");
                    String initials = "";
                    if (parts.length > 1) {
                        initials = "" + parts[0].charAt(0) + parts[1].charAt(0);
                    } else if (name.length() > 0) {
                        initials = "" + name.charAt(0);
                    }
                    updatePhotoPlaceholder(initials.toUpperCase());
                }
            }
        });

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(infoPanel, BorderLayout.EAST);

        frame.setVisible(true);
    }

    private static void updatePhotoPlaceholder(String text) {
        int size = 120;
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        GradientPaint gp = new GradientPaint(0, 0, new Color(0, 150, 136), size, size, new Color(43, 58, 66));
        g2.setPaint(gp);
        g2.fillOval(0, 0, size, size);
        
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 36));
        FontMetrics fm = g2.getFontMetrics();
        int x = (size - fm.stringWidth(text)) / 2;
        int y = ((size - fm.getHeight()) / 2) + fm.getAscent();
        g2.drawString(text, x, y);
        g2.dispose();
        
        lblPhoto.setIcon(new ImageIcon(img));
    }
}