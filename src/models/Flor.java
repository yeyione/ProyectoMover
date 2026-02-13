package models;

import processing.core.PApplet;

public class Flor extends Figura {
    
    public Flor(Posicion posicion) {
        super(posicion, new Dimension(15, 15), 255);
    }
    
    @Override
    public void dibujar(PApplet p) {
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        
        p.fill(255, 192, 203);
        p.noStroke();
        p.ellipse(x, y, 8, 8);
        p.ellipse(x - 5, y + 5, 8, 8);
        p.ellipse(x + 5, y + 5, 8, 8);
        p.ellipse(x - 5, y - 5, 8, 8);
        p.ellipse(x + 5, y - 5, 8, 8);
        
        p.fill(255, 255, 0);
        p.ellipse(x, y, 5, 5);
    }
}