public abstract class Vehiculo {

    protected String tipo;
    protected String categoria;
    protected int velocidad;
    protected double precio;
    protected String equipamiento;

    public String getTipo() {
        return tipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public double getPrecio() {
        return precio;
    }

    public String getEquipamiento() {
        return equipamiento;
    }

    @Override
    public String toString() {
        return "Tipo: " + tipo +
                "\nCategoría: " + categoria +
                "\nVelocidad máxima: " + velocidad + " km/h" +
                "\nPrecio: $" + precio +
                "\nEquipamiento: " + equipamiento;
    }
}
