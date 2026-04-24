package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;

// Estado concreto: Resuelto.
public class ResolvedComplaint implements ComplaintState {

    @Override
    public void register(Complaint complaint) {
        // No se puede registrar un reclamo ya resuelto.
        System.out.println("Cannot register. The complaint is already resolved.");
    }

    @Override
    public void review(Complaint complaint) {
        // No se puede revisar un reclamo ya resuelto.
        System.out.println("Cannot review. The complaint is already resolved.");
    }

    @Override
    public void process(Complaint complaint) {
        // No se puede procesar un reclamo ya resuelto.
        System.out.println("Cannot process. The complaint is already resolved.");
    }

    @Override
    public void resolve(Complaint complaint) {
        // Ya está resuelto.
        System.out.println("The complaint is already resolved.");
    }

    @Override
    public void close(Complaint complaint) {
        // Transición válida: Resuelto ->  Cerrado.
        System.out.println("The complaint has been closed.");
        complaint.setState(new ClosedComplaint());
    }

    @Override
    public String getStateName() {
        return "RESOLVED";
    }
}
