package presentation.swing.complaint;

import application.complaint.AssignComplaintUseCase;
import application.complaint.ChangeComplaintStateUseCase;
import application.complaint.CreateComplaintUseCase;
import application.complaint.ListComplaintsUseCase;
import domain.complaint.Complaint;
import domain.complaint.TransitionResult;

import java.time.LocalDate;
import java.util.List;

// Controlador de la capa de presentación.
// Conecta la vista con los casos de uso y propaga el TransitionResult
// para que la vista pueda distinguir éxito/fracaso.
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

    // Crea un nuevo reclamo con la fecha actual.
    public Complaint createComplaint(String id, String clientName, String serviceType, String description) {
        String createdDate = LocalDate.now().toString();
        return createComplaintUseCase.execute(id, clientName, serviceType, description, createdDate);
    }

    // Cambia el estado de un reclamo y retorna el resultado de la operación.
    public TransitionResult changeState(Complaint complaint, String action) {
        return changeComplaintStateUseCase.execute(complaint, action);
    }

    // Asigna un agente a un reclamo y retorna el resultado de la operación.
    public TransitionResult assignAgent(Complaint complaint, String agentName) {
        return assignComplaintUseCase.execute(complaint, agentName);
    }

    // Retorna la lista completa de reclamos almacenados.
    public List<Complaint> getAllComplaints() {
        return listComplaintsUseCase.execute();
    }
}
