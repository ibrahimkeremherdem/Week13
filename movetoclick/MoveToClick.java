
package movetoclick;

import javax.swing.*;

public class MoveToClick {

    public static void main(String[] args) {
        JFrame f = new JFrame("oyun");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(new GamePanel());
        f.pack();
        f.setVisible(true);
    }
}
