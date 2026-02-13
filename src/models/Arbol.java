package models;

import processing.core.PApplet;

public class Arbol extends Figura {
    
    public Arbol(Posicion posicion) {
        super(posicion, new Dimension(50, 100), 34);
    }
    
    @Override
    public void dibujar(PApplet p) {
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        
        // TRONCO
        p.fill(101, 67, 33);
        p.stroke(0);
        p.strokeWeight(1);
        p.rect(x - 8, y, 16, 60);

        // COPA
        p.fill(34, 139, 34);
        p.noStroke();
        
        // Base
        p.ellipse(x, y - 20, 60, 40); // Hoja central base
        p.ellipse(x - 20, y - 45, 50, 40);
        p.ellipse(x + 20, y - 45, 50, 40);
        p.ellipse(x - 10, y - 60, 40, 35);
        p.ellipse(x + 10, y - 60, 40, 35);
        p.ellipse(x, y - 70, 35, 30);
        
        // MANZANAS
        p.fill(255, 0, 0);
        p.ellipse(x - 15, y - 55, 8, 8);
        p.ellipse(x + 20, y - 50, 8, 8);
        p.ellipse(x - 5, y - 75, 8, 8);
        p.ellipse(x + 5, y - 40, 8, 8);
    }
}