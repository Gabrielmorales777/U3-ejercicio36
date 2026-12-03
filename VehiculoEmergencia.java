
public class VehiculoEmergencia {

    protected String patente;
    protected String estacionBase;
    protected boolean enServicio;

    public VehiculoEmergencia(String patente, String estacionBase) {
        this.patente = patente;
        this.estacionBase = estacionBase;
        this.enServicio = false;
    }

    public void activarAlerta() {
        System.out.println("Activando sirenas y balizas del vehiculo.");
    }

    public void despachar() {
        if (!enServicio) {
            enServicio = true;
            activarAlerta();
            System.out.println("Vehiculo despachado desde: " + estacionBase);
        } else {
            System.out.println("El vehiculo ya se encuentra en servicio.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("Patente: " + patente);
        System.out.println("Estacion base: " + estacionBase);
        System.out.println("En servicio: " + enServicio);
    }
}
