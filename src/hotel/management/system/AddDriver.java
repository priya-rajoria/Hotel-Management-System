package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddDriver extends JFrame implements ActionListener{
    
    JButton add, cancel;
    JTextField  tfname, tfage, tfcampany, tfmodel, tflocation;
    JComboBox  availablecombo, gendercombo; ;
    AddDriver(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Add Driver");
        heading.setFont(new Font("Tahoma",Font.BOLD,18));
        heading.setBounds(150,10,200,20);
        add(heading);
        
        JLabel lblname = new JLabel("Name");
        lblname.setFont(new Font("Tahoma",Font.PLAIN,16));
        lblname.setBounds(60,70,120,30);
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(200,70,150,30);
        add(tfname);
        
        JLabel lblage = new JLabel("Age");
        lblage.setFont(new Font("Tahoma",Font.PLAIN,16));
        lblage.setBounds(60,110,120,30);
        add(lblage);
        
        tfage = new JTextField();
        tfage.setBounds(200,110,150,30);
        add(tfage);
        
       
        JLabel lblgender = new JLabel("Gender");
        lblgender.setFont(new Font("Tahoma",Font.PLAIN,16));
        lblgender.setBounds(60,150,120,30);
        add(lblgender);
        
        String genderOptions[] = {"Male ","Female"};
        gendercombo = new JComboBox(genderOptions);
        gendercombo.setBounds(200,150,150,30);
        gendercombo.setBackground(Color.WHITE);
        add(gendercombo);
        
        JLabel lblcampany = new JLabel("Car Campany");
        lblcampany.setFont(new Font("Tahoma",Font.PLAIN,16));
        lblcampany.setBounds(60,190,120,30);
        add(lblcampany);
        
         tfcampany = new JTextField();
        tfcampany.setBounds(200,190,150,30);
        add(tfcampany);
        
         JLabel lblmodel = new JLabel("Car Model");
        lblmodel.setFont(new Font("Tahoma",Font.PLAIN,16));
        lblmodel.setBounds(60,230,120,30);
        add(lblmodel);
        
        tfmodel = new JTextField();
        tfmodel.setBounds(200,230,150,30);
        add(tfmodel);
        
         JLabel lblavailable = new JLabel("Availability");
        lblavailable.setFont(new Font("Tahoma",Font.PLAIN,16));
        lblavailable.setBounds(60,270,120,30);
        add(lblavailable);
        
        String availableOptions[] = {"Available","Busy"};
        availablecombo = new JComboBox(availableOptions);
        availablecombo.setBounds(200,270,150,30);
        availablecombo.setBackground(Color.WHITE);
        add(availablecombo);
        
         JLabel lbllocation = new JLabel("Location");
        lbllocation.setFont(new Font("Tahoma",Font.PLAIN,16));
        lbllocation.setBounds(60,310,120,30);
        add(lbllocation);
        
        tflocation = new JTextField();
        tflocation.setBounds(200,310,150,30);
        add(tflocation);
        
         add = new JButton("Add Driver");
	add.addActionListener(this);
	add.setBounds(60, 370, 130, 30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
	add(add);
        
         cancel = new JButton("Cancel");
	cancel.addActionListener(this);
	cancel.setBounds(220, 370, 130, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
	add(cancel);
        
          ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("icons-20250910T073822Z-1-001/eleven.jpg"));
          Image i2 = i1.getImage().getScaledInstance(500, 300,Image.SCALE_DEFAULT);
         ImageIcon i3 = new ImageIcon(i2);
          JLabel image = new JLabel(i3);
         image.setBounds(400,50,500,330);
          add(image);
        
        
        
        
        setBounds(300,200,980,470);
        setVisible(true);   
}
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == add) {
            String name = tfname.getText();
            String age = tfage.getText();
            String Gender = (String) gendercombo.getSelectedItem();
            String carcampany = tfcampany.getText();
            String carmodel = tfmodel.getText();
            String Availability = (String) availablecombo.getSelectedItem();
            String Location = tflocation.getText();
            
            
            try {
                Conn conn = new Conn();
                String str = "insert into driver values( '"+name+"', '"+age+"', '"+Gender+"','"+carcampany+"', '"+carmodel+"','"+Availability+"','"+Location+"')";
           
                conn.s.executeUpdate(str);
                
                JOptionPane.showMessageDialog(null,"New Driver Added Successfully");
                
                setVisible(false);
            }catch (Exception e) {
                e.printStackTrace();
            }
        }else {
            setVisible(false);
        }
    }
public static void main(String[]args){
    new AddDriver();
}
}

   
