package employee.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class main extends JFrame {
    main() {
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/hom.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120, 630, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 1120, 630);
        add(img);

        JLabel heading = new JLabel("Employee management system");
        heading.setBounds(340,155,300,30);
        heading.setFont(new Font("Releway", Font.BOLD,20));
        img.add(heading);

        JButton add = new JButton("Add employee");
        add.setBounds(355,270,150,40);
        add.setForeground(Color.white);
        add.setBackground(Color.gray);
        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new AddEmployee();
               setVisible(false);

            }
        });
        img.add(add);

        JButton view = new JButton("view employee");
        view.setBounds(565,270,150,40);
        view.setForeground(Color.white);
        view.setBackground(Color.gray);
        view.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new viewemployee();
                setVisible(false);

            }
        });
        img.add(view);

        JButton rem = new JButton("Remove employee");
        rem.setBounds(440,370,150,40);
        rem.setForeground(Color.white);
        rem.setBackground(Color.gray);
        rem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new removeemplyee();
                setVisible(false);

            }
        });
        img.add(rem);


        setSize(1120, 630);
        setLocation(250, 100);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args) {
        new main();

    }
}
