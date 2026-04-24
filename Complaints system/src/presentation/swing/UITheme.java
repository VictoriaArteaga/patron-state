package presentation.swing;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

// Paleta y estilos reutilizables.
// La aplicación soporta dos temas: LIGHT (por defecto) y DARK.
// Los colores de acento (azul, amarillo, verde, morado, rosado, rojo) son compartidos;
// solo cambian los tonos de superficie y texto entre un modo y otro.
public final class UITheme {

    // --- Colores de acento (compartidos entre modo claro y oscuro) ---
    public static final Color BLUE   = new Color(0x3B82F6);
    public static final Color YELLOW = new Color(0xEAB308);
    public static final Color GREEN  = new Color(0x10B981);
    public static final Color PURPLE = new Color(0x8B5CF6);
    public static final Color PINK   = new Color(0xEC4899);
    public static final Color RED    = new Color(0xEF4444);

    // --- Tipografías ---
    public static final Font FONT_BASE   = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BOLD   = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 20);

    // --- Paleta en modo claro (por defecto) ---
    public static final UITheme LIGHT = new UITheme(
            new Color(0xF4F6FA), // background
            new Color(0xFFFFFF), // surface
            new Color(0xCBD5E1), // border
            new Color(0x1E293B), // textPrimary
            new Color(0xDBEAFE), // tableSelection
            new Color(0xF1F5F9)  // tableAlt (fila alterna)
    );

    // --- Paleta en modo oscuro ---
    public static final UITheme DARK = new UITheme(
            new Color(0x0F172A), // background
            new Color(0x1E293B), // surface
            new Color(0x334155), // border
            new Color(0xE2E8F0), // textPrimary
            new Color(0x1E3A8A), // tableSelection
            new Color(0x111827)  // tableAlt (fila alterna)
    );

    // --- Campos de la paleta (dependen del tema activo) ---
    public final Color background;
    public final Color surface;
    public final Color border;
    public final Color textPrimary;
    public final Color tableSelection;
    public final Color tableAlt;

    private UITheme(Color background, Color surface, Color border,
                    Color textPrimary, Color tableSelection, Color tableAlt) {
        this.background = background;
        this.surface = surface;
        this.border = border;
        this.textPrimary = textPrimary;
        this.tableSelection = tableSelection;
        this.tableAlt = tableAlt;
    }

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

    // Construye un borde titulado con la tipografía y colores del tema dado.
    // El parámetro titleAccent permite destacar el título del panel con un color de acento.
    public static Border titledPanel(String title, UITheme theme, Color titleAccent) {
        TitledBorder titled = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(theme.border, 1, true),
                title
        );
        titled.setTitleFont(FONT_TITLE);
        titled.setTitleColor(titleAccent);
        return BorderFactory.createCompoundBorder(
                titled,
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
    }
}
