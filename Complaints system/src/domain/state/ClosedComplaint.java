package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;
import domain.complaint.TransitionResult;

// Estado concreto: Cerrado. Es un estado terminal: no admite más transiciones.
public class ClosedComplaint implements ComplaintState {

    @Override
    public TransitionResult review(Complaint complaint) {
        return TransitionResult.failure("No se puede revisar. El reclamo ya está cerrado.");
    }

    @Override
    public TransitionResult process(Complaint complaint) {
        return TransitionResult.failure("No se puede procesar. El reclamo ya está cerrado.");
    }

    @Override
    public TransitionResult resolve(Complaint complaint) {
        return TransitionResult.failure("No se puede resolver. El reclamo ya está cerrado.");
    }

    @Override
    public TransitionResult close(Complaint complaint) {
        return TransitionResult.failure("El reclamo ya está cerrado.");
    }

    @Override
    public TransitionResult assignAgent(Complaint complaint, String agentName) {
        return TransitionResult.failure("No se puede asignar un agente: el reclamo ya está cerrado.");
    }

    @Override
    public String getStateName() {
        return "CLOSED";
    }
}
