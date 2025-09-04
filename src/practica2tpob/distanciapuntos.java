package practica2tpob;

import java.util.Scanner;

public class distanciapuntos {
	
	
	
	public static void main (String[] args ) {
		
		double x1,x2,y1,y2,x3,y3;
		double AB,BC,CA;
		Scanner sc = new Scanner(System.in);
		System.out.println ("lado a");
		System.out.println("x1");
		x1 = sc.nextDouble();
		System.out.println("y1 ");
		x2 = sc.nextDouble();
		System.out.println("x2");
		y1 = sc.nextDouble();
		System.out.println("y2");
		y2 = sc.nextDouble();
		System.out.println("x3");
		x3 = sc.nextDouble();
		System.out.println("y3");
		y3 = sc.nextDouble();
		
		AB=Math.sqrt(Math.pow((x2)-(x1),2)+ Math.pow((y2)-(y1),2));
		BC=Math.sqrt(Math.pow((x3)-(x1),2)+ Math.pow((y2)-(y1),2));
		CA=Math.sqrt(Math.pow((x1)-(x3),2)+ Math.pow((y1)-(y3),2));
		
		System.out.println("lado a =" + AB);
		System.out.println("lado a =" + BC);
		System.out.println("lado a =" + CA);
		
		if(AB == BC && BC == CA && CA == AB ) {
			System.out.println("Tu triangulo es equilatero");
		}
		if(AB == BC || BC == CA || CA  == AB ) {
			System.out.println("tu triangulo es isocles");
			
		}
		else {
			System.out.println("tu triangulo es escaleno ");
		}
		
		
	}

}
