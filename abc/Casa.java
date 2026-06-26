package abc;

public class Casa extends Edificio {

    int CantidadPiso;
    String Habitaciones;
    boolean TieneJardin;

    public Casa(int CantidadPiso, String Habitaciones, boolean TieneJardin) {

        this.CantidadPiso = CantidadPiso;
        this.Habitaciones = Habitaciones;
        this.TieneJardin = TieneJardin;

    }

    @Override
    public void MostrarDatos() {

        System.out.println("----- CASA -----");
        System.out.println("Cantidad de pisos: " + CantidadPiso);
        System.out.println("Habitaciones: " + Habitaciones);
        System.out.println("Tiene jardín: " + TieneJardin);

    }

}