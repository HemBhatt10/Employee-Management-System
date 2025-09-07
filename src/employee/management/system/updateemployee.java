package employee.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;

public class updateemployee extends JFrame implements ActionListener {
    JTextField tname;
    JTextField tfname;
    JTextField taddress;
    JTextField tphone;
    JTextField tadhar;
    JTextField tdob;
    JTextField temail;
    JTextField tsalary;
    JTextField tdesignation;
    JComboBox teducation;
    JLabel templ;
    JButton update,back;
    String number;

    updateemployee(String number){
        this.number = number;

        getContentPane().setBackground(new Color(163,255,188));

        JLabel heading = new JLabel("Add employee Detail");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);

        JLabel empid = new JLabel("Employee ID");
        empid.setBounds(30,20,150,30);
        add(empid);

        templ = new JLabel();
        templ.setBounds(130,20,150,30);
        templ.setFont(new Font("SAN_SERIF",Font.BOLD,15));
        templ.setBackground(new Color(177,252,197));
        templ.setForeground(Color.red);
        add(templ);

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(name);
        JLabel tname = new JLabel();
        tname.setBounds(200,150,150,30);
        tname.setBackground(new Color(177,252,197));
        add(tname);

        JLabel faname = new JLabel(" Father's Name");
        faname.setBounds(400,150,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(faname);
        tfname= new JTextField();
        tfname.setBounds(550,150,150,30);
        tfname.setBackground(new Color(177,252,197));
        add(tfname);

        JLabel address = new JLabel("Address");
        address.setBounds(50,200,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(address);
        taddress = new JTextField();
        taddress.setBounds(200,200,150,30);
        taddress.setBackground(new Color(177,252,197));
        add(taddress);

        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(400,200,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(dob);

        JLabel tdob = new JLabel();
        tdob.setBounds(550,200,150,30);
        tdob.setBackground(new Color(177,252,197));
        add(tdob);

        JLabel phone = new JLabel("Phone NUmber");
        phone.setBounds(50,250,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(phone);
        tphone = new JTextField();
        tphone.setBounds(200,250,150,30);
        tphone.setBackground(new Color(177,252,197));
        add(tphone);

        JLabel email = new JLabel("email");
        email.setBounds(400,250,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(email);
        temail = new JTextField();
        temail.setBounds(550,250,150,30);
        temail.setBackground(new Color(177,252,197));
        add(temail);

        JLabel adhar = new JLabel("Adhar number");
        adhar.setBounds(50,300,150,30);
        add(adhar);
        JLabel tadhar = new JLabel();
        tadhar.setBounds(200,300,150,30);
        tadhar.setBackground(new Color(177,252,197));
        add(tadhar);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(400,300,150,30);
        add(salary);
        tsalary = new JTextField();
        tsalary.setBounds(550,300,150,30);
        tsalary.setBackground(new Color(177,252,197));
        add(tsalary);

        JLabel education = new JLabel("Education");
        education.setBounds(50,350,150,30);
        add(education);
        String items[] = {"BBA","BE","BCOM","BA","BSC","BCA"};
        teducation = new JComboBox(items);
        teducation.setBounds(200,350,150,30);
        teducation.setBackground(new Color(177,252,197));
        add(teducation);


        JLabel designation = new JLabel("Designation");
        designation.setBounds(400,350,150,30);
        add(designation);
        tdesignation = new JTextField();
        tdesignation.setBackground(new Color(177,252,197));
        tdesignation.setBounds(550,350,150,30);
        add(tdesignation);

        try {
            conn c = new conn();
            String query = "select * from employee where empid = '"+number+"'";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()){
                tname.setText(resultSet.getString("name"));
                tfname.setText(resultSet.getString("fname"));
                taddress.setText(resultSet.getString("address"));
                tphone.setText(resultSet.getString("phone"));
                tadhar.setText(resultSet.getString("adhar"));
                tdob.setText(resultSet.getString("dob"));
                temail.setText(resultSet.getString("email"));
                tsalary.setText(resultSet.getString("salary"));
                teducation.setSelectedItem(resultSet.getString("education"));
                tdesignation.setText(resultSet.getString("designation"));
                templ.setText(resultSet.getString("empid"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        update = new JButton("UPDATE");
        update.setBounds(200,500,150,30);
        update.setBackground(Color.black);
        update.setForeground(Color.white);
        update.addActionListener(this);
        add(update);

        back = new JButton("BACK");
        back.setBounds(500,500,150,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);





        setSize(900,700);
        setLayout(null);
        setLocation(300,50);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==update){
            String fname = tfname.getText();
            String salary = tsalary.getText();
            String address = taddress.getText();
            String phone = tphone.getText();
            String email = temail.getText();
            String education = (String) teducation.getSelectedItem();
            String designation = tdesignation.getText();
            try {
                conn c = new conn();
                String query = "update employee set fname = '"+fname+"',salary = '"+salary+"',address = '"+address+"',phone = '"+phone+"',email = '"+email+"',education = '"+education+"',designation = '"+designation+"'where empid = '"+number+"' ";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Employee update successfully");
                setVisible(false);
                new viewemployee();
            }catch (Exception E){
                E.printStackTrace();
            }

        }
        else {
            setVisible(false);
            new main();

        }
    }

    public static void main(String[] args){
        new updateemployee("");
    }
}
