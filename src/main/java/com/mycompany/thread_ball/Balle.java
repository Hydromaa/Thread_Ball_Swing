package com.mycompany.thread_ball;

import java.awt.Color;
import java.util.List;

public class Balle {

    //Position de la balle
    private double x, y;
    //Valeur ajouter/retirée à la balle => Frame 1 : x = 3, dx = 1 => Frame 2 : x = 4, dx = 1
    //Le position de x évolue dans une direction donnée par dx (Même chose pour Y)
    private double dx, dy;
    private int diametre;
    private Color couleur;

    public Balle(double x, double y, double dx, double dy, int diametre, Color couleur) {
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
        this.diametre = diametre;
        this.couleur = couleur;
    }

    public int getX() {
        return (int) x;
    }

    public int getY() {
        return (int) y;
    }

    public double getDx() {
        return dx;
    }

    public double getDy() {
        return dy;
    }

    public int getDiametre() {
        return diametre;
    }

    public Color getCouleur() {
        return couleur;
    }

    public void deplacer(int largeurZone, int hauteurZone, List<Obstacle> obstacles) {

        x += dx;
        y += dy;

        //Rebond surface gauche/droite
        if (x <= 0 || x >= largeurZone - diametre) {
            dx = -dx;
        }

        //Rebond surface haut/bas
        if (y <= 0 || y >= hauteurZone - diametre) {
            dy = -dy;
        }

        for (Obstacle obs : obstacles) {
            // Centre de la balle
            int centreX = (int) (x + diametre / 2.0);
            int centreY = (int) (y + diametre / 2.0);

            // Point le plus proche sur le rectangle
            int pointProcheX = Math.max(obs.getX(),
                    Math.min(centreX, obs.getX() + obs.getLargeur()));
            int pointProcheY = Math.max(obs.getY(),
                    Math.min(centreY, obs.getY() + obs.getHauteur()));

            // Distance entre le centre de la balle et ce point
            int distanceX = centreX - pointProcheX;
            int distanceY = centreY - pointProcheY;
            double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);

            // Collision ?
            if (distance <= diametre / 2.0) {
                // Rebond horizontal (côtés gauche/droit)
                if (pointProcheX == obs.getX() || pointProcheX == obs.getX() + obs.getLargeur()) {
                    dx = -dx;
                }

                // Rebond vertical (haut/bas)
                if (pointProcheY == obs.getY() || pointProcheY == obs.getY() + obs.getHauteur()) {
                    dy = -dy;
                }
            }
        }

    }
}
