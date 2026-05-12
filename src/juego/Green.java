package juego;

import java.awt.Image;

import javax.swing.ImageIcon;

import entorno.Entorno;

public class Green {
	private double x;
	private double y;
	private Image imagen;
	
	public Green() {
		x=680;
		y=Hoyo.getY();
		imagen = new ImageIcon(this.getClass().getResource("green.png")).getImage();
				
	}
	public void dibujarse(Entorno entorno) {
		entorno.dibujarImagen(imagen, x, y, 0, 0.8);
	}
}
