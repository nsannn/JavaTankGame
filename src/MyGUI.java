//import Users.noske.IdeaProjects.DerievedMainMembers.Tank;
//import Users.noske.IdeaProjects.Threading.Loader;
//import Users.noske.IdeaProjects.Threading.Saver;
//
//import javax.swing.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//
//public class MyGUI implements ActionListener {
//    private JFrame frame;
//    private JButton saveButton;
//    private JButton loadButton;
//    private Tank tank;
//
//    public MyGUI() {
//        frame = new JFrame("Tank Operations");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        // Create buttons
//        saveButton = new JButton("Save");
//        loadButton = new JButton("Load");
//
//        // Add action listeners
//        saveButton.addActionListener(this);
//        loadButton.addActionListener(this);
//
//        // Add buttons to frame
//        JPanel panel = new JPanel();
//        panel.add(saveButton);
//        panel.add(loadButton);
//        frame.add(panel);
//
//        frame.pack();
//        frame.setVisible(true);
//
//        tank = new Tank(2001, 100, 0, 0, 10, false, Tank.CannonType.FIREBIRD, Tank.HullType.HUNTER, 10, 2, "Blue");
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource() == saveButton) {
//            // Perform save operation
//
//            SwingUtilities.invokeLater(new Saver(tank));
//            System.out.println("Saved to bin");
//        } else if (e.getSource() == loadButton) {
//            // Perform load operation
//            Loader loader = new Loader();
//            loader.run();
////            SwingUtilities.invokeLater(loader);
//            try {
//                loader.join();
//            } catch (InterruptedException ex) {
//                throw new RuntimeException(ex);
//            }
//            System.out.println("Loaded from bin");
//            System.out.println("Loaded tank: " + Loader.getTankToDeserialize());
//        }
//    }
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(MyGUI::new);
//    }
//}