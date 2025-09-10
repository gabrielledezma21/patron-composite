package ar.edu.unahur.obj2.elementos;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CarpetaTest {

    private Carpeta carpeta;
    private Archivo archivo;

    @Test
    public void testGetNombre() {
        String nombreEsperado = "carpeta";
        carpeta = new Carpeta(nombreEsperado);
        assertEquals(nombreEsperado, carpeta.getNombre());
    }

    @Test
    public void testAgregarArchivo() {
        carpeta = new Carpeta("carpeta con archivo");
        archivo = new Archivo("archivo");

        carpeta.agregarElemento(archivo);

        List<IElemento> valorEsperado = List.of(archivo);

        assertEquals(valorEsperado, carpeta.getElementos());
    }

    @Test
    public void testAgregarCarpeta() {
        carpeta = new Carpeta("carpeta con subcarpeta");
        IElemento subcarpeta = new Carpeta("subcarpeta");

        carpeta.agregarElemento(subcarpeta);

        List<IElemento> valorEsperado = List.of(subcarpeta);

        assertEquals(valorEsperado, carpeta.getElementos());
    }

    @Test
    public void testAgregarListaDeElementos() {

        Carpeta subcarpeta = new Carpeta("subcarpeta");
        archivo = new Archivo("archivo");
        subcarpeta.agregarElemento(archivo);

        IElemento otroArchivo = new Archivo("otro archivo");

        List<IElemento> elementos = List.of(subcarpeta, otroArchivo);
        carpeta = new Carpeta("carpeta con varios IElementos", elementos);

        List<IElemento> valorEsperado = List.of(subcarpeta, otroArchivo);
        assertEquals(valorEsperado, carpeta.getElementos());
    }

    @Test
    public void testUltimoElemento() {

        Carpeta subcarpeta = new Carpeta("subcarpeta");
        IElemento otroArchivo = new Archivo("otro archivo");
        Archivo archive = new Archivo("archivo");

        List<IElemento> elementos = List.of(subcarpeta, otroArchivo, archive);

        carpeta = new Carpeta("carpeta con varios IElementos", elementos);

        assertEquals(archive, carpeta.ultimoElemento());
    }

    @Test
    public void testBorrarContenido() {

        Carpeta subcarpeta = new Carpeta("subcarpeta");
        archivo = new Archivo("archivo");

        carpeta = new Carpeta("carpeta con contenido que sera borrado");
        carpeta.agregarElemento(subcarpeta);
        carpeta.agregarElemento(archivo);

        carpeta.clear();

        List<IElemento> valorEsperado = List.of();

        assertEquals(valorEsperado, carpeta.getElementos());
    }

    @Test
    public void testMostrarUltimaCarpetaVacia() {
        carpeta = new Carpeta("carpeta1");
        Integer identacion = 0;
        Boolean esUltimo = Boolean.TRUE;

        String valorEsperado = " ".repeat(identacion) + (esUltimo ? "└" : "├") + " " + carpeta.getNombre() + System.lineSeparator(); // "└ carpeta1"
        String valorObtenido = capturarElTextoDelSystemOut(carpeta, identacion, esUltimo);

        assertEquals(valorEsperado, valorObtenido);
    }

    @Test
    public void testMostrarCualquierCarpetaVaciaQueNoSeaLaUltima() {
        carpeta = new Carpeta("carpeta");
        Integer identacion = 3;
        Boolean esUltimo = Boolean.FALSE;

        String valorEsperado = " ".repeat(identacion) + (esUltimo ? "└" : "├") + " " + carpeta.getNombre() + System.lineSeparator(); // "   ├ carpeta"
        String valorObtenido = capturarElTextoDelSystemOut(carpeta, identacion, esUltimo);

        assertEquals(valorEsperado, valorObtenido);
    }

    private String capturarElTextoDelSystemOut(Carpeta carpeta, Integer identacion, Boolean esUltimo) {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        carpeta.mostrar(identacion, esUltimo);
        System.setOut(originalOut);
        String output = outContent.toString();
        return output;
    }

    @Test
    public void testMostrarCarpetaConContenido() {
        carpeta = new Carpeta("carpeta1");
        archivo = new Archivo("archivo1");
        Carpeta subcarpeta = new Carpeta("subcarpeta");
        carpeta.agregarElemento(archivo);
        carpeta.agregarElemento(subcarpeta);

        Integer identacion = 0;
        Boolean esUltimo = Boolean.TRUE;

        String salto = System.lineSeparator();
        String valorEsperado =
            "└ carpeta1" + salto +
            "   ├ archivo1" + salto +
            "   └ subcarpeta";

        String valorObtenido = capturarElTextoDelSystemOut(carpeta, identacion, esUltimo).trim();

        assertEquals(valorEsperado, valorObtenido);
    }


}
