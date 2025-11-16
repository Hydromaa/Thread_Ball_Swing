package com.mycompany.thread_ball;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.util.List;
import java.awt.Graphics;
import java.util.Random;

public class Zone_Jeu extends JPanel {

    private List<Balle> balles = new ArrayList<>();
    private List<Obstacle> obstacles = new ArrayList<>();

    public Zone_Jeu() {
        this.setPreferredSize(new Dimension(450 , 450));
        this.setBackground(Color.WHITE);
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        obstacles.add(new Obstacle(200, 200, 100, 80, Color.GRAY));
    }

    public void ajouterBalle(Balle balle) {
        balles.add(balle);
        repaint();
    }

    public void retirerBalle() {
        if (!balles.isEmpty()) {
            int rdm = (int) (Math.random() * balles.size());
            balles.remove(rdm);
            repaint();
        }

    }

    public void animer() {
        for (Balle balle : balles){
            balle.deplacer(getWidth(), getHeight(), obstacles);
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        for (Obstacle obs : obstacles) {
            g2d.setColor(obs.getCouleur());
            g2d.fillRect(obs.getX(), obs.getY(), obs.getLargeur(), obs.getHauteur());
        }

        for (Balle balle : balles) {
            g2d.setColor(balle.getCouleur());
            g2d.fillOval(balle.getX(), balle.getY(), balle.getDiametre(), balle.getDiametre());
        }
    }

}
