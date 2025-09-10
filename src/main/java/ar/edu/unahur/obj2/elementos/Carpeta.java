package ar.edu.unahur.obj2.elementos;

import java.util.ArrayList;
import java.util.List;

public class Carpeta implements IElemento {

    private List<IElemento> elementos = new ArrayList<>();
    private String nombre;

    public Carpeta(String nombre) {
        this.nombre = nombre;
    }

    public Carpeta(String nombre, List<IElemento> elementos) {
        this.nombre = nombre;
        this.elementos = elementos;
    }

    public void agregarElemento(IElemento elemento) {
        this.elementos.add(elemento);
    }

    public void clear() {
        elementos.clear();
    }

    public List<IElemento> getElementos() {
        return elementos;
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }

    public IElemento ultimoElemento() {
        return elementos.get(elementos.size() - 1);
    }

    private String textoAMostrar(Integer identacion, String tipo){
        return " ".repeat(identacion) + tipo + " " + nombre;
    }

    @Override
    public void mostrar(Integer identacion, Boolean esUltimo) {
        System.out.println(textoAMostrar(identacion, esUltimo ? "└" : "├"));
        elementos.forEach(e -> e.mostrar(identacion + 3, e == ultimoElemento()));
    }

}
