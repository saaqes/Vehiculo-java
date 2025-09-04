public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Camaro", "Gt", 890);

        Moto moto = new Moto("Royal Enfield", "classic 150", 321);

        System.out.println("=============================");
        System.out.println("=============================");
        System.out.println("=== Información del Carro ===");
        System.out.println("=============================");
        System.out.println("=============================");
        carro.mostrarInfo();


        System.out.println("================================");
        System.out.println("================================");
        System.out.println("\n=== Información de la Moto ===");
        System.out.println("================================");
        System.out.println("================================");

        moto.mostrarInfo();
    }
}
