package application.complaint;

import domain.complaint.Complaint;
import domain.complaint.TransitionResult;

// Caso de uso: cambiar el estado de un reclamo.
// El caso de uso ya no decide si la transición es válida: el Complaint delega
// al estado actual, que retorna el TransitionResult correspondiente.
public class ChangeComplaintStateUseCase {

    // Ejecuta la acción solicitada y propaga el resultado tal cual.
    public TransitionResult execute(Complaint complaint, String action) {
        switch (action) {
            case "review":
                return complaint.review();
            case "process":
                return complaint.process();
            case "resolve":
                return complaint.resolve();
            case "close":
                return complaint.close();
            default:
                return TransitionResult.failure("Acción desconocida: " + action);
        }
    }
}
