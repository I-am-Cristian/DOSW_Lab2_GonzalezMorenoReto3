public class Auto extends Vehiculo {

    public Auto(String categoria) {

        this.tipo = "Auto";
        this.categoria = categoria;

        switch (categoria) {

            case "Economico":
                velocidad = 120;
                precio = 25000000;
                equipamiento = "Aire acondicionado básico";
                break;

            case "Lujo":
                velocidad = 180;
                precio = 50000000;
                equipamiento = "Aire acondicionado + GPS";
                break;

            case "Usado":
                velocidad = 100;
                precio = 15000000;
                equipamiento = "Aire básico";
                break;
        }
    }
}
