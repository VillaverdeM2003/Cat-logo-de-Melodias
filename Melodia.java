public class Melodia {
    private String nombre;
    private String compositor;
    private int anioGrabacion;
    private String generoMusical;
    private String cantante;
    private double valor;
    private String formato;

    public Melodia(String nombre, String compositor, int anioGrabacion,
                   String generoMusical, String cantante, double valor, String formato) {
        this.nombre = nombre;
        this.compositor = compositor;
        this.anioGrabacion = anioGrabacion;
        this.generoMusical = generoMusical;
        this.cantante = cantante;
        this.valor = valor;
        this.formato = formato;
    }

    public String getNombre() { return nombre; }
    public String getCompositor() { return compositor; }
    public int getAnioGrabacion() { return anioGrabacion; }
    public String getGeneroMusical() { return generoMusical; }
    public String getCantante() { return cantante; }
    public double getValor() { return valor; }
    public String getFormato() { return formato; }

    @Override
    public String toString() {
        return nombre + " , " + cantante + " , " + anioGrabacion +
                " | " + generoMusical + " , $" + valor + " , " + formato;
    }
}
