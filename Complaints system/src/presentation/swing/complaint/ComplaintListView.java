package presentation.swing.complaint;

import domain.complaint.Complaint;
import domain.complaint.TransitionResult;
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
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;

// Ventana principal del sistema.
// Compone encabezado, formulario, tabla y panel de acciones.
// Soporta alternancia entre modo claro (por defecto) y modo oscuro.
public class ComplaintListView extends JFrame {

    private final ComplaintController controller;
    private final ComplaintForm form;
    private final ComplaintTableModel tableModel;
    private final JTable table;

    // Componentes cuya apariencia se recalcula al cambiar de tema.
    private final JPanel root;
    private final JLabel headerTitle;
    private final JLabel headerSubtitle;
    private final JScrollPane tableScroll;
    private final JPanel actionPanel;
    private final JButton themeToggleButton;

    // Tema activo. Se inicia en LIGHT (modo claro por defecto).
    private UITheme currentTheme = UITheme.LIGHT;

    public ComplaintListView(ComplaintController controller) {
        this.controller = controller;
        this.form = new ComplaintForm();
        this.tableModel = new ComplaintTableModel(new ArrayList<>());
        this.table = new JTable(tableModel);

        // Configuración general de la ventana.
        setTitle("Sistema de gestión de reclamos - Servicio de internet");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 720);
        setLocationRelativeTo(null);

        // Contenedor raíz con padding exterior.
        root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        setContentPane(root);

        // Componentes del encabezado (se estilizan una vez; su color base no cambia entre temas).
        headerTitle = new JLabel("Gestión de reclamos");
        headerSubtitle = new JLabel("Servicio de internet");
        themeToggleButton = new JButton("🌙 Modo oscuro");
        JPanel headerPanel = buildHeader();

        // Tabla y su contenedor con scroll.
        tableScroll = new JScrollPane(table);
        configureTable();

        // Panel inferior con los botones de acción.
        actionPanel = buildActionPanel();

        // Ensamblado final.
        root.add(headerPanel, BorderLayout.NORTH);
        root.add(buildCenterPanel(), BorderLayout.CENTER);
        root.add(actionPanel, BorderLayout.SOUTH);

        // Conecta el botón "Crear reclamo" con la lógica de creación.
        setupCreateAction();

