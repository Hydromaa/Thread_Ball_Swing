package com.mycompany.thread_ball;

import java.awt.Color;

public class Obstacle {

    private int x, y;
    private int largeur, hauteur;
    private Color couleur;

    public Obstacle(int x, int y, int largeur, int hauteur, Color couleur) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.couleur = couleur;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public Color getCouleur() {
        return couleur;
    }

}
