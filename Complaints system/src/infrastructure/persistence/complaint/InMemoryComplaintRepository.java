package infrastructure.persistence.complaint;

import domain.complaint.Complaint;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class InMemoryComplaintRepository implements ComplaintRepository {

    // Almacenamiento interno de los reclamos creados.
    private final List<Complaint> complaints = new ArrayList<>();

    @Override
    public void save(Complaint complaint) {
        complaints.add(complaint);
    }

    @Override
    public List<Complaint> findAll() {
        // Se retorna una copia para evitar que la capa de aplicación mute la lista interna.
        return new ArrayList<>(complaints);
    }

    @Override
    public List<Complaint> findByState(String stateName) {
        return complaints.stream()
                .filter(c -> c.getState().getStateName().equals(stateName))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Complaint> findById(String id) {
        return complaints.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
}
