package presentation.swing.complaint;

import application.complaint.ComplaintStateLabel;
import domain.complaint.Complaint;

import javax.swing.table.AbstractTableModel;
import java.util.List;

// Modelo de tabla que adapta la lista de reclamos al componente JTable.
public class ComplaintTableModel extends AbstractTableModel {

    // Etiqueta por defecto cuando el reclamo aún no tiene agente asignado.
    private static final String UNASSIGNED_DEFAULT = "Not assigned";
    private static final String UNASSIGNED_LABEL = "Sin asignar";

    // Nombres de las columnas mostradas al usuario.
    private final String[] columnNames = {"ID", "Cliente", "Servicio", "Descripción", "Agente", "Estado"};

    // Lista actual de reclamos mostrados en la tabla.
    private List<Complaint> complaints;

    public ComplaintTableModel(List<Complaint> complaints) {
        this.complaints = complaints;
    }

    // Actualiza los datos de la tabla y notifica el cambio a la vista.
    public void refresh(List<Complaint> complaints) {
        this.complaints = complaints;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return complaints.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    // Retorna el valor de cada celda, traduciendo al español los valores internos.
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Complaint complaint = complaints.get(rowIndex);
        switch (columnIndex) {
            case 0: return complaint.getId();
            case 1: return complaint.getClientName();
            case 2: return complaint.getServiceType();
            case 3: return complaint.getDescription();
            case 4: return translateAgent(complaint.getAssignedAgent());
            case 5: return ComplaintStateLabel.of(complaint.getState().getStateName());
            default: return null;
        }
    }

    // Traduce el valor por defecto del agente al equivalente en español.
    private String translateAgent(String agent) {
        return UNASSIGNED_DEFAULT.equals(agent) ? UNASSIGNED_LABEL : agent;
    }

    // Retorna el reclamo correspondiente a la fila seleccionada.
    public Complaint getComplaintAt(int row) {
        return complaints.get(row);
    }
}
