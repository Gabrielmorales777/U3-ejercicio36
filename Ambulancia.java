
public class Ambulancia extends VehiculoEmergencia {

    private int stockOxigeno;
    private int medicosABordo;

    public Ambulancia(String patente, String estacionBase,
                      int stockOxigeno, int medicosABordo) {
        super(patente, estacionBase);
        this.stockOxigeno = stockOxigeno;
        this.medicosABordo = medicosABordo;
    }

    @Override
    public void activarAlerta() {
        System.out.println("AMBULANCIA: Sirena sanitaria y balizas activadas.");
        System.out.println("Despacho de unidad de asistencia medica.");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- AMBULANCIA ---");
        super.mostrarInformacion();
        System.out.println("Stock de oxigeno: " + stockOxigeno + " litros");
        System.out.println("Medicos a bordo: " + medicosABordo);
    }
}
