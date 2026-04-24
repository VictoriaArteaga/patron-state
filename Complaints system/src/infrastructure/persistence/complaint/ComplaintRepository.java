package infrastructure.persistence.complaint;

import domain.complaint.Complaint;

import java.util.List;
import java.util.Optional;

// Define las operaciones de persistencia sin exponer dónde ni cómo se almacenan los datos.
public interface ComplaintRepository {

    // Guarda un reclamo en el almacenamiento.
    void save(Complaint complaint);

    // Retorna todos los reclamos almacenados.
    List<Complaint> findAll();

    // Retorna los reclamos filtrados por el nombre de su estado actual.
    List<Complaint> findByState(String stateName);

    // Busca un reclamo por su identificador.
    Optional<Complaint> findById(String id);
}
