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
import javax.swing.text.JTextComponent;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

// Formulario para crear un nuevo reclamo de servicio de internet.
// Sus colores se re-aplican vía applyTheme cada vez que cambia el modo claro/oscuro.
public class ComplaintForm extends JPanel {

    // Etiquetas (se guardan como referencias para poder repintarlas).
    private final JLabel idLabel;
    private final JLabel clientLabel;
    private final JLabel serviceLabel;
    private final JLabel descriptionLabel;

    // Campos del formulario.
    private final JTextField idField;
    private final JTextField clientNameField;
    private final JComboBox<String> serviceTypeCombo;
    private final JTextArea descriptionArea;
    private final JScrollPane descriptionScroll;
    private final JButton createButton;

    public ComplaintForm() {
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Campo: identificador del reclamo.
        idLabel = buildLabel("ID:");
        gbc.gridx = 0; gbc.gridy = 0; add(idLabel, gbc);
        gbc.gridx = 1;
        idField = buildTextField();
        add(idField, gbc);

        // Campo: nombre del cliente.
        clientLabel = buildLabel("Nombre del cliente:");
        gbc.gridx = 0; gbc.gridy = 1; add(clientLabel, gbc);
        gbc.gridx = 1;
        clientNameField = buildTextField();
        add(clientNameField, gbc);

        // Campo: tipo de servicio de internet.
        serviceLabel = buildLabel("Tipo de servicio:");
        gbc.gridx = 0; gbc.gridy = 2; add(serviceLabel, gbc);
        gbc.gridx = 1;
        String[] services = {"Fibra óptica", "Cable", "WiFi", "Datos móviles"};
        serviceTypeCombo = new JComboBox<>(services);
        serviceTypeCombo.setFont(UITheme.FONT_BASE);
        add(serviceTypeCombo, gbc);

        // Campo: descripción del problema (área multilínea).
        descriptionLabel = buildLabel("Descripción:");
        gbc.gridx = 0; gbc.gridy = 3; add(descriptionLabel, gbc);
        gbc.gridx = 1;
        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(UITheme.FONT_BASE);
        descriptionScroll = new JScrollPane(descriptionArea);
        add(descriptionScroll, gbc);

        // Botón principal: acción positiva, en verde.
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(14, 6, 6, 6);
        createButton = UITheme.primaryButton("Crear reclamo", UITheme.GREEN);
        add(createButton, gbc);
    }

    // Aplica la paleta indicada a todos los componentes del formulario.
    public void applyTheme(UITheme theme) {
        setBackground(theme.surface);
        setBorder(UITheme.titledPanel("Nuevo reclamo", theme, UITheme.PURPLE));

        for (JLabel label : new JLabel[]{idLabel, clientLabel, serviceLabel, descriptionLabel}) {
            label.setForeground(theme.textPrimary);
        }

        styleTextComponent(idField, theme);
        styleTextComponent(clientNameField, theme);
        styleTextComponent(descriptionArea, theme);

        serviceTypeCombo.setBackground(theme.surface);
        serviceTypeCombo.setForeground(theme.textPrimary);

        descriptionScroll.setBorder(BorderFactory.createLineBorder(theme.border, 1));
        descriptionScroll.getViewport().setBackground(theme.surface);
    }

    // Construye una etiqueta con la tipografía del tema.
    private JLabel buildLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(UITheme.FONT_BOLD);
        return label;
    }

    // Construye un campo de texto con padding interior (los colores se aplican en applyTheme).
    private JTextField buildTextField() {
        JTextField field = new JTextField(20);
        field.setFont(UITheme.FONT_BASE);
        return field;
    }

    // Aplica fondo, color de texto y borde a cualquier componente de texto.
    private void styleTextComponent(JTextComponent component, UITheme theme) {
        component.setBackground(theme.surface);
        component.setForeground(theme.textPrimary);
        component.setCaretColor(theme.textPrimary);
        component.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(theme.border, 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));
    }

    // --- Accesores a los valores del formulario ---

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

    // Limpia todos los campos después de crear un reclamo.
    public void clearFields() {
        idField.setText("");
        clientNameField.setText("");
        serviceTypeCombo.setSelectedIndex(0);
        descriptionArea.setText("");
    }
}
