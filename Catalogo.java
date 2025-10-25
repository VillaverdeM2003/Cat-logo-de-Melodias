import java.util.*;
import java.util.stream.Collectors;

public class Catalogo {
    private HashMap<String, Melodia> mapaMelodias;
    private HashSet<String> versionesUnicas;

    public Catalogo() {
        mapaMelodias = new HashMap<>();
        versionesUnicas = new HashSet<>();
    }

    public boolean agregarMelodia(Melodia m) {
        String claveVersion = m.getCantante().toLowerCase() + "_" + m.getAnioGrabacion();

        if (versionesUnicas.contains(claveVersion)) {
            System.out.println("Ya existe una versión igual de esta melodía.");
            return false;
        }

        if (mapaMelodias.containsKey(m.getNombre().toLowerCase())) {
            System.out.println("Ya existe una melodía con ese nombre.");
            return false;
        }

        versionesUnicas.add(claveVersion);
        mapaMelodias.put(m.getNombre().toLowerCase(), m);
        System.out.println("Melodía agregada con éxito.");
        return true;
    }

    public boolean eliminarMelodia(String nombre) {
        Melodia m = mapaMelodias.remove(nombre.toLowerCase());
        if (m != null) {
            versionesUnicas.remove(m.getCantante().toLowerCase() + "_" + m.getAnioGrabacion());
            System.out.println("Melodía eliminada.");
            return true;
        }
        System.out.println("No se encontró la melodía.");
        return false;
    }

    public Melodia buscarMelodia(String nombre) {
        return mapaMelodias.get(nombre.toLowerCase());
    }

    public double valorTotal() {
        return mapaMelodias.values()
                .stream()
                .mapToDouble(Melodia::getValor)
                .sum();
    }

    public void listarPorGenero(String genero) {
        System.out.println("Melodías del género: " + genero);
        mapaMelodias.values().stream()
                .filter(m -> m.getGeneroMusical().equalsIgnoreCase(genero))
                .forEach(System.out::println);
    }

    public void mostrarGeneros() {
        Set<String> generos = mapaMelodias.values()
                .stream()
                .map(Melodia::getGeneroMusical)
                .collect(Collectors.toSet());
        System.out.println("Géneros en la colección: " + generos);
    }

    public void mostrarArtistas() {
        Set<String> artistas = mapaMelodias.values()
                .stream()
                .map(Melodia::getCantante)
                .collect(Collectors.toSet());
        System.out.println("Artistas en la colección: " + artistas);
    }

    public void mostrarTodas() {
        if (mapaMelodias.isEmpty()) {
            System.out.println("No hay melodías registradas.");
        } else {
            mapaMelodias.values().forEach(System.out::println);
        }
    }
}
