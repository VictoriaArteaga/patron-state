package presentation.swing.complaint;

import domain.complaint.Complaint;
import presentation.swing.UITheme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;

// Ventana principal: compone el encabezado, el formulario, la tabla
// y el panel de acciones en un layout de modo claro.
public class ComplaintListView extends JFrame {

    private final ComplaintController controller;
    private final ComplaintForm form;
    private final ComplaintTableModel tableModel;
    private final JTable table;

    public ComplaintListView(ComplaintController controller) {
        this.controller = controller;
        this.form = new ComplaintForm();
        this.tableModel = new ComplaintTableModel(new ArrayList<>());
        this.table = buildTable(tableModel);

        // Configuración general de la ventana.
        setTitle("Sistema de gestión de reclamos - Servicio de internet");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1080, 700);
        setLocationRelativeTo(null);

        // Contenedor raíz: fondo claro y padding exterior.
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(UITheme.BACKGROUND);
        root.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        setContentPane(root);

        // Distribución principal: encabezado arriba, contenido al centro, acciones abajo.
        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildCenterPanel(), BorderLayout.CENTER);
        root.add(buildActionPanel(), BorderLayout.SOUTH);

        // Conecta el botón "Crear reclamo" del formulario con la lógica de creación.
        setupCreateAction();
    }

    // Encabezado azul con el título y subtítulo de la aplicación.
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.BLUE);
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel title = new JLabel("Gestión de reclamos");
        title.setForeground(Color.WHITE);
        title.setFont(UITheme.FONT_HEADER);
        header.add(title, BorderLayout.WEST);

        JLabel subtitle = new JLabel("Servicio de internet");
        subtitle.setForeground(UITheme.TEXT_ON_DARK);
        subtitle.setFont(UITheme.FONT_BASE);
        header.add(subtitle, BorderLayout.EAST);

        return header;
    }

    // Panel central: formulario a la izquierda y tabla de reclamos a la derecha.
    private JPanel buildCenterPanel() {
        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);

        // Lado izquierdo: formulario de creación.
        center.add(form, BorderLayout.WEST);

        // Lado derecho: tabla con scroll y borde titulado.
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(UITheme.titledPanel("Lista de reclamos"));
        scrollPane.getViewport().setBackground(UITheme.SURFACE);
        center.add(scrollPane, BorderLayout.CENTER);

        return center;
    }

    // Panel inferior con los botones de transición de estado y asignación de agente.
    private JPanel buildActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(UITheme.SURFACE);
        panel.setBorder(UITheme.titledPanel("Acciones"));

        // Transiciones intermedias: azul (color primario del tema).
        JButton reviewButton = UITheme.primaryButton("Enviar a revisión", UITheme.BLUE);
        reviewButton.addActionListener(e -> changeState("review"));
        panel.add(reviewButton);

        JButton processButton = UITheme.primaryButton("Procesar", UITheme.BLUE);
        processButton.addActionListener(e -> changeState("process"));
        panel.add(processButton);

        // Resolver es una transición "positiva": verde.
        JButton resolveButton = UITheme.primaryButton("Resolver", UITheme.GREEN);
        resolveButton.addActionListener(e -> changeState("resolve"));
        panel.add(resolveButton);

        // Cerrar y asignar agente comparten el acento fucsia (acciones destacadas).
        JButton closeButton = UITheme.primaryButton("Cerrar", UITheme.FUCHSIA);
        closeButton.addActionListener(e -> changeState("close"));
        panel.add(closeButton);

        // Separador visual entre transiciones de estado y la asignación de agente.
        panel.add(Box.createRigidArea(new Dimension(16, 0)));

        JButton assignButton = UITheme.primaryButton("Asignar agente", UITheme.FUCHSIA);
        assignButton.addActionListener(e -> assignAgent());
        panel.add(assignButton);

        return panel;
    }

    // Construye la tabla de reclamos con un estilo limpio y legible.
    private JTable buildTable(ComplaintTableModel model) {
        JTable t = new JTable(model);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setRowHeight(28);
        t.setFont(UITheme.FONT_BASE);
        t.setGridColor(UITheme.BORDER);
        t.setSelectionBackground(UITheme.TABLE_SELECTION);
        t.setSelectionForeground(UITheme.TEXT_PRIMARY);
        t.setFillsViewportHeight(true);
        t.setShowVerticalLines(false);

        // Encabezado de la tabla: fondo azul y texto blanco.
        JTableHeader header = t.getTableHeader();
        header.setFont(UITheme.FONT_BOLD);
        header.setBackground(UITheme.BLUE);
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 32));

        // Renderer común para dar padding a todas las celdas.
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));
        for (int i = 0; i < model.getColumnCount(); i++) {
            t.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        return t;
    }

    // Conecta el botón "Crear reclamo" del formulario con el controlador.
    private void setupCreateAction() {
        form.getCreateButton().addActionListener(e -> {
            String id = form.getIdValue();
            String clientName = form.getClientNameValue();
            String serviceType = form.getServiceTypeValue();
            String description = form.getDescriptionValue();

            // Validación: todos los campos son obligatorios.
            if (id.isEmpty() || clientName.isEmpty() || description.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Todos los campos son obligatorios.",
                        "Error de validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Crea el reclamo a través del controlador y actualiza la vista.
            controller.createComplaint(id, clientName, serviceType, description);
            form.clearFields();
            refreshTable();
            JOptionPane.showMessageDialog(this,
                    "¡Reclamo creado correctamente!",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    // Cambia el estado del reclamo seleccionado en la tabla.
    private void changeState(String action) {
        int selectedRow = table.getSelectedRow();
        // Se valida que haya un reclamo seleccionado.
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Por favor selecciona un reclamo de la tabla.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Obtiene el reclamo seleccionado y solicita el cambio de estado.
        Complaint complaint = tableModel.getComplaintAt(selectedRow);
        String result = controller.changeState(complaint, action);
        refreshTable();
        JOptionPane.showMessageDialog(this, result, "Cambio de estado", JOptionPane.INFORMATION_MESSAGE);
    }

    // Asigna un agente al reclamo seleccionado.
    private void assignAgent() {
        int selectedRow = table.getSelectedRow();
        // Se valida que haya un reclamo seleccionado.
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Por favor selecciona un reclamo de la tabla.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Pide el nombre del agente mediante un diálogo de entrada.
        String agentName = JOptionPane.showInputDialog(this,
                "Ingresa el nombre del agente:",
                "Asignar agente", JOptionPane.PLAIN_MESSAGE);

        if (agentName != null && !agentName.trim().isEmpty()) {
            Complaint complaint = tableModel.getComplaintAt(selectedRow);
            String result = controller.assignAgent(complaint, agentName.trim());
            refreshTable();
            JOptionPane.showMessageDialog(this, result, "Asignación de agente", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Refresca la tabla con la lista actual de reclamos.
    private void refreshTable() {
        tableModel.refresh(controller.getAllComplaints());
    }
}
