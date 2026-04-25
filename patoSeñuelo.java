public class patoSeñuelo extends pato implements volable, cuaquable {
    public patoSeñuelo() {
        this.volar = new noVuela();
        this.cuaquear = new cuaqueoMudo();
    }

    public void mostrar() {
        System.out.println("Soy un pato señuelo");
    }
}