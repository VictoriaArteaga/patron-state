package application.complaint;

import domain.complaint.Complaint;

// Caso de uso: Cambiar el estado de un reclamo.
// Aplica el patrón State: el Complaint delega la acción a su estado actual,
// y es el estado el que decide si la transición es válida.
public class ChangeComplaintStateUseCase {

    // Ejecuta el cambio de estado según la acción recibida.
    // Retorna un mensaje en español indicando el resultado.
    public String execute(Complaint complaint, String action) {
        // Guardamos el estado anterior para comparar después del intento de transición.
        String previousState = complaint.getState().getStateName();

        // Se delega la acción al objeto Complaint, que a su vez delega a su estado actual.
        switch (action) {
            case "review":
                complaint.review();
                break;
            case "process":
                complaint.process();
                break;
            case "resolve":
                complaint.resolve();
                break;
            case "close":
                complaint.close();
                break;
            default:
                return "Acción desconocida: " + action;
        }

        // Se compara el estado resultante con el anterior para construir el mensaje.
        String currentState = complaint.getState().getStateName();
        if (!previousState.equals(currentState)) {
            return "Estado cambiado: "
                    + ComplaintStateLabel.of(previousState)
                    + " → "
                    + ComplaintStateLabel.of(currentState);
        } else {
            return "El estado no cambió. Estado actual: " + ComplaintStateLabel.of(currentState);
        }
    }
}
