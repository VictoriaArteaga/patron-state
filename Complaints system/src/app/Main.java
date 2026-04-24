package app;

import application.complaint.AssignComplaintUseCase;
import application.complaint.ChangeComplaintStateUseCase;
import application.complaint.CreateComplaintUseCase;
import application.complaint.ListComplaintsUseCase;
import infrastructure.persistence.complaint.ComplaintRepository;
import infrastructure.persistence.complaint.InMemoryComplaintRepository;
import presentation.swing.complaint.ComplaintController;
import presentation.swing.complaint.ComplaintListView;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public class Main {

    public static void main(String[] args) {

        configureLookAndFeel();


        ComplaintRepository repository = new InMemoryComplaintRepository();


        CreateComplaintUseCase createUseCase = new CreateComplaintUseCase(repository);
        ChangeComplaintStateUseCase changeStateUseCase = new ChangeComplaintStateUseCase();
        AssignComplaintUseCase assignUseCase = new AssignComplaintUseCase();
        ListComplaintsUseCase listUseCase = new ListComplaintsUseCase(repository);


        ComplaintController controller = new ComplaintController(
                createUseCase, changeStateUseCase, assignUseCase, listUseCase
        );


        SwingUtilities.invokeLater(() -> {
            ComplaintListView view = new ComplaintListView(controller);
            view.setVisible(true);
        });
    }


    private static void configureLookAndFeel() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {
            // Se ignora: cualquier L&F por defecto es aceptable.
        }
    }
}
