package presentation.swing.complaint;

import application.complaint.AssignComplaintUseCase;
import application.complaint.ChangeComplaintStateUseCase;
import application.complaint.CreateComplaintUseCase;
import application.complaint.ListComplaintsUseCase;
import domain.complaint.Complaint;

import java.time.LocalDate;
import java.util.List;


public class ComplaintController {

    private final CreateComplaintUseCase createComplaintUseCase;
    private final ChangeComplaintStateUseCase changeComplaintStateUseCase;
    private final AssignComplaintUseCase assignComplaintUseCase;
    private final ListComplaintsUseCase listComplaintsUseCase;

    public ComplaintController(CreateComplaintUseCase createComplaintUseCase,
                               ChangeComplaintStateUseCase changeComplaintStateUseCase,
                               AssignComplaintUseCase assignComplaintUseCase,
                               ListComplaintsUseCase listComplaintsUseCase) {
        this.createComplaintUseCase = createComplaintUseCase;
        this.changeComplaintStateUseCase = changeComplaintStateUseCase;
        this.assignComplaintUseCase = assignComplaintUseCase;
        this.listComplaintsUseCase = listComplaintsUseCase;
    }

    // Crea un nuevo reclamo con la fecha actual
    public Complaint createComplaint(String id, String clientName, String serviceType, String description) {
        String createdDate = LocalDate.now().toString();
        return createComplaintUseCase.execute(id, clientName, serviceType, description, createdDate);
    }

    // Cambia el estado de un reclamo (delega al patrón State)
    public String changeState(Complaint complaint, String action) {
        return changeComplaintStateUseCase.execute(complaint, action);
    }

    // Asigna un agente a un reclamo
    public String assignAgent(Complaint complaint, String agentName) {
        return assignComplaintUseCase.execute(complaint, agentName);
    }

    // Obtiene la lista completa de reclamos
    public List<Complaint> getAllComplaints() {
        return listComplaintsUseCase.execute();
    }
}
