public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();

        Melodia m1 = new Melodia("Amor Eterno", "Juan Gabriel", 1984, "Rancheras", "Rocío Dúrcal", 50.0, "mp3");
        Melodia m2 = new Melodia("No tengo dinero", "Juan Gabriel", 1971, "Pop", "Juan Gabriel", 30.0, "ogg");
        Melodia m3 = new Melodia("Bohemian Rhapsody", "Freddie Mercury", 1975, "Rock", "Queen", 60.0, "mp3");
        Melodia m4 = new Melodia("Amor Eterno", "Juan Gabriel", 1984, "Rancheras", "Jorge Sanchez", 50.0, "mp3");
        catalogo.agregarMelodia(m1);
        catalogo.agregarMelodia(m2);
        catalogo.agregarMelodia(m3);
        catalogo.agregarMelodia(m4);

        catalogo.mostrarTodas();
        System.out.println("Valor total: " + catalogo.valorTotal());
        catalogo.mostrarArtistas();
        catalogo.mostrarGeneros();

        System.out.println("\nBuscando 'Bohemian Rhapsody':");
        Melodia buscada = catalogo.buscarMelodia("Bohemian Rhapsody");
        if (buscada != null) System.out.println(buscada);

        catalogo.eliminarMelodia("No tengo dinero");
        catalogo.mostrarTodas();
    }
}
