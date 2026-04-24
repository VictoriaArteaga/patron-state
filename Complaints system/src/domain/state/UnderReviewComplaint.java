package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;
import domain.complaint.TransitionResult;

// Estado concreto: En revisión.
public class UnderReviewComplaint implements ComplaintState {

    @Override
    public TransitionResult review(Complaint complaint) {
        return TransitionResult.failure("El reclamo ya está en revisión.");
    }

    @Override
    public TransitionResult process(Complaint complaint) {
        // Transición válida: En revisión → En proceso.
        complaint.setState(new InProgressComplaint());
        return TransitionResult.success("El reclamo pasó a 'En proceso'.");
    }

    @Override
    public TransitionResult resolve(Complaint complaint) {
        return TransitionResult.failure("No se puede resolver. El reclamo debe procesarse primero.");
    }

    @Override
    public TransitionResult close(Complaint complaint) {
        return TransitionResult.failure("No se puede cerrar. El reclamo aún no ha sido resuelto.");
    }

    @Override
    public TransitionResult assignAgent(Complaint complaint, String agentName) {
        // En este estado sí se permite asignar un agente.
        complaint.setAssignedAgent(agentName);
        return TransitionResult.success(
                "Se asignó al agente '" + agentName + "' al reclamo " + complaint.getId() + ".");
    }

    @Override
    public String getStateName() {
        return "UNDER_REVIEW";
    }
}
