package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;

// Estado concreto: En proceso.
public class InProgressComplaint implements ComplaintState {

    @Override
    public void register(Complaint complaint) {
        // No se puede registrar un reclamo que ya está en proceso.
        System.out.println("Cannot register. The complaint is already in progress.");
    }

    @Override
    public void review(Complaint complaint) {
        // No se puede revisar un reclamo que ya está siendo procesado.
        System.out.println("Cannot review. The complaint is already being processed.");
    }

    @Override
    public void process(Complaint complaint) {
        // Ya está en proceso
        System.out.println("The complaint is already in progress.");
    }

    @Override
    public void resolve(Complaint complaint) {
        // Transición válida: En proceso → Resuelto
        System.out.println("The complaint has been resolved.");
        complaint.setState(new ResolvedComplaint());
    }

    @Override
    public void close(Complaint complaint) {
        // No se puede cerrar sin antes resolver
        System.out.println("Cannot close. The complaint has not been resolved yet.");
    }

    @Override
    public String getStateName() {
        return "IN_PROGRESS";
    }
}
