package domain.complaint;

// Interfaz del patrón State.
// Define las acciones que cualquier estado concreto debe manejar.
// Cada método retorna un TransitionResult que indica si la acción fue aceptada.
public interface ComplaintState {

    // Enviar el reclamo a revisión.
    TransitionResult review(Complaint complaint);

    // Poner el reclamo en proceso.
    TransitionResult process(Complaint complaint);

    // Resolver el reclamo.
    TransitionResult resolve(Complaint complaint);

    // Cerrar el reclamo.
    TransitionResult close(Complaint complaint);

    // Asignar un agente al reclamo: cada estado decide si la acción es válida.
    TransitionResult assignAgent(Complaint complaint, String agentName);

    // Identificador corto del estado (uso interno).
    String getStateName();
}
