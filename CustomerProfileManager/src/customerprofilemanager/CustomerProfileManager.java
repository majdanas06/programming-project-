/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package customerprofilemanager;

/**
 *
 * @author Majd
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/* =========================
   CLASS 1 (BASE CLASS)
   ========================= */
class Person {
    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }
}

/* =========================
   CLASS 2 (INHERITANCE)
   ========================= */
class Customer extends Person {
    private int id;

    public Customer(int id, String name, String email) {
        super(name, email);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setCustomer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}

/* =========================
   CLASS 3 (MAIN APP)
   ========================= */
public class CustomerProfileManager extends JFrame {

    private ArrayList<Customer> customers = new ArrayList<>();

    private DefaultListModel<Customer> listModel = new DefaultListModel<>();
    private JList<Customer> customerList;

    private JTextField txtId, txtName, txtEmail, txtSearch;

    public CustomerProfileManager() {
        setTitle("Customer Profile Management System");
        setSize(550, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel main = new JPanel(new BorderLayout());

        /* ===== FORM ===== */
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        txtId = new JTextField();
        txtName = new JTextField();
        txtEmail = new JTextField();
        txtSearch = new JTextField();

        form.add(new JLabel("Customer ID:"));
        form.add(txtId);
        form.add(new JLabel("Name:"));
        form.add(txtName);
        form.add(new JLabel("Email:"));
        form.add(txtEmail);
        form.add(new JLabel("Search (ID):"));
        form.add(txtSearch);

        /* ===== BUTTONS ===== */
        JPanel buttons = new JPanel(new GridLayout(1, 5, 5, 5));

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");

        btnAdd.addActionListener(e -> addCustomer());
        btnUpdate.addActionListener(e -> updateCustomer());
        btnDelete.addActionListener(e -> deleteCustomer());
        btnSearch.addActionListener(e -> searchCustomer());
        btnClear.addActionListener(e -> clearFields());

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnSearch);
        buttons.add(btnClear);

        /* ===== LIST ===== */
        customerList = new JList<>(listModel);
        customerList.addListSelectionListener(e -> loadSelected());
        JScrollPane scroll = new JScrollPane(customerList);

        main.add(form, BorderLayout.NORTH);
        main.add(buttons, BorderLayout.CENTER);
        main.add(scroll, BorderLayout.SOUTH);

        add(main);
    }

    /* =========================
       CRUD OPERATIONS
       ========================= */

    // CREATE
    private void addCustomer() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String email = txtEmail.getText();

            if (name.isEmpty() || email.isEmpty())
                throw new Exception("All fields are required");

            customers.add(new Customer(id, name, email));
            refreshList();
            clearFields();

        } catch (NumberFormatException e) {
            showError("ID must be numeric");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // READ (load selection)
    private void loadSelected() {
        Customer c = customerList.getSelectedValue();
        if (c != null) {
            txtId.setText(String.valueOf(c.getId()));
            txtName.setText(c.name);
            txtEmail.setText(c.email);
        }
    }

    // UPDATE
    private void updateCustomer() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Customer c = linearSearch(id);

            if (c == null)
                throw new Exception("Customer not found");

            c.setCustomer(txtName.getText(), txtEmail.getText());
            refreshList();

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    // DELETE
    private void deleteCustomer() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Customer c = linearSearch(id);

            if (c == null)
                throw new Exception("Customer not found");

            customers.remove(c);
            refreshList();
            clearFields();

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    /* =========================
       SEARCH ALGORITHM
       ========================= */
    private Customer linearSearch(int id) {
        for (Customer c : customers) {   // Linear Search
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    private void searchCustomer() {
        try {
            int id = Integer.parseInt(txtSearch.getText());
            Customer c = linearSearch(id);

            if (c == null)
                throw new Exception("Customer not found");

            customerList.setSelectedValue(c, true);

        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    /* =========================
       UTILITIES
       ========================= */
    private void refreshList() {
        listModel.clear();
        for (Customer c : customers) {
            listModel.addElement(c);
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtSearch.setText("");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new CustomerProfileManager().setVisible(true)
        );
    }
}

