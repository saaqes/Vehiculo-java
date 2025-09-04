public class Moto extends Vehiculo {
    private int cilindraje;

    public Moto(String marca, String modelo, int cilindraje) {
        super(marca, modelo);
        this.cilindraje = cilindraje;
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Cilindraje: " + cilindraje + " cc");
    }
}
