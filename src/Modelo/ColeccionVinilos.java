package Modelo;

import java.util.ArrayList;

public class ColeccionVinilos {
    private static final int MAX_VINILOS = 100;
    private Vinilo[] vinilos;
    private int contador;

    public ColeccionVinilos(){
        this.vinilos= new Vinilo[MAX_VINILOS];
        this.contador=0;
    }

    public boolean agregarVinilo(Vinilo vinilo) {
        if (this.contador < MAX_VINILOS) {
            this.vinilos[this.contador] = vinilo;
            this.contador++;
            return true;
        } else { return false;}
    }

    public Vinilo buscarPorAlbum(String album){
        for (int i=0; i<this.contador; i++){
            if (this.vinilos[i].getAlbum().equalsIgnoreCase(album)){
                return this.vinilos[i];
            }
        }
        return null;
    }

    public ArrayList<Vinilo> buscarPorArtista(String artista){
        ArrayList<Vinilo> encontrados = new ArrayList<>();
        for (int i = 0; i < this.contador; i++) {
            if (this.vinilos[i].getArtista().equalsIgnoreCase(artista)) {
                encontrados.add(this.vinilos[i]);
            }
        }
        return encontrados;
    }

    public ArrayList<Vinilo> getTodosLosVinilos() {
        ArrayList<Vinilo> todos = new ArrayList<>();
        for (int i = 0; i < this.contador; i++) {
            todos.add(this.vinilos[i]);
        }
        return todos;
    }

    public int getCantidadVinilos(){return this.contador;}
    public int getEspaciosDisponibles() { return MAX_VINILOS - this.contador;}

}
