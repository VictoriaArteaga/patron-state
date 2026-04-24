package application.complaint;

import domain.complaint.Complaint;
import infrastructure.persistence.complaint.ComplaintRepository;

import java.util.List;

// Caso de uso: Listar reclamos.
// Consulta al repositorio para retornar todos los reclamos o filtrarlos por estado.
public class ListComplaintsUseCase {

    // Repositorio de donde se obtienen los reclamos.
    private final ComplaintRepository repository;

    public ListComplaintsUseCase(ComplaintRepository repository) {
        this.repository = repository;
    }

    // Retorna todos los reclamos almacenados.
    public List<Complaint> execute() {
        return repository.findAll();
    }

    // Retorna los reclamos filtrados por el nombre de su estado.
    public List<Complaint> executeByState(String stateName) {
        return repository.findByState(stateName);
    }
}
