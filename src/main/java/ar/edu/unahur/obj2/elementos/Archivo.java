package ar.edu.unahur.obj2.elementos;

public class Archivo implements IElemento {

    private String nombre;

    public Archivo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    private String textoAMostrar(Integer identacion, String tipo){
        return " ".repeat(identacion) + tipo + " " + nombre;
    }

    @Override
    public void mostrar(Integer identacion, Boolean esUltimo) {
        System.out.println(textoAMostrar(identacion, esUltimo ? "└" : "├"));
    }

}
