import java.util.Scanner;

public class Vista {

    private Scanner scan= new Scanner(System.in);

    public void mostrarMenú(){
        System.out.println("======Menú======");
        System.out.println("1. Agregar vinilo");
        System.out.println("2. Ver colección");
        System.out.println("3. Buscar por album");
        System.out.println("4. Buscar por artista");
        System.out.println("5. Ver cantidad de vinilos");
        System.out.println("6. Ver cantidad de espacios disponibles");
        System.out.println("7. Salir");
    }

    public int leerOpcion(){
        int opcion;
        do{
            try {
                opcion = scan.nextInt();
                scan.nextLine();
                if (!( opcion >1 && opcion<7)){System.out.println("Ingrese un valor entre 1 y 7");}
            } catch (Exception e){
                System.err.println("Error. Ingrese un número válido");
                opcion=0;
            }
        } while (!( opcion >1 && opcion<7));
        return opcion;
    }

    public void ejecutarOpcion(int opcion){
        switch (opcion){
            case 1 -> {/*agregarVinilo();*/}
            case 2 -> {/*mostrarColeccion;*/}
            case 3 -> {/*buscarPorAlbum();*/}
            case 4 -> {/*buscarPorArtista();*/}
            case 5 -> {/*mostrarCantidadVinilos();*/}
            case 6 -> {/*mostrarEspaciosDisponibles();*/}
            case 7 -> System.out.println("Saliendo . . .");
        }
    }



}
