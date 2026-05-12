package juego;

import entorno.Entorno;
import java.awt.Image;
import java.awt.Rectangle;

import javax.swing.ImageIcon;

public class Pelotita {
	
	private static double x;
	private static double y;
	private double escala;
	private static double aceleracionX;
	private static double aceleracionY;
	private static double angulotiro;
	private Image imagen;
	
	public Pelotita(double px, double py){
		x = px;
		y = py;
		aceleracionX = 0;
		aceleracionY = 0;
		escala = 0.7;
		imagen = new ImageIcon(this.getClass().getResource("pelotita2.png")).getImage();
	}
	
	public void Tiro(Entorno entorno){
		y+=(Math.sin(angulotiro)*aceleracionY);
		x+=(Math.cos(angulotiro)*aceleracionX);
		
		if (x-13<=0 || x+13>=entorno.ancho())
			aceleracionX = -aceleracionX;
	    if (y-13<=0 || y+13>=entorno.alto())
			aceleracionY = -aceleracionY;
	
	}
	public void dibujarse(Entorno entorno){
		entorno.dibujarImagen(imagen, x, y, 0, escala);
	}
	public void Reducir() {
		escala=0.4;
	}
	public static double getAceleracionX(){
		return aceleracionX;
	}
	public static double getAceleracionY(){
		return aceleracionY;
	}
	public static void setAceleracionX(double a){
		aceleracionX =  a;
	}
	public static void setAceleracionY(double a){
		aceleracionY =  a;
	}
	public static void setAnguloTiro(double a){
		angulotiro=a;
	}
	public static double getX(){
		return x;
	}
	public static double getY(){
		return y;
	}
	public static void setX(double a) {
		x=a;
	}
	public static void setY(double a) {
		y=a;
	}

	public Rectangle getBounds(){
		return new Rectangle ((int) x-12, (int)y-12, 25,25);
	}

}
