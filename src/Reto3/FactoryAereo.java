public class FactoryAereo implements VehiculoFactory {

    @Override
    public Vehiculo crearVehiculo(String modelo, String categoria) {

        switch (modelo) {

            case "Avioneta":
                return new Avioneta(categoria);

            case "Helicoptero":
                return new Helicoptero(categoria);

            default:
                return null;
        }
    }
}
