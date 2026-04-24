package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;
import domain.complaint.TransitionResult;

// Estado concreto: En proceso.
public class InProgressComplaint implements ComplaintState {

    @Override
    public TransitionResult review(Complaint complaint) {
        return TransitionResult.failure("No se puede revisar. El reclamo ya está en proceso.");
    }

    @Override
    public TransitionResult process(Complaint complaint) {
        return TransitionResult.failure("El reclamo ya está en proceso.");
    }

    @Override
    public TransitionResult resolve(Complaint complaint) {
        // Transición válida: En proceso → Resuelto.
        complaint.setState(new ResolvedComplaint());
        return TransitionResult.success("El reclamo ha sido resuelto.");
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
        return "IN_PROGRESS";
    }
}
