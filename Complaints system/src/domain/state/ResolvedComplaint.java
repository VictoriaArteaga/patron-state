package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;
import domain.complaint.TransitionResult;

// Estado concreto: Resuelto.
public class ResolvedComplaint implements ComplaintState {

    @Override
    public TransitionResult review(Complaint complaint) {
        return TransitionResult.failure("No se puede revisar. El reclamo ya fue resuelto.");
    }

    @Override
    public TransitionResult process(Complaint complaint) {
        return TransitionResult.failure("No se puede procesar. El reclamo ya fue resuelto.");
    }

    @Override
    public TransitionResult resolve(Complaint complaint) {
        return TransitionResult.failure("El reclamo ya está resuelto.");
    }

    @Override
    public TransitionResult close(Complaint complaint) {
        // Transición válida: Resuelto → Cerrado.
        complaint.setState(new ClosedComplaint());
        return TransitionResult.success("El reclamo ha sido cerrado.");
    }

    @Override
    public TransitionResult assignAgent(Complaint complaint, String agentName) {
        return TransitionResult.failure("No se puede asignar un agente: el reclamo ya fue resuelto.");
    }

    @Override
    public String getStateName() {
        return "RESOLVED";
    }
}
