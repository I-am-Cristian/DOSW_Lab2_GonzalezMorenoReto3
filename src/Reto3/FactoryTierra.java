public class FactoryTierra implements VehiculoFactory {

    @Override
    public Vehiculo crearVehiculo(String modelo, String categoria) {

        switch (modelo) {

            case "Auto":
                return new Auto(categoria);

            case "Moto":
                return new Moto(categoria);

            default:
                return null;
        }
    }
}
