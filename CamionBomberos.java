
public class CamionBomberos extends VehiculoEmergencia {

    private int capacidadAgua;
    private double longitudEscala;

    public CamionBomberos(String patente, String estacionBase,
                          int capacidadAgua, double longitudEscala) {
        super(patente, estacionBase);
        this.capacidadAgua = capacidadAgua;
        this.longitudEscala = longitudEscala;
    }

    @Override
    public void activarAlerta() {
        System.out.println("BOMBEROS: Sirena de incendio y balizas activadas.");
        System.out.println("Despacho de unidad para combatir incendios.");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- CAMION DE BOMBEROS ---");
        super.mostrarInformacion();
        System.out.println("Capacidad de agua: " + capacidadAgua + " litros");
        System.out.println("Longitud de escala: " + longitudEscala + " metros");
    }
}
