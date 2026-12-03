
public class Main {

    public static void main(String[] args) {

        Ambulancia ambulancia = new Ambulancia(
                "AB123CD", "Hospital Central",
                50, 2
        );

        CamionBomberos bomberos = new CamionBomberos(
                "EF456GH", "Cuartel Central",
                5000, 25
        );

        PatrullaPolicial patrulla = new PatrullaPolicial(
                "IJ789KL", "Comisaria Primera",
                4, "Nivel medio"
        );

        // Mostrar informacion de los vehiculos
        ambulancia.mostrarInformacion();
        bomberos.mostrarInformacion();
        patrulla.mostrarInformacion();

        // Simular despachos
        System.out.println("\n========== DESPACHO DE EMERGENCIAS ==========");

        System.out.println("\nEmergencia medica:");
        ambulancia.despachar();

        System.out.println("\nIncendio:");
        bomberos.despachar();

        System.out.println("\nOperativo policial:");
        patrulla.despachar();
    }
}
