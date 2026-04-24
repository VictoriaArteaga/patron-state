package application.complaint;

import java.util.Map;

// Traduce los códigos internos de estado (en inglés) a etiquetas legibles en español.
// Se usa tanto en los mensajes que devuelven los casos de uso
// como en la representación de estados en la capa de presentación.
public final class ComplaintStateLabel {

    // Mapa de códigos de estado a sus etiquetas en español.
    private static final Map<String, String> LABELS = Map.of(
            "REGISTERED", "Registrado",
            "UNDER_REVIEW", "En revisión",
            "IN_PROGRESS", "En proceso",
            "RESOLVED", "Resuelto",
            "CLOSED", "Cerrado"
    );

    private ComplaintStateLabel() {
        // Clase utilitaria: no debe instanciarse.
    }

    // Retorna la etiqueta en español para un código de estado.
    // Si el código no se reconoce, se devuelve tal cual para no perder información.
    public static String of(String stateCode) {
        return LABELS.getOrDefault(stateCode, stateCode);
    }
}
