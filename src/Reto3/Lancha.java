public class Lancha extends Vehiculo {

    public Lancha(String categoria) {

        this.tipo = "Lancha";
        this.categoria = categoria;

        switch (categoria) {

            case "Economico":
                velocidad = 80;
                precio = 60000000;
                equipamiento = "Motor básico";
                break;

            case "Lujo":
                velocidad = 150;
                precio = 200000000;
                equipamiento = "Motor doble + sistema premium";
                break;

            case "Usado":
                velocidad = 60;
                precio = 30000000;
                equipamiento = "Motor estándar";
                break;
        }
    }
}
