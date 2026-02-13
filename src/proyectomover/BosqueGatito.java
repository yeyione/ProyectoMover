package proyectomover;

import processing.core.PApplet;
import models.*;

public class BosqueGatito extends PApplet {
    
    public static void main(String[] args) {
        PApplet.main("proyectomover.BosqueGatito");
    }
    
    Gato gatito;
    Arbol[] arboles;
    Nube[] nubes;
    Sol sol;
    Flor[] flores;
    
    @Override
    public void settings() {
        size(600, 400);
    }
    
    @Override
    public void setup() {
        // GATITO
        gatito = new Gato(new Posicion(300, 250), new Dimension(40, 35), color(255, 165, 0));
        
        // ÁRBOLES
        arboles = new Arbol[6];
        arboles[0] = new Arbol(new Posicion(80, 240));
        arboles[1] = new Arbol(new Posicion(180, 260));
        arboles[2] = new Arbol(new Posicion(280, 250));
        arboles[3] = new Arbol(new Posicion(380, 255));
        arboles[4] = new Arbol(new Posicion(480, 245));
        arboles[5] = new Arbol(new Posicion(580, 265));
        
        // NUBES
        nubes = new Nube[4];
        nubes[0] = new Nube(new Posicion(50, 50), 1);
        nubes[1] = new Nube(new Posicion(250, 80), 2);
        nubes[2] = new Nube(new Posicion(450, 120), 1);
        nubes[3] = new Nube(new Posicion(550, 30), 3);
        
        // SOL
        sol = new Sol(new Posicion(550, 60));
        
        // FLORES
        flores = new Flor[3];
        flores[0] = new Flor(new Posicion(40, 290));
        flores[1] = new Flor(new Posicion(200, 280));
        flores[2] = new Flor(new Posicion(520, 285));
        
        println("=== 🐱 BOSQUE DEL GATITO 🐱 ===");
        println("Usa FLECHAS para mover al gatito");
        println("Presiona R para reiniciar");
    }
    
    @Override
    public void draw() {
        // CIELO
        background(135, 206, 235);
        
        // NUBES
        for (Nube nube : nubes) {
            nube.dibujar(this);
            nube.moverHorizontal();
        }
        
        // SOL
        sol.dibujar(this);
        
        // SUELO
        fill(34, 139, 34);
        noStroke();
        rect(0, 300, width, 100);
        
        // PASTITOS
        stroke(34, 139, 34);
        strokeWeight(2);
        for (int i = 0; i < width; i += 30) {
            line(i, 300, i - 5, 320);
            line(i, 300, i + 5, 320);
        }
        
        // ÁRBOLES
        for (Arbol arbol : arboles) {
            arbol.dibujar(this);
        }
        
        // FLORES
        for (Flor flor : flores) {
            flor.dibujar(this);
        }
        
        // GATITO
        gatito.dibujar(this);
        
        // TEXTO
        fill(255);
        textSize(14);
        text("🐱 Gatito: " + (int)gatito.getPosicion().getX() + 
             ", " + (int)gatito.getPosicion().getY(), 10, 30);
        text("🌳 Bosque POO", 10, 50);
    }
    
    @Override
    public void keyPressed() {
        if (keyCode == RIGHT || keyCode == LEFT || 
            keyCode == UP || keyCode == DOWN) {
            gatito.mover(keyCode, width, height);
        }
        
        if (key == 'r' || key == 'R') {
            gatito.getPosicion().setX(300);
            gatito.getPosicion().setY(250);
            println("🐱 Gatito reiniciado");
        }
    }
}