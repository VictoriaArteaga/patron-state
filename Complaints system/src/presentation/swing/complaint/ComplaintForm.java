package presentation.swing.complaint;

import presentation.swing.UITheme;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

// Formulario para crear un nuevo reclamo de servicio de internet.
public class ComplaintForm extends JPanel {

    // Campos del formulario.
    private final JTextField idField;
    private final JTextField clientNameField;
    private final JComboBox<String> serviceTypeCombo;
    private final JTextArea descriptionArea;
    private final JButton createButton;

    public ComplaintForm() {
        setLayout(new GridBagLayout());
        setBackground(UITheme.SURFACE);
        setBorder(UITheme.titledPanel("Nuevo reclamo"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Campo: identificador del reclamo.
        gbc.gridx = 0; gbc.gridy = 0;
        add(buildLabel("ID:"), gbc);
        gbc.gridx = 1;
        idField = buildTextField();
        add(idField, gbc);

        // Campo: nombre del cliente.
        gbc.gridx = 0; gbc.gridy = 1;
        add(buildLabel("Nombre del cliente:"), gbc);
        gbc.gridx = 1;
        clientNameField = buildTextField();
        add(clientNameField, gbc);

        // Campo: tipo de servicio de internet.
        gbc.gridx = 0; gbc.gridy = 2;
        add(buildLabel("Tipo de servicio:"), gbc);
        gbc.gridx = 1;
        String[] services = {"Fibra óptica", "Cable", "WiFi", "Datos móviles"};
        serviceTypeCombo = new JComboBox<>(services);
        serviceTypeCombo.setFont(UITheme.FONT_BASE);
        serviceTypeCombo.setBackground(UITheme.SURFACE);
        add(serviceTypeCombo, gbc);

        // Campo: descripción del problema (área de texto multilinea).
        gbc.gridx = 0; gbc.gridy = 3;
        add(buildLabel("Descripción:"), gbc);
        gbc.gridx = 1;
        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(UITheme.FONT_BASE);
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setBorder(BorderFactory.createLineBorder(UITheme.BORDER, 1));
        add(descScroll, gbc);

        // Botón principal: crea el reclamo (acento verde por ser acción positiva).
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(14, 6, 6, 6);
        createButton = UITheme.primaryButton("Crear reclamo", UITheme.GREEN);
        add(createButton, gbc);
    }

    // Construye una etiqueta con la tipografía y color del tema.
    private JLabel buildLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UITheme.FONT_BOLD);
        label.setForeground(UITheme.TEXT_PRIMARY);
        return label;
    }

    // Construye un campo de texto con bordes y padding consistentes.
    private JTextField buildTextField() {
        JTextField field = new JTextField(20);
        field.setFont(UITheme.FONT_BASE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER, 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
        return field;
    }

    // --- Accesores para obtener los valores ingresados en el formulario ---

    public String getIdValue() {
        return idField.getText().trim();
    }

    public String getClientNameValue() {
        return clientNameField.getText().trim();
    }

    public String getServiceTypeValue() {
        return (String) serviceTypeCombo.getSelectedItem();
    }

    public String getDescriptionValue() {
        return descriptionArea.getText().trim();
    }

    public JButton getCreateButton() {
        return createButton;
    }

    // Limpia todos los campos del formulario después de crear un reclamo.
    public void clearFields() {
        idField.setText("");
        clientNameField.setText("");
        serviceTypeCombo.setSelectedIndex(0);
        descriptionArea.setText("");
    }
}
