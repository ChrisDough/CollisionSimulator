import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Stack;
import javax.swing.*;





public class Main {

    public static ArrayList<Shape> shapes = new ArrayList<>();
    public static Stack<Shape> removedShapes = new Stack<>();
    public static int windowWidth = 1200;
    public static int windowHeight = 650;
    public static boolean playPause = true;
    public static double speed = 1.0;
    public static String shapeChoice = "Circle";
    public static long startTime;
    public static long lastUpdateTime;
    public static double frameDuration = 0.0; 
    public static JLabel timingLabel;
     




    private static class BasicDisplay extends JPanel{

        public BasicDisplay() {
            setBackground(Color.WHITE); 
            Timer timer = new Timer(16, e -> repaint());
            timer.start();
        }

        @Override 
        public void paintComponent(Graphics g){
            super.paintComponent(g);

            long now = System.nanoTime();
            frameDuration = (now - lastUpdateTime) / 1_000_000.0;
            lastUpdateTime = now;

            for(Shape shp: shapes){
                shp.draw(g);
            }
            if (playPause) {
                for(Shape shp: shapes){
                    shp.move();
                }
            }

            
        }

    }
    
     private static class CircleOnClick implements MouseListener{    

        private final JPanel panel;

        public CircleOnClick(JPanel panel) {
            this.panel = panel; 
        }
        @Override
        public void mousePressed(MouseEvent e) {
            int x = e.getX();
            int y = e.getY();
            boolean intersects = false;
            Shape newShape;
            for (Shape shp: shapes) {
                if ((x > shp._x && x < shp._x + shp.box.width())
                    && (y > shp._y && y < shp._y + shp.box.length())) {
                        removedShapes.push(shp);
                        shapes.remove(shp);
                        intersects = true;
                }
            }
            if(!intersects) {
                switch (shapeChoice) {
                    case "Circle" -> newShape = new Circle(x, y);
                    case "Square" -> newShape = new Square(x, y);
                    case "Triangle" -> newShape = new Triangle(x, y);
                    default -> newShape = new Circle(x, y);
                }
                boolean overlaps = false;
                for (Shape existing: shapes) {
                    if (newShape.box.intersects(existing.box)) {
                        overlaps = true;
                    }
                }
                if (!overlaps) {
                    shapes.add(newShape);
                }
            }
            panel.repaint();
            
        }
        
        @Override
        public void mouseClicked(MouseEvent evt) { }
        @Override
        public void mouseReleased(MouseEvent evt) { }
        @Override
        public void mouseEntered(MouseEvent evt) { }
        @Override
        public void mouseExited(MouseEvent evt) { }
    }
     

    public static void createRandomShape(int x, int y){
        int maxAttempts = 100; 
        int attempts = 0;
        while (attempts < maxAttempts) {
            Shape newShape;
            double r = Math.random();
            if (r < 0.33) {
                newShape = new Circle(x, y);
            } else if (r < 0.66) {
                newShape = new Square(x, y);
            } else {
                newShape = new Triangle(x, y);
            }

       
        boolean overlaps = false;
        for (Shape existing : shapes) {
            if (newShape.box.intersects(existing.box)) {
                overlaps = true;
                break;
            }
        }

        if (!overlaps) {
            shapes.add(newShape);
            return;
        }
        x = (int) (Math.random() * (windowWidth - 190));
        y = (int) (Math.random() * (windowHeight - 30));
        attempts++;
    }
    }
    
      
    public static void doubleShapes(){
        int size = shapes.size();
        int x, y;
        for(int i = 0; i<size;i++){
            x = (int) (Math.random() * (windowWidth - 100)) + 50;
            y = (int) (Math.random() * (windowHeight -100)) + 50;
            createRandomShape(x, y);
        }
    }
    
    

    public static void main(String[] args) throws Exception {
        JFrame window = new JFrame("Collision");
        BasicDisplay displayPanel = new BasicDisplay();
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(9, 1));
        JButton playButton = new JButton("Play/Pause");
        JButton doubleButton = new JButton("Double Shapes");
        JButton clearShapes = new JButton("Clear Shapes");
        JSlider speedControl = new JSlider(0, 200, 100);
        JButton circleButton = new JButton("Circle");
        JButton squareButton = new JButton("Square");
        JButton triangleButton = new JButton("Triangle");
        JButton undoButton = new JButton("Undo Remove");
        timingLabel = new JLabel("Time: 0.0s | Frame: 0.0ms");


        speedControl.addChangeListener(evt -> speed = speedControl.getValue()/100.0);
        speedControl.setLabelTable(speedControl.createStandardLabels(50));
        speedControl.setMajorTickSpacing(50);
        speedControl.setPaintTicks(true);
        speedControl.setPaintLabels(true);  
        speedControl.setPaintLabels(true);

        speedControl.setLabelTable(new Hashtable<>() {{
            put(0, new JLabel("0"));
            put(50, new JLabel("0.5"));
            put(100, new JLabel("1"));
            put(150, new JLabel("1.5"));
            put(200, new JLabel("2"));
        }});

        undoButton.addActionListener(evt -> {
            if (!removedShapes.isEmpty()) {
                shapes.add(removedShapes.pop());
            }
        });
        
        playButton.addActionListener(evt -> playPause = !playPause);
        doubleButton.addActionListener(evt -> doubleShapes());
        clearShapes.addActionListener(evt -> shapes.clear());
        circleButton.addActionListener(evt -> shapeChoice = "Circle");
        squareButton.addActionListener(evt -> shapeChoice = "Square");
        triangleButton.addActionListener(evt -> shapeChoice = "Triangle");
        


        buttonPanel.add(playButton);
        buttonPanel.add(speedControl);
        buttonPanel.add(doubleButton);
        buttonPanel.add(clearShapes);
        buttonPanel.add(circleButton);
        buttonPanel.add(squareButton);
        buttonPanel.add(triangleButton);
        buttonPanel.add(timingLabel);
        buttonPanel.add(undoButton);

        Timer labelUpdateTimer = new Timer(500, e -> {
            long now = System.nanoTime();
            double elapsedSeconds = (now - startTime) / 1_000_000_000.0;
            timingLabel.setText(String.format("Time: %.1fs | Frame: %.2fms", elapsedSeconds, frameDuration));
        });
        labelUpdateTimer.start();


        JPanel container = new JPanel(new BorderLayout());
        container.add(buttonPanel, BorderLayout.WEST);
        container.add(displayPanel, BorderLayout.CENTER);

        startTime = System.nanoTime();
        lastUpdateTime = System.nanoTime();

        window.setContentPane(container);
        displayPanel.addMouseListener(new CircleOnClick(displayPanel));
        window.setSize(windowWidth, windowHeight);
        window.setLocation(300,250);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setVisible(true);

        displayPanel.repaint();
    }
    
    

   
}


