package AJ_Project_1;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.*;

public class Swings_based extends JFrame implements ActionListener {

	JButton studentBtn, employeeBtn;
	JTable table;
	DefaultTableModel model;

	Swings_based() {

		setTitle("Student and Employee Database");
		setLayout(null);

		studentBtn = new JButton("Upload Student File");
		studentBtn.setBounds(180, 20, 180, 30);
		add(studentBtn);

		employeeBtn = new JButton("Upload Employee File");
		employeeBtn.setBounds(450, 20, 180, 30);
		add(employeeBtn);

		model = new DefaultTableModel();

		table = new JTable(model);
		table.setRowHeight(25);

		JScrollPane sp = new JScrollPane(table);
		sp.setBounds(20, 80, 850, 300);
		add(sp);

		studentBtn.addActionListener(this);
		employeeBtn.addActionListener(this);

		setSize(900, 450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}

	public void actionPerformed(ActionEvent e) {

		JFileChooser fc = new JFileChooser();

		int result = fc.showOpenDialog(this);

		if (result == JFileChooser.APPROVE_OPTION) {

			File file = fc.getSelectedFile();

			try {

				BufferedReader br = new BufferedReader(new FileReader(file));

				model.setRowCount(0);
				model.setColumnCount(0);

				String line;

				// Student File
				if (e.getSource() == studentBtn) {

					model.setColumnIdentifiers(new String[] { "USN", "Name", "DOB", "Branch", "Project", "CGPA" });

					while ((line = br.readLine()) != null) {

						String data[] = line.split(",");

						model.addRow(data);
					}
				}

				// Employee File
				else if (e.getSource() == employeeBtn) {

					model.setColumnIdentifiers(
							new String[] { "Emp ID", "Name", "Age", "Designation", "Salary", "Project" });

					while ((line = br.readLine()) != null) {

						String data[] = line.split(",");

						model.addRow(data);
					}
				}

				br.close();

			} catch (Exception ex) {

				JOptionPane.showMessageDialog(this, "Error Reading File");
			}
		}
	}

	public static void main(String args[]) {

		new Swings_based();
	}
}