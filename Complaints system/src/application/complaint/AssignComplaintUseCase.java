package application.complaint;

import domain.complaint.Complaint;
import domain.complaint.TransitionResult;

// Caso de uso: asignar un agente a un reclamo.
// La validación de si la asignación es válida vive ahora en cada estado concreto
// (patrón State): aquí solo se delega al Complaint y se retorna el resultado.
public class AssignComplaintUseCase {

    public TransitionResult execute(Complaint complaint, String agentName) {
        return complaint.assignAgent(agentName);
    }
}
