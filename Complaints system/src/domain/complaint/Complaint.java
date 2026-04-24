package domain.complaint;

import domain.state.RegisteredComplaint;

// Context del patrón State.
// Mantiene los datos del reclamo y una referencia al estado actual,
// delegándole toda la lógica de transición y de asignación de agente.
public class Complaint {

    private final String id;
    private final String clientName;
    private final String serviceType;
    private final String description;
    private final String createdDate;
    private String assignedAgent;

    // Referencia al estado actual del reclamo.
    private ComplaintState state;

    // Al crear un reclamo, su estado inicial siempre es "Registrado".
    public Complaint(String id, String clientName, String serviceType, String description, String createdDate) {
        this.id = id;
        this.clientName = clientName;
        this.serviceType = serviceType;
        this.description = description;
        this.createdDate = createdDate;
        this.assignedAgent = "Not assigned";
        this.state = new RegisteredComplaint();
    }

    // Permite que los estados concretos realicen la transición al siguiente estado.
    public void setState(ComplaintState state) {
        this.state = state;
    }

    public ComplaintState getState() {
        return state;
    }

    public String getId() {
        return id;
    }

    public String getClientName() {
        return clientName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getDescription() {
        return description;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getAssignedAgent() {
        return assignedAgent;
    }

    public void setAssignedAgent(String assignedAgent) {
        this.assignedAgent = assignedAgent;
    }

    // --- Acciones del reclamo: delegan en el estado actual y retornan su resultado ---

    public TransitionResult review() {
        return state.review(this);
    }

    public TransitionResult process() {
        return state.process(this);
    }

    public TransitionResult resolve() {
        return state.resolve(this);
    }

    public TransitionResult close() {
        return state.close(this);
    }

    public TransitionResult assignAgent(String agentName) {
        return state.assignAgent(this, agentName);
    }

    @Override
    public String toString() {
        return "Complaint{id='" + id + "', client='" + clientName + "', state=" + state.getStateName() + "}";
    }
}
