
package com.mycompany.thread_ball;

import javax.swing.JFrame;

public class MainFen extends JFrame {

    public MainFen() {
    
        setTitle("Thread - Balles");
        setSize(1300,900);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(new MainPan());
        setVisible(true);
    }
    
}
