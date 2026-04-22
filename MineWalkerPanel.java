import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Point;
 
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

/**
 * 
*makes the mine walker game with all the bells and whistles, 
*its even got a an amazing GUI.
*@author WIll Huthcins;
*/



public class MineWalkerPanel extends JPanel {

    TileButton[][] tileButtons = new TileButton[10][10];
    int lives = 5;
    JLabel livesLabel;
    JTextField theActualPercent;
    TileButton playerPos;
    TileButton boxes;
    int theActualActualPercent = 30;

    int playerRow = 0;
    int playerCol = 0;






    public MineWalkerPanel() {

        setLayout(new BorderLayout());
        this.setPreferredSize(new Dimension(500, 400));

        JPanel controlsPanel = new JPanel();
        add(controlsPanel, BorderLayout.NORTH);
        controlsPanel.setPreferredSize(new Dimension(450, 50));
        controlsPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));

        JButton newGame = new JButton("New Game");
        newGame.addActionListener(new NewGameListener());
        JLabel minePercent = new JLabel("Mine Percent: 30%");

        
        theActualPercent = new JTextField();

        controlsPanel.add(newGame);
        controlsPanel.add(minePercent);
        controlsPanel.add(theActualPercent);

        // color Key colorKey

        JPanel colorKeyPanel = new JPanel();
        add(colorKeyPanel, BorderLayout.WEST);
        colorKeyPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        colorKeyPanel.setPreferredSize(new Dimension(120, 40));

        JLabel margn = new JLabel();
        margn.setPreferredSize(new Dimension(110, 55));
        

        JLabel mine0 = new JLabel("0 Mine Neighbors");
        mine0.setPreferredSize(new Dimension(110, 20));
        mine0.setHorizontalAlignment(SwingConstants.CENTER);
        mine0.setOpaque(true);
        mine0.setBackground(Color.GREEN);
        JLabel mine1 = new JLabel("1 Mine Neighbors");
        mine1.setPreferredSize(new Dimension(110, 20));
        mine1.setHorizontalAlignment(SwingConstants.CENTER);
        mine1.setOpaque(true);
        mine1.setBackground(Color.YELLOW);
        JLabel mine2 = new JLabel("2 Mine Neighbors");
        mine2.setPreferredSize(new Dimension(110, 20));
        mine2.setHorizontalAlignment(SwingConstants.CENTER);
        mine2.setOpaque(true);
        mine2.setBackground(Color.ORANGE);
        JLabel mine3 = new JLabel("3 Mine Neighbors");
        mine3.setPreferredSize(new Dimension(110, 20));
        mine3.setHorizontalAlignment(SwingConstants.CENTER);
        mine3.setOpaque(true);
        mine3.setBackground(Color.RED);
        JLabel exploded = new JLabel("Exploded Mine");
        exploded.setPreferredSize(new Dimension(110, 20));
        exploded.setHorizontalAlignment(SwingConstants.CENTER);
        exploded.setOpaque(true);
        exploded.setBackground(Color.BLACK);
        exploded.setForeground(Color.WHITE);
        JLabel youAreHere = new JLabel("X <- You");
        youAreHere.setPreferredSize(new Dimension(110, 20));
        youAreHere.setHorizontalAlignment(SwingConstants.CENTER);
        youAreHere.setOpaque(true);
        youAreHere.setBackground(Color.WHITE);
        colorKeyPanel.add(margn);
        colorKeyPanel.add(mine0);
        colorKeyPanel.add(mine1);
        colorKeyPanel.add(mine2);
        colorKeyPanel.add(mine3);
        colorKeyPanel.add(exploded);
        colorKeyPanel.add(youAreHere);

        // gridPanel gridPanel
        
        

        JPanel gridPanel = new JPanel(new GridLayout(10, 10));
        add(gridPanel, BorderLayout.CENTER);
        gridPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        gridPanel.setPreferredSize(new Dimension(400, 400));

        

        for (int i = 0; i < tileButtons.length; i++) {
            for (int j = 0; j < tileButtons[i].length; j++) {
                tileButtons[i][j] = new TileButton(i, j);
                tileButtons[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                tileButtons[i][j].setBackground(Color.GRAY);
                tileButtons[i][j].addActionListener(new TileButtonListener(i, j));
                gridPanel.add(tileButtons[i][j]);
            }
        }
        //Point path = new ArrayList<>();
        
        ArrayList<Point> path = RandomPath.getPath(10);
        System.out.println(path);
        for (Point p : path) {
            tileButtons[p.x][p.y].setPath(true);
        }

        //24 mines for 30%
        int tileSize = 100;
        int minesNum = (tileSize - path.size()) * theActualActualPercent/100;
        

        while (minesNum > 0){
            int row = (int)(Math.random() * 10);
            int col = (int)(Math.random() * 10);

            Point p = new Point(row, col);
            if(path.contains(p)){
                continue;
            }
            if(!tileButtons[row][col].isMine()){
                tileButtons[row][col].setMine(true);
                minesNum--;
                
            }
            
        }
        playerPos = tileButtons[0][0];
        playerRow = 0;
        playerCol = 0;

        playerPos.setText("X");
        playerPos.setHidden(false);
        playerPos.setBackground(Color.GREEN);
        NeighborCounts();
        
        

        


        // reportPanel report Panel
        JPanel reportPanel = new JPanel();
        add(reportPanel, BorderLayout.SOUTH);
        reportPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        reportPanel.setPreferredSize(new Dimension(90, 50));

        livesLabel = new JLabel("Lives: " + lives);
        reportPanel.add(livesLabel);
        }


        private class TileButtonListener implements ActionListener {
            private final int row;
            private final int col;

            public TileButtonListener(int row, int col){
                this.row = row;
                this.col = col;
            }
            public void actionPerformed(ActionEvent e) {
                TileButton clickedTile = (TileButton) e.getSource();

                boolean isAdjacent = (row == playerRow && Math.abs(col - playerCol) == 1) || (col == playerCol && Math.abs(row - playerRow) == 1);

                if(!isAdjacent){
                    return;
                }

                if (clickedTile.isMine() && clickedTile.isHidden()) {
                clickedTile.setHidden(false);
                clickedTile.setBackground(Color.BLACK);
                clickedTile.setText("M");
                clickedTile.setEnabled(false); 
                lives--;
                livesLabel.setText("Lives: " + lives);
                }else {
                    if (clickedTile.isHidden()) {
                        clickedTile.setHidden(false);
                        
                        int neighbors = clickedTile.getNumMineNeighbors();
                        clickedTile.setText(neighbors == 0 ? "" : String.valueOf(neighbors));

                        switch (clickedTile.getNumMineNeighbors()) {
                            case 0:
                                clickedTile.setBackground(Color.GREEN);
                                break;
                            case 1:
                                clickedTile.setBackground(Color.YELLOW);
                                break;
                            case 2:
                                clickedTile.setBackground(Color.ORANGE);
                                break;
                            case 3:
                                clickedTile.setBackground(Color.RED);
                                break;
                            default:
                                clickedTile.setBackground(Color.RED);
                                break;
                        }
                    }
                    //tileButtons[playerRow][playerCol].setText("");
                    TileButton oldTile = tileButtons[playerRow][playerCol];

                    if (!oldTile.isMine()) {
                        int n = oldTile.getNumMineNeighbors();
                        oldTile.setText(n == 0 ? "" : String.valueOf(n));
                    } else {
                        oldTile.setText("M");
                    }

                    playerRow = row;
                    playerCol = col;
                    tileButtons[playerRow][playerCol].setText("X");
                    playerPos = tileButtons[playerRow][playerCol];
            }
            if(lives <= 0){
                JOptionPane.showMessageDialog(MineWalkerPanel.this, "You ran out of lives.");
                endGame();
                return;
            }
            if(playerRow == tileButtons.length - 1 && playerCol == tileButtons[0].length - 1){
                JOptionPane.showMessageDialog(MineWalkerPanel.this, "You got to the end");
                endGame();
            }

            
        }
        private void endGame(){
                for (int row = 0; row < tileButtons.length; row++) {
                    for (int col = 0; col < tileButtons[row].length; col++) {
                        TileButton tile = tileButtons[row][col];
                        tile.setEnabled(false);
                        if (tile.isMine() && tile.isHidden()) {
                            tile.setHidden(false);
                            tile.setBackground(Color.BLACK);
                            
                        }
                    }
                }
            }
    
    }
        private class NewGameListener implements ActionListener{
            public void actionPerformed(ActionEvent e){

                lives = 5;
                livesLabel.setText("Lives: " + lives);

                try{
                    theActualActualPercent = Integer.parseInt(theActualPercent.getText());
                }catch(NumberFormatException ex){
                    theActualActualPercent = 30;
                }

                for (int row = 0; row < tileButtons.length; row++){
                    for(int col = 0; col < tileButtons[row].length; col++){
                        TileButton tile = tileButtons[row][col];

                        tile.setEnabled(true);
                        tile.setHidden(true);
                        tile.setMine(false);
                        tile.setPath(false);
                        tile.setNumMineNeighbors(0);
                        tile.setText("");
                        tile.setBackground(Color.GRAY);

                    }
                }

                ArrayList<Point> path = RandomPath.getPath(10);
                for(Point p : path){
                    tileButtons[p.x][p.y].setPath(true);
                }

                int tileCount = 100;
                int minesToPlace = (tileCount - path.size()) * theActualActualPercent / 100;

                while(minesToPlace > 0){
                    int r = (int)(Math.random() * 10);
                    int c = (int)(Math.random() * 10);

                    TileButton tile = tileButtons[r][c];
                    if(!tile.isPath() && !tile.isMine()){
                        tile.setMine(true);
                        minesToPlace--;
                    }
                }

                NeighborCounts();

                playerRow = 0;
                playerCol = 0;
                playerPos = tileButtons[0][0];
                playerPos.setHidden(false);
                playerPos.setText("X");
                playerPos.setBackground(Color.GREEN);


            }
        }
        


    
    private void NeighborCounts(){
        for(int row = 0; row < tileButtons.length; row++){
            for(int col = 0; col < tileButtons[row].length; col++){
                if(tileButtons[row][col].isMine()){
                    tileButtons[row][col].setNumMineNeighbors(-1);
                    continue;
                }
                int count = 0;

                if(row > 0 && tileButtons[row - 1][col].isMine()){
                    count++;
                }
                if(row < tileButtons.length - 1 && tileButtons[row + 1][col].isMine()){
                    count++;
                }
                if (col > 0 && tileButtons[row][col - 1].isMine()) {
                    count++;
                }
                if (col < tileButtons[row].length - 1 && tileButtons[row][col + 1].isMine()) {
                    count++;
                }
                tileButtons[row][col].setNumMineNeighbors(count);
                

            }
        }
    }
}







