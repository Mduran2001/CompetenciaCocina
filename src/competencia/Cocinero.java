package competencia;

import static competencia.TipoCocinero.Novato;
import java.util.Random;

public class Cocinero {

    String nombre;
    int edad;
    TipoCocinero tipo;
    int puntos[][];

//Constructor
    public Cocinero(String nombre, int edad, TipoCocinero tipo) {
        this.nombre = nombre;
        this.edad = edad;
        this.tipo = tipo;
        this.puntos = new int[3][3];
        generarPuntos();
    }
//En este metodo se llenan las matrices con Random 
    //Importante
    //Siempre que se use Random se tiene que poner esto import (  java.util.Random;  ) para que Random pueda usarse

    private void generarPuntos() {
        Random random = new Random();
        for (int i = 0; i < this.puntos.length; i++) {
            for (int j = 0; j < this.puntos.length; j++) {
                this.puntos[i][j] = random.nextInt(1, 11);
            }
        }
    }
//En este metodo recore la matriz antes rellenada con Random y la muestra en consola con System.out.println();

    public void mostrarPuntos() {
        for (int i = 0; i < this.puntos.length; i++) {
            for (int j = 0; j < this.puntos.length; j++) {
                System.out.print("[" + this.puntos[i][j] + "]");
            }
            System.out.println();
        }
    }
//En este metodo se suman todos los datos de la matriz que se muestra anteriromente 
    //Importante
    //Cada que se edite un dato de los Cocineros la matriz cambia por lo que puede dar sumas diferentes

    public int getPuntosTotales() {
        int sumaPuntos = 0;
        for (int i = 0; i < this.puntos.length; i++) {
            for (int j = 0; j < this.puntos.length; j++) {
                sumaPuntos += this.puntos[i][j];
            }
        }
        return sumaPuntos;
    }

    public double getBono() {
        switch (tipo) {
            case Novato:
                return 1.0;
            case Amateur:
                return 1.2;
            case Profesional:
                return 1.3;
            case Experto:
                return 1.5;
            default:
                return 0;
        }
    }

    //En este metodo se multiplican la suma de la matriz y los bonos que aparecen en el (switch)
    //que se encuentra en la linea (54)
    public double getPuntosFinales() {
        return getPuntosTotales() * getBono();
    }
//Getter and Setter

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public TipoCocinero getTipo() {
        return tipo;
    }

    public void setTipo(TipoCocinero tipo) {
        this.tipo = tipo;
    }

    public int[][] getPuntos() {
        return puntos;
    }

    public void setPuntos(int[][] puntos) {
        this.puntos = puntos;
    }

}
