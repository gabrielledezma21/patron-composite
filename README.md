# Patrón Composite — Sistema de archivos

Ejercicio de **Patrones de Diseño** que implementa el patrón estructural **Composite** para representar archivos y carpetas como una estructura jerárquica.

## Objetivo

Permitir que objetos individuales y grupos de objetos sean tratados de manera uniforme.

En este dominio, tanto un `Archivo` como una `Carpeta` cumplen el contrato `IElemento`. A su vez, una carpeta puede contener otros elementos, incluyendo otras carpetas, formando una estructura de árbol.

## Patrón aplicado: Composite

**Composite** permite construir estructuras jerárquicas de objetos y trabajar de la misma forma con elementos simples y elementos compuestos.

### Participantes

- `IElemento`: componente común.
- `Archivo`: elemento hoja que no contiene otros elementos.
- `Carpeta`: elemento compuesto que administra una colección de `IElemento`.

## Diagrama UML del dominio

```mermaid
classDiagram
    class IElemento {
        <<interface>>
        +getNombre() String
        +mostrar(Integer identacion, Boolean esUltimo) void
    }

    class Archivo {
        -String nombre
        +Archivo(String nombre)
        +getNombre() String
        +mostrar(Integer identacion, Boolean esUltimo) void
    }

    class Carpeta {
        -List~IElemento~ elementos
        -String nombre
        +Carpeta(String nombre)
        +agregarElemento(IElemento elemento) void
        +clear() void
        +getElementos() List~IElemento~
        +getNombre() String
        +ultimoElemento() IElemento
        +mostrar(Integer identacion, Boolean esUltimo) void
    }

    IElemento <|.. Archivo : implementa
    IElemento <|.. Carpeta : implementa
    Carpeta o-- "0..*" IElemento : contiene
```

## Funcionamiento

1. Los archivos y carpetas se manejan mediante la interfaz `IElemento`.
2. Una `Carpeta` mantiene una colección de elementos.
3. Es posible agregar archivos u otras carpetas mediante `agregarElemento`.
4. `mostrar` recorre recursivamente la estructura y representa visualmente la jerarquía.

Esto permite construir árboles de cualquier profundidad sin que el código cliente tenga que diferenciar entre hojas y composiciones para recorrerlos.

## Estructura principal

```text
src/
├── main/java/ar/edu/unahur/obj2/elementos/
│   ├── IElemento.java
│   ├── Archivo.java
│   └── Carpeta.java
└── test/java/ar/edu/unahur/obj2/elementos/
    ├── ArchivoTest.java
    └── CarpetaTest.java
```

## Ejecutar las pruebas

Desde la raíz del proyecto:

```bash
mvn test
```

## Conceptos practicados

- Patrón Composite.
- Estructuras de árbol.
- Composición recursiva.
- Tratamiento uniforme de objetos simples y compuestos.
- Programación contra interfaces.
- Pruebas unitarias con JUnit.
