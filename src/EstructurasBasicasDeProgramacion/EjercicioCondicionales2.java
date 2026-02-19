package EstructurasBasicasDeProgramacion;

import java.util.*;

public class EjercicioCondicionales2 {

	//Hacer un programa que, dado el numero de mes, presente el nombre del mes y determine la cantidad de dias que tiene
	public static void main(String[] args) {
		
		Scanner entrada=new Scanner(System.in);
		
		int n;
		
		System.out.println("Introduza un numero de mes");
		n=entrada.nextInt();
		
		switch(n) {
		
		case 1:
			System.out.println("Escogiste Enero que tiene 31 dias");
			break;
		case 2:
			System.out.println("Escogiste Febrero que tiene 28 dias");
			break;
		case 3:
			System.out.println("Escogiste Marzo que tiene 31 dias");
			break;
		case 4:
			System.out.println("Escogiste Abril que tiene 30 dias");
			break;
		case 5:
			System.out.println("Escogiste Mayo que tiene 31 dias");
			break;
		case 6:
			System.out.println("Escogiste Junio que tiene 30 dias");
			break;
		case 7:
			System.out.println("Escogiste Julio que tiene 31 dias");
			break;
		case 8:
			System.out.println("Escogiste Agosto que tiene 31 dias");
			break;
		case 9:
			System.out.println("Escogiste Septiembre que tiene 30 dias");
			break;
		case 10:
			System.out.println("Escogiste Octubre que tiene 31 dias");
			break;
		case 11:
			System.out.println("Escogiste Noviembre que tiene 30 dias");
			break;
		case 12:
			System.out.println("Escogiste Diciembre que tiene 31 dias");
			break;
		}
		
		entrada.close();
	}
}
