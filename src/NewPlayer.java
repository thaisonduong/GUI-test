import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NewPlayer {
    private JPanel mainPanel;
    private JTextField textField1;
    private JButton enterButton;
    private JButton clearButton;
    private JButton gameButton;
    private JButton backButton;
    private JPasswordField passwordField1;

    public NewPlayer() {
        enterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }

    public static void main(String[] args){
        showNewPlayer();
    }

    public static void showNewPlayer() {
        //Make a new frame object
        JFrame frame = new JFrame("Temperature Converter");
        frame.setContentPane(new NewPlayer().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        //Make sure the form is in the centre of the screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

}
