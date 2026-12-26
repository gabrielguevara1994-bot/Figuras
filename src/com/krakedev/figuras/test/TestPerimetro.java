package com.krakedev.figuras.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Exagono;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestPerimetro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Graficador graficador = new Graficador();
		Cuadrado cuadrado= new Cuadrado("Triangulo","Amarillo", 20);
		Rectangulo rectangulo= new Rectangulo("Rectangulo", "Verde",20,10);
		Triangulo triangulo = new Triangulo("Triangulo", "Rosado", 10, 20);
		TrianguloRectangulo triangulorectangulo= new TrianguloRectangulo("TrianguloRectangulo","Azul",3,4);
		Figura hexagono = new Exagono("Hezagono", "Amarillo", 20);
		
	
		graficador.graficar(cuadrado);
		graficador.graficar(rectangulo);
		graficador.graficar(triangulo);
		graficador.graficar(triangulorectangulo);
		graficador.graficar(hexagono);
	}

}
