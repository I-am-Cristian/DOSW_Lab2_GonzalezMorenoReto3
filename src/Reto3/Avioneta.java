public class Avioneta extends Vehiculo {

    public Avioneta(String categoria) {

        this.tipo = "Avioneta";
        this.categoria = categoria;

        switch (categoria) {

            case "Economico":
                velocidad = 250;
                precio = 150000000;
                equipamiento = "Instrumentos básicos de vuelo";
                break;

            case "Lujo":
                velocidad = 350;
                precio = 300000000;
                equipamiento = "Sistema avanzado + GPS";
                break;

            case "Usado":
                velocidad = 200;
                precio = 80000000;
                equipamiento = "Sistema básico";
                break;
        }
    }
}
