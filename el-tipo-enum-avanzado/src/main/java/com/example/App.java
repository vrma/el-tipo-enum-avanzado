package com.example;

public class App {

    public static void main(String[] args) {
    	
    	// Frecuencia de visitantes al Zoo en SPRING
    	System.out.println("Frecuencia de visitantes al Zoo en Primavera");
    	Season.SPRING.printExpectedVisitors();
    	
    	
    	System.out.println("Frecuencia de visitantes al Zoo en Verano");
    	Season.SUMMER.printExpectedVisitors();
    
    	// Horario de visitas al Zoo en Verano
    	System.out.println("El horario de visitas al Zoo en Verano es: " + 
    			Season.SUMMER.getHours());
    	
    	
    }
}