        // Aplica el tema inicial (modo claro).
        applyTheme(currentTheme);
    }

    // Encabezado: título a la izquierda, subtítulo y botón de tema a la derecha.
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        header.setBackground(UITheme.PURPLE);

        headerTitle.setForeground(Color.WHITE);
        headerTitle.setFont(UITheme.FONT_HEADER);
        header.add(headerTitle, BorderLayout.WEST);

        // Bloque derecho: subtítulo + botón de cambio de tema.
        JPanel rightBlock = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightBlock.setOpaque(false);

        headerSubtitle.setForeground(Color.WHITE);
        headerSubtitle.setFont(UITheme.FONT_BASE);
        rightBlock.add(headerSubtitle);

        styleToggleButton(themeToggleButton);
        themeToggleButton.addActionListener(e -> toggleTheme());
        rightBlock.add(themeToggleButton);

        header.add(rightBlock, BorderLayout.EAST);
        return header;
    }

    // Estilo del botón de cambio de tema: plano, sobre el encabezado morado.
    private void styleToggleButton(JButton button) {
        button.setFont(UITheme.FONT_BOLD);
        button.setForeground(UITheme.PURPLE);
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
    }

    // Panel central: formulario a la izquierda y tabla con scroll a la derecha.
    private JPanel buildCenterPanel() {
        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.add(form, BorderLayout.WEST);
        center.add(tableScroll, BorderLayout.CENTER);
        return center;
    }

    // Panel inferior: botones para las transiciones de estado y la asignación de agente.
    private JPanel buildActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Enviar a revisión: amarillo (acción que demanda atención).
        JButton reviewButton = UITheme.primaryButton("Enviar a revisión", UITheme.YELLOW);
        reviewButton.addActionListener(e -> changeState("review"));
        panel.add(reviewButton);

        // Procesar: azul (acción en curso).
        JButton processButton = UITheme.primaryButton("Procesar", UITheme.BLUE);
        processButton.addActionListener(e -> changeState("process"));
        panel.add(processButton);

        // Resolver: verde (resultado positivo).
        JButton resolveButton = UITheme.primaryButton("Resolver", UITheme.GREEN);
        resolveButton.addActionListener(e -> changeState("resolve"));
        panel.add(resolveButton);

        // Cerrar: rojo (acción terminal).
        JButton closeButton = UITheme.primaryButton("Cerrar", UITheme.RED);
        closeButton.addActionListener(e -> changeState("close"));
        panel.add(closeButton);

        // Separador visual entre transiciones y acciones auxiliares.
        panel.add(Box.createRigidArea(new Dimension(16, 0)));

        // Asignar agente: rosado (acento destacado).
        JButton assignButton = UITheme.primaryButton("Asignar agente", UITheme.PINK);
        assignButton.addActionListener(e -> assignAgent());
        panel.add(assignButton);

        return panel;
    }

    // Configura atributos de la tabla que no dependen del tema.
    private void configureTable() {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(28);
        table.setFont(UITheme.FONT_BASE);
        table.setFillsViewportHeight(true);
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(UITheme.FONT_BOLD);
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 32));
    }

    // Aplica el tema indicado a todos los componentes conocidos.
    private void applyTheme(UITheme theme) {
        this.currentTheme = theme;

        // Contenedor raíz.
        root.setBackground(theme.background);

        // Formulario: delega su repintado interno.
        form.applyTheme(theme);

        // Tabla y su contenedor con scroll.
        tableScroll.setBorder(UITheme.titledPanel("Lista de reclamos", theme, UITheme.BLUE));
        tableScroll.getViewport().setBackground(theme.surface);
        table.setBackground(theme.surface);
        table.setForeground(theme.textPrimary);
        table.setGridColor(theme.border);
        table.setSelectionBackground(theme.tableSelection);
        table.setSelectionForeground(theme.textPrimary);

        // Encabezado de la tabla: se mantiene morado en ambos modos.
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setBackground(UITheme.PURPLE);
        tableHeader.setForeground(Color.WHITE);

        // Renderer que alterna colores de fila según el tema activo.
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                                                            boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? theme.surface : theme.tableAlt);
                    c.setForeground(theme.textPrimary);
                }
                setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));
                return c;
            }
        };
        for (int i = 0; i < tableModel.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // Panel de acciones.
        actionPanel.setBackground(theme.surface);
        actionPanel.setBorder(UITheme.titledPanel("Acciones", theme, UITheme.PINK));

        root.revalidate();
        root.repaint();
    }

    // Alterna entre modo claro y modo oscuro.
    private void toggleTheme() {
        if (currentTheme == UITheme.LIGHT) {
            applyTheme(UITheme.DARK);
            themeToggleButton.setText("☀ Modo claro");
        } else {
            applyTheme(UITheme.LIGHT);
            themeToggleButton.setText("🌙 Modo oscuro");
        }
    }

    // Conecta el botón "Crear reclamo" con el controlador.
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

            // Crea el reclamo y actualiza la tabla.
            controller.createComplaint(id, clientName, serviceType, description);
            form.clearFields();
            refreshTable();
            JOptionPane.showMessageDialog(this,
                    "¡Reclamo creado correctamente!",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    // Cambia el estado del reclamo seleccionado.
    private void changeState(String action) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Por favor selecciona un reclamo de la tabla.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Complaint complaint = tableModel.getComplaintAt(selectedRow);
        TransitionResult result = controller.changeState(complaint, action);
        refreshTable();
        showResult(result, "Cambio de estado");
    }

    // Asigna un agente al reclamo seleccionado.
    private void assignAgent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Por favor selecciona un reclamo de la tabla.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String agentName = JOptionPane.showInputDialog(this,
                "Ingresa el nombre del agente:",
                "Asignar agente", JOptionPane.PLAIN_MESSAGE);

        if (agentName != null && !agentName.trim().isEmpty()) {
            Complaint complaint = tableModel.getComplaintAt(selectedRow);
            TransitionResult result = controller.assignAgent(complaint, agentName.trim());
            refreshTable();
            showResult(result, "Asignación de agente");
        }
    }

    // Muestra el resultado con el tipo de diálogo adecuado: éxito o advertencia.
    private void showResult(TransitionResult result, String title) {
        int type = result.isSuccess() ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE;
        JOptionPane.showMessageDialog(this, result.getMessage(), title, type);
    }

    // Refresca la tabla con la lista actual de reclamos.
    private void refreshTable() {
        tableModel.refresh(controller.getAllComplaints());
    }
}
