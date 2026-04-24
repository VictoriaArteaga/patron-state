package domain.state;

import domain.complaint.Complaint;
import domain.complaint.ComplaintState;

// Estado concreto: Cerrado.
public class ClosedComplaint implements ComplaintState {

    @Override
    public void register(Complaint complaint) {
        // No se puede registrar un reclamo ya cerrado.
        System.out.println("Cannot register. The complaint is already closed.");
    }

    @Override
    public void review(Complaint complaint) {
        // No se puede revisar un reclamo ya cerrado.
        System.out.println("Cannot review. The complaint is already closed.");
    }

    @Override
    public void process(Complaint complaint) {
        // No se puede procesar un reclamo ya cerrado.
        System.out.println("Cannot process. The complaint is already closed.");
    }

    @Override
    public void resolve(Complaint complaint) {
        // No se puede resolver un reclamo ya cerrado.
        System.out.println("Cannot resolve. The complaint is already closed.");
    }

    @Override
    public void close(Complaint complaint) {
        // Ya está cerrado.
        System.out.println("The complaint is already closed.");
    }

    @Override
    public String getStateName() {
        return "CLOSED";
    }
}
