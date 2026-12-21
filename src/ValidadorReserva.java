// TODO 1 (Alta Cohesion): Implementar la validacion exclusiva de datos de una Reserva.
// Debe retornar true solo cuando reserva != null, huesped no este vacio y noches > 0.
public class ValidadorReserva {
    public boolean esValida(Reserva reserva) {
        if (reserva == null) {
            return false;
        }
        String huesped = reserva.getHuesped();
        return huesped != null && !huesped.trim().isEmpty() && reserva.getNoches() > 0;
    }
}
