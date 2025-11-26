package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomersPage extends JFrame {

    private JTable customersTable;
    private DefaultTableModel tableModel;

    public CustomersPage() {

        setTitle("База клиентов");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(10, 10));

        JPanel topBar = new JPanel();
        topBar.setLayout(new BoxLayout(topBar, BoxLayout.X_AXIS));
        topBar.setBorder(new EmptyBorder(10, 10, 0, 10));

        JLabel label = new JLabel("Текущие клиенты");
        label.setFont(Fonts.montserratBold(24));

        JButton addButton = new JButton("Добавить");
        addButton.setFont(Fonts.montserratSemiBold(12));
        addButton.setFocusPainted(false);

        JButton editButton = new JButton("Изменить");
        editButton.setFont(Fonts.montserratSemiBold(12));
        editButton.setFocusPainted(false);

        JButton deleteButton = new JButton("Удалить");
        deleteButton.setFont(Fonts.montserratSemiBold(12));
        deleteButton.setFocusPainted(false);

        JButton refreshButton = new JButton("Обновить");
        refreshButton.setFont(Fonts.montserratSemiBold(12));
        refreshButton.setFocusPainted(false);

        topBar.add(label);

        topBar.add(Box.createHorizontalGlue());

        topBar.add(addButton);
        topBar.add(Box.createRigidArea(new Dimension(10, 0)));

        topBar.add(editButton);
        topBar.add(Box.createRigidArea(new Dimension(10, 0)));

        topBar.add(deleteButton);
        topBar.add(Box.createRigidArea(new Dimension(10, 0)));

        topBar.add(refreshButton);


        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Организация", "Email", "Статус"}, 0);

        customersTable = new JTable(tableModel);
        customersTable.setFillsViewportHeight(true);
        customersTable.getTableHeader().setFont(Fonts.montserratSemiBold(12));
        JScrollPane tableScroll = new JScrollPane(customersTable);

        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBorder(new EmptyBorder(5, 5, 5, 5));
        tableWrapper.add(tableScroll, BorderLayout.CENTER);

        root.add(topBar, BorderLayout.NORTH);
        root.add(tableWrapper, BorderLayout.CENTER);

        add(root);

        addButton.addActionListener(e -> addDummyCustomer());
    }

    private void addDummyCustomer() {
        tableModel.addRow(new Object[]{
                tableModel.getRowCount() + 1,
                "Customer " + (tableModel.getRowCount() + 1),
                "email@example.com",
                "Активен"
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomersPage().setVisible(true));
    }
}
