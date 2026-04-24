package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;

// Estado concreto: En revisión.
public class UnderReviewComplaint implements ComplaintState {

    @Override
    public void register(Complaint complaint) {
        // No se puede registrar un reclamo que ya está en revisión
        System.out.println("Cannot register. The complaint is already under review.");
    }

    @Override
    public void review(Complaint complaint) {
        // Ya está en revisión, no se puede volver a revisar
        System.out.println("The complaint is already under review.");
    }

    @Override
    public void process(Complaint complaint) {
        // Transición válida: En revisión → En proceso
        System.out.println("The complaint is now being processed.");
        complaint.setState(new InProgressComplaint());
    }

    @Override
    public void resolve(Complaint complaint) {
        // No se puede resolver sin antes procesar
        System.out.println("Cannot resolve. The complaint must be processed first.");
    }

    @Override
    public void close(Complaint complaint) {
        // No se puede cerrar sin antes resolver
        System.out.println("Cannot close. The complaint has not been resolved yet.");
    }

    @Override
    public String getStateName() {
        return "UNDER_REVIEW";
    }
}
