public class Carro {
    private String marca;
    private Integer modelo;
    private String cilindraje;
    private String topSpeed;
    private Integer numAsientos;


    public Carro(String marca, Integer modelo, String cilindraje, String topSpeed, Integer numAsientos){
        this.marca = marca;
        this.modelo = modelo;
        this.cilindraje = cilindraje;
        this.topSpeed = topSpeed;
        this.numAsientos = numAsientos;

    }

    public void mostarInfoCarro(){
        System.out.println("El carro es un: " + marca + " del año " + modelo + " Con " + numAsientos + " asientos");
        System.out.println("Tiene un cilindraje de " + cilindraje);
        System.out.println("Su velocidad final es de: " + topSpeed);


    }
    
    public static void main(String[] args) {
        Carro chevrolet = new Carro("Chevrolet", 2011, "1400cc", "180km/h", 4);
        chevrolet.mostarInfoCarro();
    }
    }


