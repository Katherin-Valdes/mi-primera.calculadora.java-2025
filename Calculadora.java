import java.util.Scanner;  

 

public class Calculadora {  

 

    public static void main(String[] args){  

 

        Scanner entrada = new Scanner(System.in);  

        double numero1, numero2;   

 

        System.out.println("Por favor dame el primer numero: ");  

        numero1 = entrada.nextDouble();   

        entrada.nextLine();  

 

        System.out.println("Por favor dame el segundo numero: ");  

        numero2 = entrada.nextDouble();   

        entrada.nextLine();  

 

        double suma, resta, multiplicacion, modulo, division;  

 

        suma = sumar(numero1, numero2);  

        resta = restar(numero1, numero2);  

        multiplicacion = multiplicar(numero1, numero2);  

        modulo = modular(numero1, numero2);  

        division = dividir(numero1,numero2);  

 

        System.out.println("El resultado de la suma es: " + suma);  

        System.out.println("El resultado de la resta es: " + resta);  

        System.out.println("El resultado de la multiplicacion es: " + multiplicacion);  

        System.out.println("El resultado del modulo es: " + modulo);  

        System.out.println("El resultado de la division es: " + division);  

 

    } 

    public static double sumar(double a, double b) { 

        double suma = a + b; 

        return suma; // si esto no entrega nada 

    } 

    public static double restar(double a, double b) { 

        double resta = a - b; 

        return resta; // tambien se puede hacer return a-b 

    } 

    public static double multiplicar(double a, double b) { 

        return a * b; 

    } 

    public static double modular(double a, double b) { 

        return a % b; 

    } 

    public static double dividir(double a, double b) { 

        return a / b; 

    } 

} 