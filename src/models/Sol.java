package models;

import processing.core.PApplet;

public class Sol extends Figura {
    
    public Sol(Posicion posicion) {
        super(posicion, new Dimension(50, 50), 255);
    }
    
    @Override
    public void dibujar(PApplet p) {
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        
        p.fill(255, 255, 0);
        p.noStroke();
        p.ellipse(x, y, 50, 50);
        
        p.stroke(255, 255, 0);
        p.strokeWeight(2);
        p.line(x, y, x + 20, y - 20);
        p.line(x, y, x + 30, y);
        p.line(x, y, x + 20, y + 20);
        p.line(x, y, x - 20, y - 20);
        p.line(x, y, x - 30, y);
        p.line(x, y, x - 20, y + 20);
    }
}