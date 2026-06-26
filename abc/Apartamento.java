package abc;

public class Apartamento extends Edificio {

    int NumeroPiso;
    boolean GastosComunes;

    public Apartamento(int NumeroPiso, boolean GastosComunes) {

        this.NumeroPiso = NumeroPiso;
        this.GastosComunes = GastosComunes;

    }

    @Override
    public void MostrarDatos() {

        System.out.println("----- APARTAMENTO -----");
        System.out.println("Número de piso: " + NumeroPiso);
        System.out.println("Paga gastos comunes: " + GastosComunes);

    }

}
