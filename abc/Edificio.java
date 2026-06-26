package abc;

public abstract class Edificio {

    String direccion;
    int cantHabitaciones;

    public String getDireccion() {
        return direccion;
    }

    public int getCantHabitaciones() {
        return cantHabitaciones;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setCantHabitaciones(int cantHabitaciones) {
        this.cantHabitaciones = cantHabitaciones;
    }

    public abstract void MostrarDatos();

}
