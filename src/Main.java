package src;

import java.util.ArrayList;

class Libro {
    String t;
    static Libro crear(String t) { Libro l = new Libro(); l.t = t; return l; }
}

class Carpeta {
    ArrayList<Libro> lista = new ArrayList<>();
    void ver() { for (Libro l : lista) System.out.println(" - " + l.t); }
}

class Proxy {
    void bajar(boolean ok) { System.out.println(ok ? "Bajando..." : "Bloqueado"); }
}

class Viejo { void viejoMsg(String s) { System.out.println("Viejo: " + s); } }
class Adaptador { 
    Viejo v = new Viejo(); 
    void mostrar(String s) { v.viejoMsg(s); } 
}

class Decorador {
    void leer() { System.out.println("Libro + Marca de Agua"); }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS ---");

        System.out.println("BUILDER: " + Libro.crear("Java").t);
        
        System.out.print("COMPOSITE:"); 
        Carpeta c = new Carpeta(); c.lista.add(Libro.crear("Libro 1")); c.ver();
        
        System.out.print("PROXY: "); 
        new Proxy().bajar(false);
        
        System.out.print("ADAPTER: "); 
        new Adaptador().mostrar("Mensaje");
        
        System.out.print("DECORATOR: "); 
        new Decorador().leer();
    }
}
