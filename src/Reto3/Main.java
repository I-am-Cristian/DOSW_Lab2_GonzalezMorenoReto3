import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Vehiculo> carrito = new ArrayList<>();

        VehiculoFactory tierra = new FactoryTierra();
        VehiculoFactory aereo = new FactoryAereo();

        carrito.add(tierra.crearVehiculo("Auto", "Lujo"));
        carrito.add(aereo.crearVehiculo("Avioneta", "Economico"));

        System.out.println("RESUMEN DE LA COMPRA\n");

        carrito.forEach(System.out::println);

        double total = carrito.stream()
                .map(Vehiculo::getPrecio)
                .reduce(0.0, Double::sum);

        System.out.println("\nTotal a pagar: $" + total);
    }
}
