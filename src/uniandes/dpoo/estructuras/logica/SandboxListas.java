package uniandes.dpoo.estructuras.logica;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre listas de enteros y de cadenas.
 *
 * Todos los métodos deben operar sobre los atributos listaEnteros y listaCadenas.
 * 
 * No pueden agregarse nuevos atributos.
 * 
 * Implemente los métodos usando operaciones sobre listas (ie., no haga cosas como construir arreglos para evitar la manipulación de listas).
 * 
 * Intente usar varias formas de recorrer las listas (while, for, for each, iteradores ... )
 */
public class SandboxListas
{
    /**
     * Una lista de enteros para realizar varias de las siguientes operaciones.
     */
    private List<Integer> listaEnteros;

    /**
     * Una lista de cadenas para realizar varias de las siguientes operaciones
     */
    private List<String> listaCadenas;

    /**
     * Crea una nueva instancia de la clase con las dos listas inicializadas pero vacías
     */
    public SandboxListas( )
    {
        listaEnteros = new ArrayList<Integer>( );
        listaCadenas = new LinkedList<String>( );
    }

    /**
     * Retorna una copia de la lista de enteros, es decir una nueva lista del mismo tamaño que contiene copias de los valores de la lista original
     * @return Una copia de la lista de enteros
     */
    public List<Integer> getCopiaEnteros( ) //Ok 
    {
    	List<Integer> nueva = new ArrayList<Integer>();
    	Iterator<Integer> iterador = this.listaEnteros.iterator();
    	while (iterador.hasNext())
    	{
    		int numero = iterador.next();
    		nueva.add(numero);
    	}
        return nueva;
    }

    /**
     * Retorna una copia de la lista de cadenas, es decir una nueva lista del mismo tamaño que contiene copias de los valores de la lista original
     * @return Una copia de la lista de cadenas
     */
    public List<String> getCopiaCadenas( ) //Ok 
    {
    	List<String> nueva = new LinkedList<String>();
    	Iterator<String> iterador = this.listaCadenas.iterator();
    	while (iterador.hasNext())
    	{
    		String cadena = iterador.next();
    		nueva.add(cadena);
    	}
        return nueva;
    }

    /**
     * Retorna un arreglo con los valores de la lista de enteros, es decir un arreglo del mismo tamaño que contiene copias de los valores de la lista
     * @return Una arreglo de enteros
     */
    public int[] getEnterosComoArreglo( )//Ok
    {
    	int tamaño = this.listaEnteros.size();
    	int[] nueva = new int[tamaño];
    	
    	for(int i = 0; i <tamaño; i++) {
    		nueva[i] = this.listaEnteros.get(i);
    	}
    	
        return nueva;
    }

    /**
     * Retorna la cantidad de valores en la lista de enteros
     * @return
     */
    public int getCantidadEnteros( )//Ok
    {
        return this.listaEnteros.size();
    }

    /**
     * Retorna la cantidad de valores en la lista de cadenas
     * @return
     */
    public int getCantidadCadenas( ) //Ok
    {
        return this.listaCadenas.size();
    }

    /**
     * Agrega un nuevo valor al final de la lista de enteros. Es decir que este método siempre debería aumentar en 1 el tamaño de la lista.
     * 
     * @param entero El valor que se va a agregar.
     */
    public void agregarEntero( int entero )//Ok
    {
    	this.listaEnteros.add(entero);
    }

