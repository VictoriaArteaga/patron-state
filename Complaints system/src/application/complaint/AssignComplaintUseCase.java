package application.complaint;

import domain.complaint.Complaint;

// Caso de uso: Asignar un agente a un reclamo.
// Solo se permite la asignación si el reclamo está en revisión o en proceso.
public class AssignComplaintUseCase {

    // Ejecuta la asignación del agente al reclamo.
    // Retorna un mensaje en español indicando el resultado de la operación.
    public String execute(Complaint complaint, String agentName) {
        String state = complaint.getState().getStateName();

        // Solo se puede asignar agente en los estados UNDER_REVIEW o IN_PROGRESS.
        if (state.equals("UNDER_REVIEW") || state.equals("IN_PROGRESS")) {
            complaint.setAssignedAgent(agentName);
            return "Se asignó al agente '" + agentName + "' al reclamo " + complaint.getId() + ".";
        } else {
            return "No se puede asignar el agente. El reclamo está en estado '"
                    + ComplaintStateLabel.of(state)
                    + "'. Debe estar en 'En revisión' o 'En proceso'.";
        }
    }
}
