package com.krakedev.figuras.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;

public class TestGraficar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Graficador graficador = new Graficador();
		
		
		Cuadrado cuadrado= new Cuadrado("Cuadrado","Amarillo");
		Triangulo triangulo = new Triangulo("Triangulo","Rojo");
		Rectangulo rectangulo= new Rectangulo("Rectangulo", "Verde");
		
	
		graficador.graficar(cuadrado);
		graficador.graficar(triangulo);
		graficador.graficar(rectangulo);
	}

}
