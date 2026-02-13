package models;

import proyectomover.InterFaceFiguras;
import processing.core.PApplet;

public abstract class Figura implements InterFaceFiguras {
    
    protected Posicion posicion;
    protected Dimension dimension;
    protected int color;
    
    public Figura() {
        this(new Posicion(), new Dimension(50, 50), 255);
    }
    
    public Figura(Posicion posicion, Dimension dimension, int color) {
        this.posicion = posicion;
        this.dimension = dimension;
        this.color = color;
    }
    
    public Posicion getPosicion() { return posicion; }
    public Dimension getDimension() { return dimension; }
    public int getColor() { return color; }
    
    public void setPosicion(Posicion p) { this.posicion = p; }
    public void setDimension(Dimension d) { this.dimension = d; }
    public void setColor(int c) { this.color = c; }
    
    public abstract void dibujar(PApplet p);
    
    @Override
    public void moverHorizontal() {
        float xNueva = this.posicion.getX() + 1;
        this.posicion.setX(xNueva);
    }
    
    @Override
    public void moverVertical() {
        float yNueva = this.posicion.getY() + 1;
        this.posicion.setY(yNueva);
    }
    
    @Override
    public boolean mouseIsOver(int punteroX, int punteroY) {
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        int ancho = this.dimension.getAncho();
        int alto = this.dimension.getAlto();
        return (punteroX >= x && punteroX <= x + ancho &&
                punteroY >= y && punteroY <= y + alto);
    }
}