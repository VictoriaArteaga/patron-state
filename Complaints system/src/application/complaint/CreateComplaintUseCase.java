package application.complaint;

import domain.complaint.Complaint;
import infrastructure.persistence.complaint.ComplaintRepository;

// Caso de uso: Crear un nuevo reclamo.
// Delega la persistencia al repositorio inyectado (inversión de dependencias).
public class CreateComplaintUseCase {

    // Repositorio donde se guardan los reclamos creados.
    private final ComplaintRepository repository;

    public CreateComplaintUseCase(ComplaintRepository repository) {
        this.repository = repository;
    }

    // Ejecuta la creación del reclamo, lo guarda en el repositorio y lo retorna.
    public Complaint execute(String id, String clientName, String serviceType, String description, String createdDate) {
        Complaint complaint = new Complaint(id, clientName, serviceType, description, createdDate);
        repository.save(complaint);
        return complaint;
    }
}
