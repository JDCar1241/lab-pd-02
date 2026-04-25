public class patoReal extends pato implements volable, cuaquable {
    public patoReal() {
        this.volar = new vuelaConAlas();
        this.cuaquear = new cuaquea();
    }

    public void mostrar() {
        System.out.println("Soy un pato real");
    }
}