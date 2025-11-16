package com.mycompany.thread_ball;

public class Thread_Animation extends Thread {

    private Zone_Jeu zone;
    private boolean running = true;
    private boolean pause = false;

    public Thread_Animation(Zone_Jeu zone) {
        this.zone = zone;
    }

    @Override
    public void run() {
        while (running) {
            if (!pause) {
                zone.animer();
            }
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public void arreter() {
        running = false;
    }

    public void pause() {
        pause = true;
    }

    public void reprendre() {
        pause = false;
    }

    public boolean estEnPause() {
        return pause;
    }

}
