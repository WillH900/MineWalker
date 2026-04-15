import javax.swing.JFrame;

public class MineWalker {
    
    public static void main(String[] args){
        JFrame frame = new JFrame("Mine Walker");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		MineWalkerPanel panel = new MineWalkerPanel();
		frame.getContentPane().add(panel);
		
		frame.pack();
		frame.setVisible(true);
    }

}
