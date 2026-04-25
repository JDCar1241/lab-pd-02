public class patogoma extends pato implements volable, cuaquable {
    public patogoma() {
        this.volar = new noVuela();
        this.cuaquear = new cuaqueoMudo();
    }

    public void mostrar() {
        System.out.println("Soy un pato de goma");
    }
}