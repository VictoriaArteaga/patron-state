package domain.complaint;

// Resultado inmutable de una acción del patrón State sobre un reclamo.
// Permite a cada estado concreto comunicar al caller si la acción fue válida
// y con qué mensaje, sin recurrir a System.out.
public final class TransitionResult {

    private final boolean success;
    private final String message;

    private TransitionResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Crea un resultado exitoso con un mensaje descriptivo.
    public static TransitionResult success(String message) {
        return new TransitionResult(true, message);
    }

    // Crea un resultado fallido indicando la razón del rechazo.
    public static TransitionResult failure(String message) {
        return new TransitionResult(false, message);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
