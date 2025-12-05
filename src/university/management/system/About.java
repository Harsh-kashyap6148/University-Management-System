package university.management.system;

import javax.swing.*;
import java.awt.*;

public class About extends JFrame {

    About() {
        setSize(1550,850);
       
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/Harsh (2).jpg"));
        Image i2 = i1.getImage().getScaledInstance(610, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(430, 20, 1500, 750);
        add(image);
        
        JLabel heading = new JLabel("<html>University<br/>Management System</html>");
        heading.setBounds(70, 20, 1000, 250);
        heading.setFont(new Font("Tahoma", Font.BOLD, 70));
        add(heading);
        
        JLabel name = new JLabel("Developed By : Harsh");
        name.setBounds(70, 300, 650, 50);
        name.setFont(new Font("Tahoma", Font.BOLD, 40));
        add(name);
        
        JLabel git = new JLabel("GitHub : Harsh-kashyap6148");
        git.setBounds(70, 390, 550, 40);
        git.setFont(new Font("Tahoma", Font.PLAIN, 30));
        add(git);
        
        JLabel rollno = new JLabel("Roll number: 23071003349");
        rollno.setBounds(70, 430, 550, 40);
        rollno.setFont(new Font("Tahoma", Font.PLAIN, 30));
        add(rollno);
        
        JLabel education = new JLabel("Education : Bachelor of computer application");
        education.setBounds(70, 470, 650, 40);
        education.setFont(new Font("Tahoma", Font.PLAIN, 30));
        add(education);
        
        JLabel contact = new JLabel("Contact : kashyapharsh6148@gmail.com");
        contact.setBounds(70, 350, 600, 40);
        contact.setFont(new Font("Tahoma", Font.PLAIN, 30));
        add(contact); 
        
        setLayout(null);
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new About();
    }
}
