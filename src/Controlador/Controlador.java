package Controlador;

import Modelo.ColeccionVinilos;
import Modelo.Vinilo;
import Vista.Vista;
import java.util.ArrayList;

public class Controlador {
    private Vista vista;
    private ColeccionVinilos coleccion;

    public Controlador(){
        this.vista= new Vista();
        this.coleccion= new ColeccionVinilos();
    }

    public void iniciar(){
        boolean salir = false;
        while (!salir){
            vista.mostrarMenu();
            int opcion=vista.leerOpcion();
            if (opcion==7){
                salir=true;
                vista.mostrarMensaje("Saliendo . . .");
            }else{ejecutarOpcion(opcion);}

        }
    }

    public void ejecutarOpcion(int opcion){
        switch (opcion){
            case 1 -> {agregarVinilo();}
            case 2 -> {mostrarColeccion();}
            case 3 -> {buscarPorAlbum();}
            case 4 -> {buscarPorArtista();}
            case 5 -> {mostrarCantidadVinilos();}
            case 6 -> {mostrarEspaciosDisponibles();}
        }
    }


    //monton de funciones
    private void agregarVinilo(){
        vista.mostrarMensaje("Ingrese nombre del artista:");
        String artista = vista.leerTexto();
        vista.mostrarMensaje("Ingrese nombre del album:");
        String album = vista.leerTexto();
        vista.mostrarMensaje("Ingrese año de lanzamiento:");
        String anno = vista.leerTexto();
        Vinilo nuevoVinilo = new Vinilo(album, artista, anno);
        boolean agregado = coleccion.agregarVinilo(nuevoVinilo);
        if (agregado) {
            vista.mostrarMensaje("Vinilo agregado con éxito.");
        } else {
            vista.mostrarError("La colección está llena. No se pudo agregar.");
        }
    }

    private void mostrarColeccion(){
        ArrayList<Vinilo> todos = coleccion.getTodosLosVinilos();
        if (todos.isEmpty()) {
            vista.mostrarMensaje("No hay vinilos en la colección");
        } else {
            vista.mostrarMensaje("=== Mi Colección ===");
            int cont=1;
            for (Vinilo v : todos) {
                vista.mostrarMensaje(cont + ".-" +v.toString());
                cont++;
            }
        }
    }

    private void buscarPorAlbum(){
        vista.mostrarMensaje("Ingrese el nombre del album a buscar:");
        String album = vista.leerTexto();
        Vinilo encontrado = coleccion.buscarPorAlbum(album);
        if (encontrado != null) {
            vista.mostrarMensaje("Vinilo encontrado:");
            vista.mostrarMensaje(encontrado.toString());
        } else {
            vista.mostrarMensaje("El vinilo no se encuentra en la colección.");
        }
    }

    private void buscarPorArtista(){
        vista.mostrarMensaje("Ingrese el nombre del artista a buscar:");
        String artista = vista.leerTexto();
        ArrayList<Vinilo> encontrados = coleccion.buscarPorArtista(artista);
        if (encontrados.isEmpty()) {
            vista.mostrarMensaje("No se encontraron vinilos de ese artista.");
        } else {
            vista.mostrarMensaje("Vinilos encontrados de " + artista + ":");
            int cont =1;
            for (Vinilo v : encontrados) {
                vista.mostrarMensaje(cont + ".-" +v.toString());
                cont++;
            }
        }
    }

    private void mostrarCantidadVinilos(){
        int cantidad = coleccion.getCantidadVinilos();
        vista.mostrarMensaje("Hay " + cantidad + " vinilos en la colección.");
    }

    private void mostrarEspaciosDisponibles(){
        int espacios = coleccion.getEspaciosDisponibles();
        vista.mostrarMensaje("Quedan " + espacios + " espacios disponibles.");
    }



}
