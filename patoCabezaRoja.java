public class patoCabezaRoja extends pato implements volable, cuaquable {
    public patoCabezaRoja() {
        this.volar = new vuelaConAlas();
        this.cuaquear = new cuaquea();
    }

    public void mostrar() {
        System.out.println("Soy un pato de cabeza roja");
    }
}