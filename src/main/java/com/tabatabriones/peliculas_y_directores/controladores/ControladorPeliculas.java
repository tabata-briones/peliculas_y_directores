package com.tabatabriones.peliculas_y_directores.controladores;
import java.util.HashMap;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class ControladorPeliculas{

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
	listaPeliculas.put("Winnie the Pooh", "Don Hall");
	listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
	listaPeliculas.put("Tarzán", "Kevin Lima");
	listaPeliculas.put("Mulán", "Barry Cook");
	listaPeliculas.put("Oliver", "Kevin Lima");
	listaPeliculas.put("Big Hero 6", "Don Hall");
    }


@GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        return "Peliculas disponibles" + listaPeliculas.toString();
    }
    
    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable ("nombre") String nombre) {

        if (listaPeliculas.containsKey(nombre)){
            return "Pelicula:" + " " + nombre + " " + "Director:" + " " + listaPeliculas.get(nombre);
        }else{
            return "La película no se encuentra en nuestra lista.";
        }
    }
    
    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable("nombre") String director){

        StringBuilder resultado = new StringBuilder("Películas dirigidas por " + director + ": ");
        boolean encontrada = false;

        for (String pelicula : listaPeliculas.keySet()) {
            if (listaPeliculas.get(pelicula).equalsIgnoreCase(director)) {
                resultado.append(pelicula).append(", ");
                encontrada = true;
            }
        }

        if (!encontrada) {
            return "No contamos con películas con ese director en nuestra lista.";
        }
    
    return resultado.substring(0, resultado.length() - 2);
    }
}