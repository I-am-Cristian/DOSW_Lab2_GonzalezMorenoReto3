public class Helicoptero extends Vehiculo {

    public Helicoptero(String categoria) {

        this.tipo = "Helicoptero";
        this.categoria = categoria;

        switch (categoria) {

            case "Economico":
                velocidad = 220;
                precio = 400000000;
                equipamiento = "Panel básico";
                break;

            case "Lujo":
                velocidad = 320;
                precio = 900000000;
                equipamiento = "Sistema premium + piloto automático";
                break;

            case "Usado":
                velocidad = 180;
                precio = 250000000;
                equipamiento = "Panel estándar";
                break;
        }
    }
}
