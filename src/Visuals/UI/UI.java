package Visuals.UI;
import javax.swing.*;
import java.awt.*;

public class UI extends JFrame {
    public static final int WIDTH = 300;
    public static final int HEIGHT = 500;

    protected UI(){
        initializeDesign();
    }
    private void initializeDesign(){
        setSize(WIDTH, HEIGHT);
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
    }
}

