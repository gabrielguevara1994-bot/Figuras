package com.krakedev.figuras;

public class Exagono extends Figura{
	
	private int lado;
	
	public Exagono(String nombre, String color) {
		super(nombre, color);
		// TODO Auto-generated constructor stub
	}

	public Exagono(String nombre, String color,int lado) {
		super(nombre, color);
		this.lado=lado;
		// TODO Auto-generated constructor stub
	} 
	
	
	
	@Override
	public String toString() {
		return "Exagono [nombre=\" + nombre + \", color=\" + color + \"lado=" + lado + "]";
	}

	@Override
	public int calcularPerimetro() {
		// TODO Auto-generated method stub
		return 6*lado;
	}

	@Override
	public double calcularArea() {
		// TODO Auto-generated method stub
		return (3*Math.sqrt(3)*lado*lado)/2;
	}
	
	

}
