package domain.complaint;

import domain.state.RegisteredComplaint;

// Representa un reclamo de servicio de internet y mantiene una referencia al estado actual.
public class Complaint {

    private String id;
    private String clientName;
    private String serviceType;
    private String description;
    private String assignedAgent;
    private String createdDate;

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

    // Cambia el estado actual del reclamo (llamado por los estados concretos).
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

    public String getAssignedAgent() {
        return assignedAgent;
    }

    public void setAssignedAgent(String assignedAgent) {
        this.assignedAgent = assignedAgent;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    // Métodos que delegan el comportamiento al estado actual.

    public void register() {
        state.register(this);
    }

    public void review() {
        state.review(this);
    }

    public void process() {
        state.process(this);
    }

    public void resolve() {
        state.resolve(this);
    }

    public void close() {
        state.close(this);
    }

    @Override
    public String toString() {
        return "Complaint{id='" + id + "', client='" + clientName + "', state=" + state.getStateName() + "}";
    }
}
