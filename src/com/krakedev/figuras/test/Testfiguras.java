package com.krakedev.figuras.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;

public class Testfiguras {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Cuadrado cuadrado= new Cuadrado("Triangulo","Amarillo", 20);
		Triangulo triangulo = new Triangulo("Cuadrado","Rojo");
		Rectangulo rectangulo= new Rectangulo("Rectangulo", "Verde",20,10);
		
		System.out.println(cuadrado);
		System.out.println(triangulo);
		System.out.println(rectangulo);
	}

}
