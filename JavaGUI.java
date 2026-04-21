import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class JavaGUI implements ActionListener {

    private JFrame frame;
    private JPanel panel;
    private JButton button;
    private JLabel label;
    private JTextField textField;
    private JLabel labelHi; // 1. เพิ่มการประกาศตัวแปรตรงนี้

    public JavaGUI() {
        frame = new JFrame();
        frame.setTitle("Java GUI");
        frame.setSize(400, 300); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        
        label = new JLabel("Enter your name:"); 
        button = new JButton("Click Me!");
        textField = new JTextField(15);
        
        // ลงทะเบียน Event ให้กับปุ่ม
        button.addActionListener(this);
        
        labelHi = new JLabel(""); // สร้าง Object ของ labelHi
        
        panel.add(label);
        panel.add(textField);
        panel.add(button);
        panel.add(labelHi);
        
        frame.add(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new JavaGUI();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            // 2. ตั้งชื่อตัวแปรให้ถูกต้องและรับค่าจาก textField
            String name = textField.getText();
            String textHi = "Hi " + name;
            
            // 3. แสดงผลลัพธ์ที่ labelHi
            labelHi.setText(textHi);
        }
    }
}