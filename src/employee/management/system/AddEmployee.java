package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddEmployee extends JFrame implements ActionListener {
    Random ran = new Random();
    int number = ran.nextInt(999999);

    JTextField tname, tfname,taddres,tphone,tadhar,tdob,temail,tsalary,tdesignation;
    JComboBox teducation;
    JLabel templ;
    JButton add,back;
    AddEmployee(){

        getContentPane().setBackground(new Color(163,255,188));

        JLabel heading = new JLabel("Add employee Detail");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);

        JLabel empid = new JLabel("Employee ID");
        empid.setBounds(30,20,150,30);
        add(empid);
        templ = new JLabel(""+number);
        templ.setBounds(130,20,150,30);
        templ.setFont(new Font("SAN_SERIF",Font.BOLD,15));
        templ.setBackground(new Color(177,252,197));
        templ.setForeground(Color.red);
        add(templ);

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,150,30);
       // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(name);
        tname = new JTextField();
        tname.setBounds(200,150,150,30);
        tname.setBackground(new Color(177,252,197));
        add(tname);

        JLabel faname = new JLabel(" Father's Name");
        faname.setBounds(400,150,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(faname);
        tfname = new JTextField();
        tfname.setBounds(550,150,150,30);
        tfname.setBackground(new Color(177,252,197));
        add(tfname);

        JLabel address = new JLabel("Address");
        address.setBounds(50,200,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(address);
        taddres = new JTextField();
        taddres.setBounds(200,200,150,30);
        taddres.setBackground(new Color(177,252,197));
        add(taddres);

        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(400,200,150,30);
        // name.setFont("SAN_SERIF",Font.BOLD,20);
        add(dob);
        tdob = new JTextField();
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
        tadhar = new JTextField();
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
        teducation.setBackground(new Color(177,252,197));
        teducation.setBounds(200,350,150,30);
        add(teducation);

        JLabel designation = new JLabel("Designation");
        designation.setBounds(400,350,150,30);
        add(designation);
        tdesignation = new JTextField();
        tdesignation.setBackground(new Color(177,252,197));
        tdesignation.setBounds(550,350,150,30);
        add(tdesignation);

        add = new JButton("ADD");
        add.setBounds(200,500,150,30);
        add.setBackground(Color.black);
        add.setForeground(Color.white);
        add.addActionListener(this);
        add(add);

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
        if(e.getSource() == add){
            String name = tname.getText();
            String fname = tfname.getText();
            String addres = taddres.getText();
            String phone = tphone.getText();
            String adhar = tadhar.getText();
            String dob = tdob.getText();
            String email = temail.getText();
            String salary = tsalary.getText();
            String education = (String) teducation.getSelectedItem();
            String designation = tdesignation.getText();
            String empid = templ.getText();

            try {
                conn c =new conn();
                String query = "insert into employee values('"+name+"','"+fname+"','"+addres+"','"+phone+"','"+adhar+"','"+dob+"','"+email+"','"+salary+"','"+education+"','"+designation+"','"+empid+"')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Detail added succfully");
                setVisible(false);
                new main();
            }catch (Exception E){
                E.printStackTrace();
            }
        }else if (  e.getSource()==back){
            new main();
            setVisible(false);
        }
    }

    public static void main(String[] args){
        new AddEmployee();
    }
}
