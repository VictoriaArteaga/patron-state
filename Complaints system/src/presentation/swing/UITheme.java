package presentation.swing;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

// Paleta y estilos reutilizables para darle un aspecto profesional en modo claro,
// con acentos en verde, azul y fucsia.
public final class UITheme {

    private UITheme() {
        // Clase utilitaria: no debe instanciarse.
    }

    // --- Colores base (superficies y texto) ---
    public static final Color BACKGROUND = new Color(0xF4F6FA);
    public static final Color SURFACE = new Color(0xFFFFFF);
    public static final Color BORDER = new Color(0xCBD5E1);
    public static final Color TEXT_PRIMARY = new Color(0x1E293B);
    public static final Color TEXT_ON_DARK = new Color(0xE0E7FF);
    public static final Color TABLE_SELECTION = new Color(0xDBEAFE);

    // --- Colores de acento (botones y resaltes) ---
    public static final Color BLUE = new Color(0x1D4ED8);
    public static final Color GREEN = new Color(0x059669);
    public static final Color FUCHSIA = new Color(0xC026D3);

    // --- Tipografías ---
    public static final Font FONT_BASE = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 20);

    // Construye un botón plano con fondo de color y texto blanco.
    public static JButton primaryButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setBackground(background);
        button.setForeground(Color.WHITE);
        button.setFont(FONT_BOLD);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        return button;
    }

    // Construye un borde titulado con la tipografía y colores del tema.
    public static Border titledPanel(String title) {
        TitledBorder titled = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                title
        );
        titled.setTitleFont(FONT_TITLE);
        titled.setTitleColor(BLUE);
        // Se agrega un padding interior para que los componentes no queden pegados al borde.
        return BorderFactory.createCompoundBorder(
                titled,
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
    }
}
