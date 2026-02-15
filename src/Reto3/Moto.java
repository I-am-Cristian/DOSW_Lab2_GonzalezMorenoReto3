public class Moto extends Vehiculo {

    public Moto(String categoria) {

        this.tipo = "Moto";
        this.categoria = categoria;

        switch (categoria) {

            case "Economico":
                velocidad = 100;
                precio = 8000000;
                equipamiento = "Casco básico";
                break;

            case "Lujo":
                velocidad = 200;
                precio = 30000000;
                equipamiento = "Casco + sistema deportivo";
                break;

            case "Usado":
                velocidad = 90;
                precio = 5000000;
                equipamiento = "Casco básico";
                break;
        }
    }
}
