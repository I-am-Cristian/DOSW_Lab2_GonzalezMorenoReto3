public class FactoryAcuatico implements VehiculoFactory {

    @Override
    public Vehiculo crearVehiculo(String modelo, String categoria) {

        switch (modelo) {

            case "Lancha":
                return new Lancha(categoria);

            default:
                return null;
        }
    }
}
