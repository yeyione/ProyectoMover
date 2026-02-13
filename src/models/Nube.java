package models;

import processing.core.PApplet;

public class Nube extends Figura {
    private int velocidad;
    
    public Nube(Posicion posicion, int velocidad) {
        super(posicion, new Dimension(60, 30), 255);
        this.velocidad = velocidad;
    }
    
    @Override
    public void dibujar(PApplet p) {
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        
        p.noStroke();
        p.fill(255, 255, 255, 220);
        
        p.ellipse(x, y, 50, 25);
        p.ellipse(x + 20, y - 10, 45, 22);
        p.ellipse(x - 20, y - 10, 45, 22);
        p.ellipse(x + 35, y, 40, 20);
    }
    
    @Override
    public void moverHorizontal() {
        float x = this.posicion.getX();
        x -= velocidad;
        if (x < -100) x = 800;
        this.posicion.setX(x);
    }
}