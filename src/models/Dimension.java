package models;

public class Dimension {
    private int ancho;
    private int alto;
    
    public Dimension(){
        this(0,0);
    }
    
    public Dimension(int ancho, int alto){
        this.alto = alto;
        this.ancho = ancho;
    }
    
    public int getAlto(){ return alto; }
    public int getAncho(){ return ancho; }
    
    public void setAlto(int alto) { this.alto = alto; }
    public void setAncho(int ancho) { this.ancho = ancho; }
}