package juego;

import java.awt.Image;

import javax.swing.ImageIcon;

import entorno.Entorno;

public class BarraDePotencia {
	private double x;
	private double y;
	private double escala;
	private Image imagen0;
	private Image imagen1;
	private Image imagen2;
	private Image imagen3;
	private Image imagen4;
	private Image imagen5;
	
	public BarraDePotencia() {
		if(Pelotita.getX()<=700)
			x=Pelotita.getX()+50;
		if (Pelotita.getX()>700)
			x=Pelotita.getX()-50;
		if (Pelotita.getY()>=100)
			y=Pelotita.getY()-40;
		if (Pelotita.getY()<100)
			y=Pelotita.getY()+40;
		
		escala=0.5;
		imagen0 = new ImageIcon(this.getClass().getResource("Barra0.png")).getImage();
		imagen1 = new ImageIcon(this.getClass().getResource("Barra1.png")).getImage();
		imagen2 = new ImageIcon(this.getClass().getResource("Barra2.png")).getImage();
		imagen3 = new ImageIcon(this.getClass().getResource("Barra3.png")).getImage();
		imagen4 = new ImageIcon(this.getClass().getResource("Barra4.png")).getImage();
		imagen5 = new ImageIcon(this.getClass().getResource("Barra5.png")).getImage();
		
	}
	public void Dibujarse(Entorno entorno, double a) {
		if (a>0 && a<=2)
			entorno.dibujarImagen(imagen0, x, y, 0, escala);
		if (a>2 && a<=4)
			entorno.dibujarImagen(imagen1, x, y, 0, escala);
		if (a>4 && a<=6)
			entorno.dibujarImagen(imagen2, x, y, 0, escala);
		if (a>6 && a<=8)
			entorno.dibujarImagen(imagen3, x, y, 0, escala);
		if (a>8 && a<=10)
			entorno.dibujarImagen(imagen4, x, y, 0, escala);
		if (a>10 && a<=13)
			entorno.dibujarImagen(imagen5, x, y, 0, escala);
		
	}
}
