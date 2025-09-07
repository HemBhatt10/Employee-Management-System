package employee.management.system;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;

public class login extends JFrame implements ActionListener{
    JTextField tusername;
    JPasswordField tpassword;
    JButton login,Back;

    login(){
        JLabel username = new JLabel("Username");
        username.setBounds(40,20,100,30);
        add(username);

        tusername = new JTextField();
        tusername.setBounds(150,20,100,30);
        add(tusername);

        JLabel password = new JLabel("Password");
        password.setBounds(40,60,100,30);
        add(password);

        tpassword = new JPasswordField();
        tpassword.setBounds(150,60,100,30);
        add(tpassword);

        login = new JButton("Login");
        login.setBounds(150,120,80,30);
        login.setBackground(Color.BLUE);
        login.setForeground(Color.gray);
        login.addActionListener(this);
        add(login);

        Back = new JButton("Back");
        Back.setBounds(150,180,80,30);
        Back.setBackground(Color.BLUE);
        Back.setForeground(Color.gray);
        Back.addActionListener(this);
        add(Back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 400,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,10,600,400);
        add(image);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/login2.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600, 300,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel imagee = new JLabel(i33);
        imagee.setBounds(0,0,600,300);
        add(imagee);

        setSize(600,300);
        setLocation(450,200);
        setLayout(null);
        setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        if (e.getSource() == login) {
            try {
                String username = tusername.getText();
                String password = tpassword.getText();

                conn conn = new conn();
                String query = "select * from login where username = '"+username+"' and password = '"+password+"'";
                ResultSet resultset = conn.statement.executeQuery(query);
                if (resultset.next()){
                    setVisible(false);
                    new main();
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                }
            }catch (Exception E){
                E.printStackTrace();
            }

        }else if (e.getSource() == Back) {
            System.exit(90);
        }

    }
    public static void main(String[] args) {
        new login();
    }

}