package uniandes.dpoo.estructuras.logica;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre mapas.
 *
 * Todos los métodos deben operar sobre el atributo mapaCadenas que se declara como un Map.
 * 
 * En este mapa, las llaves serán cadenas y los valores serán también cadenas. La relación entre los dos será que cada llave será igual a la cadena del valor, pero invertida.
 * 
 * El objetivo de usar el tipo Map es que sólo puedan usarse métodos de esa interfaz y no métodos adicionales provistos por la implementación concreta (HashMap).
 * 
 * No pueden agregarse nuevos atributos.
 */
public class SandboxMapas
{
    /**
     * Un mapa de cadenas para realizar varias de las siguientes operaciones.
     * 
     * Las llaves del mapa son cadenas, así como los valores.
     * 
     * Las llaves corresponden a invertir la cadena que aparece asociada a cada llave.
     */
    private Map<String, String> mapaCadenas;

    /**
     * Crea una nueva instancia de la clase con las dos listas inicializadas pero vacías
     */
    public SandboxMapas( )
    {
        mapaCadenas = new HashMap<String, String>( );
    }

    /**
     * Retorna una lista con las cadenas del mapa (los valores) ordenadas lexicográficamente
     * @return Una lista ordenada con las cadenas que conforman los valores del mapa
     */
    public List<String> getValoresComoLista( )
    {
    	List<String> lista = new ArrayList<String>();
    	for(HashMap.Entry<String,String> pareja: mapaCadenas.entrySet()) {
    		String valor = pareja.getValue();
    		lista.add(valor);
    		
    	}
    	Collections.sort(lista);
    	return lista;
    }

    /**
     * Retorna una lista con las llaves del mapa ordenadas lexicográficamente de mayor a menor
     * @return Una lista ordenada con las cadenas que conforman las llaves del mapa
     */
    public List<String> getLlavesComoListaInvertida( )
    {
    	List<String> lista = new ArrayList<String>();
    	for(HashMap.Entry<String,String> pareja: mapaCadenas.entrySet()) {
    		String llave = pareja.getKey();
    		lista.add(llave);
    		
    	}
    	Collections.sort(lista, Collections.reverseOrder());

    	return lista;
    }

    /**
     * Retorna la cadena que sea lexicográficamente menor dentro de las llaves del mapa .
     * 
     * Si el mapa está vacío, debe retornar null.
     * @return
     */
    public String getPrimera( )
    {
        if (mapaCadenas.isEmpty()) {
            return null;
        }
        String menor = null;
        for (String llave : mapaCadenas.keySet()) {
            if (menor == null || llave.compareTo(menor) < 0) {
                menor = llave;
            }
        }
        return menor;
    }
    

    /**
     * Retorna la cadena que sea lexicográficamente mayor dentro de los valores del mapa
     * 
     * Si el conjunto está vacío, debe retornar null.
     * @return
     */
    public String getUltima( )
    {
    	 if (mapaCadenas.isEmpty()) {
             return null;
         }
         String mayor = null;
         for (String valor : mapaCadenas.values()) {
             if (mayor == null || valor.compareTo(mayor) > 0) {
                 mayor = valor;
             }
         }
         return mayor;
    }

    /**
     * Retorna una colección con las llaves del mapa, convertidas a mayúsculas.
     * 
     * El orden de las llaves retornadas no importa.
     * @return Una lista de cadenas donde todas las cadenas están en mayúsculas
     */
    public Collection<String> getLlaves( )
    {
    	Collection<String> colectLlaves = new ArrayList<>();
    	
    	for(HashMap.Entry<String,String> pareja: mapaCadenas.entrySet()) {
    		String llave = pareja.getKey();
    		colectLlaves.add(llave.toUpperCase());
    		
    	
    		
        
    	}
    	return colectLlaves;
    }

    /**
     * Retorna la cantidad de *valores* diferentes en el mapa
     * @return
     */
    public int getCantidadCadenasDiferentes( )
    {
    	List<String> lista = new ArrayList<String>();
    	if (mapaCadenas.isEmpty()) {
            return 0;
        }
    	for (String valor : mapaCadenas.values()) {
    		if(!lista.contains(valor)) {
    			lista.add(valor);
    		}
    	}
    	
    	
        return lista.size();
    }

    /**
     * Agrega un nuevo valor al mapa de cadenas: el valor será el recibido por parámetro, y la llave será la cadena invertida
     * 
     * Este método podría o no aumentar el tamaño del mapa, dependiendo de si ya existía la cadena en el mapa
     * 
     * @param cadena La cadena que se va a agregar al mapa
     */
    public void agregarCadena( String cadena )
    {
    	String invertido = new StringBuilder(cadena).reverse().toString();
    	if(!mapaCadenas.containsKey(invertido)) {
    		mapaCadenas.put(invertido, cadena);
    	}
    }

    /**
     * Elimina una cadena del mapa, dada la llave
     * @param cadena La llave para identificar el valor que se debe eliminar
     */
    public void eliminarCadenaConLLave( String llave )
    {
    	mapaCadenas.remove(llave);
    }

    /**
     * Elimina una cadena del mapa, dado el valor
     * @param cadena El valor que se debe eliminar
     */
    public void eliminarCadenaConValor( String valor )
    {
    	mapaCadenas.values().removeIf(v -> v.equals(valor));


    }

    /**
     * Reinicia el mapa de cadenas con las representaciones como Strings de los objetos contenidos en la lista del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Una lista de objetos
     */
    public void reiniciarMapaCadenas( List<Object> objetos )
    {
    	Map<String, String> aux = new HashMap<String, String>( );
    	for (int i=0;i<objetos.size();i++) {
    		String ob = objetos.get(i).toString();
    		aux.put(ob, ob);
    	}
    	
    	mapaCadenas = aux;
    }

    /**
     * Modifica el mapa de cadenas reemplazando las llaves para que ahora todas estén en mayúsculas pero sigan conservando las mismas cadenas asociadas.
     */
    public void volverMayusculas( )
    {
    	Map<String, String> aux = new HashMap<String, String>( );
    	for(HashMap.Entry<String,String> pareja: mapaCadenas.entrySet()) {
    		String llaveVieja = pareja.getKey();
    		String llaveNueva = llaveVieja.toUpperCase();
    		String valor = pareja.getValue();
    		aux.put(llaveNueva, valor);
    		
    	}
    	mapaCadenas = aux;
    }

    /**
     * Verifica si todos los elementos en el arreglo de cadenas del parámetro hacen parte del mapa de cadenas (de los valores)
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si todos los elementos del arreglo están dentro de los valores del mapa
     */
    public boolean compararValores( String[] otroArreglo )
    {
    	for(int i=0;i< otroArreglo.length;i++) {
    		if(!mapaCadenas.values().contains(otroArreglo[i])) {
        			return false;
        		}
        	}
    	
    
    	return true;
    }
}
