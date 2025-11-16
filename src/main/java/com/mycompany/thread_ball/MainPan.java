package com.mycompany.thread_ball;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

public class MainPan extends JPanel implements ActionListener {

    JButton btn_ajout = new JButton("Ajouter une balle");
    JButton btn_retrait = new JButton("Retirer une balle");
    JButton btn_pause = new JButton("Pause/Play");

    Zone_Jeu zone_de_jeu = new Zone_Jeu();

    Thread_Animation animation;

    public MainPan() {

        this.setLayout(new BorderLayout());

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.add(zone_de_jeu);

        btn_ajout.setPreferredSize(new Dimension(150, 50));
        btn_ajout.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        btn_ajout.addActionListener(this);
        btn_ajout.setActionCommand("Ajout");

        btn_retrait.setPreferredSize(new Dimension(150, 50));
        btn_retrait.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        btn_retrait.addActionListener(this);
        btn_retrait.setActionCommand("Retrait");

        btn_pause.setPreferredSize(new Dimension(150, 50));
        btn_pause.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        btn_pause.addActionListener(this);
        btn_pause.setActionCommand("Pause");

        //10 et 5 d'espacement
        JPanel wrapper_boutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        wrapper_boutons.add(btn_ajout);
        wrapper_boutons.add(btn_retrait);
        wrapper_boutons.add(btn_pause);

        this.add(wrapper_boutons, BorderLayout.NORTH);
        this.add(wrapper, BorderLayout.CENTER);

        animation = new Thread_Animation(zone_de_jeu);
        animation.start();

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        switch (e.getActionCommand()) {

            case "Ajout":
                System.out.println("Ajout");

                Color couleurAleatoire = new Color(
                        (int) (Math.random() * 256), // Rouge (0-255)
                        (int) (Math.random() * 256), // Vert (0-255)
                        (int) (Math.random() * 256) // Bleu (0-255)
                );

//                double dx = (Math.random() * 6 - 3);
//                double dy = (Math.random() * 6 - 3);
                
                double dx = (15);
                double dy = (15);

                Balle balle = new Balle(Math.random() * 400, Math.random() * 400, dx, dy, 40, couleurAleatoire);
                zone_de_jeu.ajouterBalle(balle);
                break;

            case "Retrait":
                System.out.println("Retrait");

                zone_de_jeu.retirerBalle();
                break;

            case "Pause":
                System.out.println("Pause/Play");
                
                if(animation.estEnPause()){
                    animation.reprendre();
                    System.out.println("Play");
                } else {
                    animation.pause();
                    System.out.println("Pause");
                }
                
                break;
        }

    }

}
