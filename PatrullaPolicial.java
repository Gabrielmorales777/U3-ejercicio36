
public class PatrullaPolicial extends VehiculoEmergencia {

    private int cantidadEfectivos;
    private String blindaje;

    public PatrullaPolicial(String patente, String estacionBase,
                            int cantidadEfectivos, String blindaje) {
        super(patente, estacionBase);
        this.cantidadEfectivos = cantidadEfectivos;
        this.blindaje = blindaje;
    }

    @Override
    public void activarAlerta() {
        System.out.println("POLICIA: Sirena policial y balizas activadas.");
        System.out.println("Despacho de patrulla para operativo de seguridad.");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- PATRULLA POLICIAL ---");
        super.mostrarInformacion();
        System.out.println("Cantidad de efectivos: " + cantidadEfectivos);
        System.out.println("Blindaje: " + blindaje);
    }
}
