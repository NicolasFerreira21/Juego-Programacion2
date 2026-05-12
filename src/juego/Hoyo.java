package juego;

import java.awt.Color;
import java.awt.Image;
import java.awt.Rectangle;

import javax.swing.ImageIcon;

import entorno.Entorno;

public class Hoyo {
	private static int x;
	private static int y;
	private Image imagen;
	private Color color2;
	
	public Hoyo(int a, int b){
		x=a;
		y=b;
		imagen = new ImageIcon(this.getClass().getResource("hoyo.png")).getImage();
		color2=Color.gray;
		
	}
	public void dibujarse(Entorno entorno){
		entorno.dibujarCirculo(x+1, y+1, 38, color2);
		entorno.dibujarImagen(imagen, x, y, 0, 1.2);
	}
	public static int getX(){
		return x;
	}
	public static int getY(){
		return y;
	}
	public Rectangle getBounds(){
		return new Rectangle ((int)x-5, (int)y-5, 10, 10);
	}
}
