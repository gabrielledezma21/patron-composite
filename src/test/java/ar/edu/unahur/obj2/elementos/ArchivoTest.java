package ar.edu.unahur.obj2.elementos;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ArchivoTest {

    private Archivo archivo;

    @Test
    public void testGetNombre() {
        String nombreEsperado = "archivo1";
        archivo = new Archivo(nombreEsperado);
        assertEquals(nombreEsperado, archivo.getNombre());
    }

    @Test
    public void testMostrarUltimo() {
        archivo = new Archivo("archivo1");
        Integer identacion = 0;
        Boolean esUltimo = Boolean.TRUE;

        String valorEsperado = " ".repeat(identacion) + (esUltimo ? "└" : "├") + " " + archivo.getNombre() + System.lineSeparator(); // "└ archivo1"
        String valorObtenido = capturarElTextoDelSystemOut(archivo, identacion, esUltimo);

        assertEquals(valorEsperado, valorObtenido);
    }

    @Test
    public void testMostrarCualquierElementoQueNoSeaElUltimo() {
        archivo = new Archivo("archivo2");
        Integer identacion = 3;
        Boolean esUltimo = Boolean.FALSE;

        String valorEsperado = " ".repeat(identacion) + (esUltimo ? "└" : "├") + " " + archivo.getNombre() + System.lineSeparator(); // "   ├ archivo2"
        String valorObtenido = capturarElTextoDelSystemOut(archivo, identacion, esUltimo);

        assertEquals(valorEsperado, valorObtenido);
    }

    private String capturarElTextoDelSystemOut(Archivo archivo, Integer identacion, Boolean esUltimo) {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        archivo.mostrar(identacion, esUltimo);
        System.setOut(originalOut);
        String output = outContent.toString();
        return output;
    }

    
}
