package com.example;

public class App {
	
    public static void main(String[] args) {
    	
    	/* El enum tiene un metodo que se llama values(), que permite iterar a traves de las
    	 * constantes del enum y mostrar el ordinal asociado a dicha constante el nombre de tipo
    	 * String de la propia constante */
    	
    	// Primero utilizando sentencia for mejorado
    	
    	for (Season season : Season.values()) {
    		
    		System.out.println("nombre de la constante:  " + season.name() 
    		           + ", ordinal: " + season.ordinal());
    	}
    	
    	// Segundo utilizando operaciones de agregado
    	
    }
}
