package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;
import domain.complaint.TransitionResult;

// Estado concreto: Registrado (estado inicial).
public class RegisteredComplaint implements ComplaintState {

    @Override
    public TransitionResult review(Complaint complaint) {
        // Transición válida: Registrado → En revisión.
        complaint.setState(new UnderReviewComplaint());
        return TransitionResult.success("El reclamo pasó a 'En revisión'.");
    }

    @Override
    public TransitionResult process(Complaint complaint) {
        return TransitionResult.failure("No se puede procesar. El reclamo debe pasar primero a revisión.");
    }

    @Override
    public TransitionResult resolve(Complaint complaint) {
        return TransitionResult.failure("No se puede resolver. El reclamo debe revisarse y procesarse primero.");
    }

    @Override
    public TransitionResult close(Complaint complaint) {
        return TransitionResult.failure("No se puede cerrar. El reclamo aún no ha sido resuelto.");
    }

    @Override
    public TransitionResult assignAgent(Complaint complaint, String agentName) {
        return TransitionResult.failure(
                "No se puede asignar un agente: el reclamo está 'Registrado'. "
                        + "Debe estar en 'En revisión' o 'En proceso'.");
    }

    @Override
    public String getStateName() {
        return "REGISTERED";
    }
}
