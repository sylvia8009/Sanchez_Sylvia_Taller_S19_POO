import java.util.Locale;

// TODO 4 (Bajo Acoplamiento por Constructor): Validar usando validador y notificar usando notificacion.
// Si no es valida, retornar "Reserva invalida: " + reserva.getCodigo().
// Si es valida, retornar notificacion.enviar(codigo + " - " + huesped + " ($" + total con 2 decimales + ")").
public class GestorReservas {
    private final ValidadorReserva validador;
    private final ServicioNotificacion notificacion;

    public GestorReservas(ValidadorReserva validador, ServicioNotificacion notificacion) {
        this.validador = validador;
        this.notificacion = notificacion;
    }

    public String procesar(Reserva reserva) {
        if (reserva == null) {
            return "Reserva invalida: SIN_CODIGO";
        }
        if (!validador.esValida(reserva)) {
            return "Reserva invalida: " + reserva.getCodigo();
        }
        String detalle = String.format(
                Locale.US,
                "%s - %s ($%.2f)",
                reserva.getCodigo(),
                reserva.getHuesped(),
                reserva.calcularTotal()
        );
        return notificacion.enviar(detalle);
    }
}