    /**
     * Agrega un nuevo valor al final de la lista de cadenas. Es decir que este método siempre debería aumentar en 1 la capacidad de la lista.
     * 
     * @param cadena La cadena que se va a agregar.
     */
    public void agregarCadena( String cadena )//Ok
    {
    	this.listaCadenas.add(cadena);
    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro de la lista de enteros
     * @param valor El valor que se va eliminar
     */
    public void eliminarEntero( int valor )
    {
    	Iterator<Integer> iterador = this.listaEnteros.iterator();
        
        while(iterador.hasNext()) {
            int elemento = iterador.next();
            if(elemento == valor) {
                iterador.remove();
            }
        }
    }

    /**
     * Elimina todas las apariciones de un determinado valor dentro de la lista de cadenas
     * @param cadena La cadena que se va eliminar
     */
    public void eliminarCadena( String cadena )
    {
    	Iterator<String> iterador = this.listaCadenas.iterator();
        
        while(iterador.hasNext()) {
        	String elemento = iterador.next();
            if(elemento.equalsIgnoreCase(cadena)) {
                iterador.remove();
            }
        }
    }

    /**
     * Inserta un nuevo entero en la lista de enteros
     * 
     * @param entero El nuevo valor que debe agregarse
     * @param posicion La posición donde debe quedar el nuevo valor en la lista aumentada. Si la posición es menor a 0, se inserta el valor en la primera posición. Si la
     *        posición es mayor que el tamaño de la lista, se inserta el valor en la última posición.
     */
    public void insertarEntero( int entero, int posicion )
    {
    	int tamaño = this.listaEnteros.size();
    	
    	if(posicion < 0) {
            posicion = 0;
        }
        if(posicion > tamaño) {
            posicion = tamaño;
        }
        
        this.listaEnteros.add(posicion, entero);
    }

    /**
     * Elimina un valor de la lista de enteros dada su posición.
     * @param posicion La posición donde está el elemento que debe ser eliminado. Si el parámetro posicion no corresponde a ninguna posición de la lista de enteros, el método
     *        no debe hacer nada.
     */
    public void eliminarEnteroPorPosicion( int posicion )
    {
        if(posicion >= 0 && posicion < this.listaEnteros.size()) {
            this.listaEnteros.remove(posicion);
        }
    }

    /**
     * Reinicia la lista de enteros con los valores contenidos en el parámetro 'valores', pero truncados.
     * 
     * Es decir que si el valor fuera 3.67, en la nueva lista debería quedar el entero 3.
     * @param valores Un arreglo de valores decimales.
     */
    public void reiniciarArregloEnteros( double[] valores )
    {
    	this.listaEnteros.clear();
    	int tamaño = valores.length; 
    	for(int i = 0; i < tamaño; i++) {
    		this.listaEnteros.add((int)(valores[i]));
    	}
    }

    /**
     * Reinicia la lista de cadenas con las representaciones como Strings de los objetos contenidos en la lista del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Una lista de objetos
     */
    public void reiniciarArregloCadenas( List<Object> objetos )
    {
    	this.listaCadenas.clear();
    	int tamaño = objetos.size(); 
    	for(int i = 0; i < tamaño; i++) {
    		this.listaCadenas.add(objetos.get(i).toString());
    	}
    }

    /**
     * Modifica la lista de enteros para que todos los valores sean positivos.
     * 
     * Es decir que si en una posición había un valor negativo, después de ejecutar el método debe quedar el mismo valor muliplicado por -1.
     */
    public void volverPositivos( )
    {
    	for(int i = 0; i < this.listaEnteros.size(); i++) {
            int valor = this.listaEnteros.get(i);
            if(valor < 0) {
                this.listaEnteros.set(i, valor * (-1));
            }
    	}
    }

    /**
     * Modifica la lista de enteros para que todos los valores queden organizados de MAYOR a MENOR.
     */
    public void organizarEnteros( )
    {
        int tamaño = this.listaEnteros.size();
        
        for(int i = 0; i < tamaño - 1; i++) {
            for(int j = 0; j < tamaño - 1 - i; j++) {
                if(this.listaEnteros.get(j) < this.listaEnteros.get(j+1)) {  // ← Cambio aquí
                    int temporal = listaEnteros.get(j);
                    this.listaEnteros.set(j, this.listaEnteros.get(j+1));
                    this.listaEnteros.set(j+1, temporal);
                }
            }
        }
      
    }

    /**
     * Modifica la lista de cadenas para que todos los valores queden organizados lexicográficamente.
     */
    public void organizarCadenas( )
    {
    	int tamaño = this.listaCadenas.size();
    	
    	for(int i = 0; i < tamaño - 1; i++) {
    		
    	
            for(int j = 0; j < tamaño - 1 - i; j++) {
            	if(this.listaCadenas.get(j).compareToIgnoreCase(this.listaCadenas.get(j + 1)) > 0) {
            		String temporal = listaCadenas.get(j);
            		this.listaCadenas.set(j,this.listaCadenas.get(j+1));
            		this.listaCadenas.set(j+1,temporal);
            	}
            	
            }
    	}
    }

    /**
     * Cuenta cuántas veces aparece el valor recibido por parámetro en la lista de enteros
     * @param valor El valor buscado
     * @return La cantidad de veces que aparece el valor
     */
    public int contarApariciones( int valor )
    {
        int contador = 0;
        
        for(Integer elemento : this.listaEnteros) {
            if(elemento == valor) {
                contador++;
            }
        }
        
        return contador;
    }

    /**
     * Cuenta cuántas veces aparece la cadena recibida por parámetro en la lista de cadenas.
     * 
     * La búsqueda no debe diferenciar entre mayúsculas y minúsculas.
     * @param cadena La cadena buscada
     * @return La cantidad de veces que aparece la cadena
     */
    public int contarApariciones( String cadena )
    {
        int contador = 0;
        
        for(String elemento : this.listaCadenas) {
            if(elemento != null && elemento.equalsIgnoreCase(cadena)) {
                contador++;
            }
        }
        
        return contador;
    }

    /**
     * Cuenta cuántos valores dentro de la lista de enteros están repetidos.
     * @return La cantidad de enteos diferentes que aparecen más de una vez
     */
    public int contarEnterosRepetidos( )
    {
    	int repetidos = 0;
    	List<Integer> Lrepetidos = new ArrayList<Integer>();
        List<Integer> unicos = new ArrayList<Integer>();
        
        for(int numero: this.listaEnteros) {
        	if(!unicos.contains(numero)) {
        		unicos.add(numero);
        	}
        	else if (!Lrepetidos.contains(numero)){
        		Lrepetidos.add(numero);
        		repetidos++;
        	}
        }
        return repetidos;
    }

    /**
     * Compara la lista de enteros con un arreglo de enteros y verifica si contienen los mismos elementos exactamente en el mismo orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los elementos son los mismos y en el mismo orden y false de lo contrario
     */
    public boolean compararArregloEnteros( int[] otroArreglo )
    {
    	boolean iguales = true;
    	int tamañoOtro = otroArreglo.length;
    	int tamaño = this.listaEnteros.size();
    	
    	if (tamañoOtro != tamaño) {
    		iguales = false;
    	}
    	else {
    		for( int i = 0; i < tamaño; i++) { 
    			if(otroArreglo[i] != this.listaEnteros.get(i)) {
    				iguales = false;
    			}
   
    		}
    	}
    	
        return iguales;
    }

    /**
     * Cambia los elementos de la lista de enteros por una nueva serie de valores generada de forma aleatoria.
     * 
     * Para generar los valores se debe partir de una distribución uniforme usando Math.random().
     * 
     * Los números en la lista deben quedar entre el valor mínimo y el máximo.
     * @param cantidad La cantidad de elementos que debe haber en la lista
     * @param minimo El valor mínimo para los números generados
     * @param maximo El valor máximo para los números generados
     */
    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
    	this.listaEnteros.clear();
    	for(int i = 0; i < cantidad; i++) {
    		this.listaEnteros.add( (int) (Math.random()*(maximo-minimo + 1) + minimo)  );
    	}
    }

}
