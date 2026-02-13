package models;

import processing.core.PApplet;

public class Gato extends Figura {
    
    public Gato() {
        super();
    }
    
    public Gato(Posicion posicion, Dimension dimension, int color) {
        super(posicion, dimension, color);
    }
    
    @Override
    public void dibujar(PApplet p) {
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        
        p.pushMatrix();
        p.translate(x, y);
        
        // CUERPO
        p.fill(this.color);
        p.stroke(0);
        p.strokeWeight(1);
        p.ellipse(0, 0, 40, 35);
        
        // CABEZA
        p.ellipse(25, -10, 25, 25);
        
        // OREJAS
        p.fill(this.color);
        p.triangle(20, -25, 15, -20, 25, -20);
        p.triangle(30, -25, 25, -20, 35, -20);
        
        // OREJAS (interior rosado)
        p.fill(255, 192, 203);
        p.triangle(21, -24, 18, -20, 24, -20);
        p.triangle(29, -24, 26, -20, 32, -20);
        
        // OJOS
        p.fill(0);
        p.ellipse(20, -15, 3, 5);
        p.ellipse(30, -15, 3, 5);
        
        // NARIZ
        p.fill(255, 150, 150);
        p.ellipse(25, -10, 4, 3);
        
        // BIGOTES
        p.stroke(0);
        p.strokeWeight(1);
        p.line(15, -10, 0, -12);
        p.line(15, -8, 0, -8);
        p.line(35, -10, 50, -12);
        p.line(35, -8, 50, -8);
        
        // BOCA
        p.noFill();
        p.stroke(255, 100, 100);
        p.arc(25, -7, 8, 5, 0, PApplet.PI);
        
        // COLA
        p.stroke(this.color);
        p.strokeWeight(3);
        p.noFill();
        p.arc(-20, 0, 30, 20, 0, PApplet.PI/2);
        
        // PATITAS
        p.fill(this.color);
        p.stroke(0);
        p.ellipse(-10, 15, 8, 5);
        p.ellipse(5, 15, 8, 5);
        
        p.popMatrix();
    }
    
    public void mover(int tecla, int anchoPantalla, int altoPantalla) {
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        
        if (tecla == PApplet.RIGHT) x += 5;
        if (tecla == PApplet.LEFT) x -= 5;
        if (tecla == PApplet.UP) y -= 5;
        if (tecla == PApplet.DOWN) y += 5;
        
        // Límites
        if (x < 30) x = 30;
        if (x > anchoPantalla - 70) x = anchoPantalla - 70;
        if (y < 150) y = 150;
        if (y > 280) y = 280;
        
        this.posicion.setX(x);
        this.posicion.setY(y);
    }
}
