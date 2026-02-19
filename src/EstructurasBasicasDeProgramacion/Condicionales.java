package EstructurasBasicasDeProgramacion;

import java.util.*;

public class Condicionales {

	public static void main(String[] args) {
		
		Scanner entrada=new Scanner(System.in);
		
		double altura,peso;
		
		System.out.println("Introduzca su altura en metros");
		altura=entrada.nextDouble();
		
		System.out.println("Introduzca su peso en Kilogramos");
		peso=entrada.nextDouble();
		
		System.out.println(calculaIMC(altura, peso));
		
		entrada.close();
	}
	
	static String calculaIMC(double altura, double peso) {
		
		double IMC = peso/Math.pow(altura, 2);
		
		System.out.println("La persona tiene una masa = " + peso + " kilogramos y estatura = " + altura + " metros"); 
		
		if(IMC<16) return "Tienes un estado de delgadez severa";
		else if(IMC>=16 && IMC<17) return "Tienes un estado de delgadez moderada";
		else if(IMC>=17 && IMC<18.5) return "Tienes un estado de delgadez leve";
		else if(IMC>=18.5 && IMC<25) return "Tienes un estado de peso normal";
		else if(IMC>=25 && IMC<30) return "Tienes un estado de sobrepeso";
		else if(IMC>=30 && IMC<35) return "Tienes un estado de obesidad leve";
		else if(IMC>=35 && IMC<40) return "Tienes un estado de obesidad moderado";
		else if(IMC>=40) return "Tienes un estado de obesidad morbida";
		else return "Ocurrio un error al calular su IMC";
	}
}


