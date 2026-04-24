package domain.complaint;

public interface ComplaintState {

    // Registrar el reclamo.
    void register(Complaint complaint);

    // Enviar el reclamo a revisión.
    void review(Complaint complaint);

    // Poner el reclamo en proceso.
    void process(Complaint complaint);

    // Resolver el reclamo.
    void resolve(Complaint complaint);

    // Cerrar el reclamo.
    void close(Complaint complaint);

    // Obtener el nombre del estado actual.
    String getStateName();
}
