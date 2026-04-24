package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;

// Estado concreto: Registrado.
public class RegisteredComplaint implements ComplaintState {

    @Override
    public void register(Complaint complaint) {
        // El reclamo ya fue registrado, no se puede volver a registrar.
        System.out.println("The complaint is already registered.");
    }

    @Override
    public void review(Complaint complaint) {
        // Transición válida: Registrado -> En revisión.
        System.out.println("The complaint is now under review.");
        complaint.setState(new UnderReviewComplaint());
    }

    @Override
    public void process(Complaint complaint) {
        // No se puede procesar sin antes revisar
        System.out.println("Cannot process. The complaint must be reviewed first.");
    }

    @Override
    public void resolve(Complaint complaint) {
        // No se puede resolver sin antes revisar y procesar.
        System.out.println("Cannot resolve. The complaint must be reviewed and processed first.");
    }

    @Override
    public void close(Complaint complaint) {
        // No se puede cerrar sin antes resolver.
        System.out.println("Cannot close. The complaint has not been resolved yet.");
    }

    @Override
    public String getStateName() {
        return "REGISTERED";
    }
}
