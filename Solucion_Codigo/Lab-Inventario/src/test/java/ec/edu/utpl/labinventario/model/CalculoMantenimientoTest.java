package ec.edu.utpl.labinventario.model;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculoMantenimientoTest {
    @Test
    void calculaMantenimientoHardware() {
        Activo activo = new Hardware(0, "HW-100", "PC", "Dell", "7090", "Lab 1",
                EstadoActivo.OPERATIVO, LocalDate.of(2025, 1, 10), 1000, "Intel i7", 16);
        assertEquals(88.0, activo.calcularCostoMantenimiento(), 0.001);
    }

    @Test
    void calculaMantenimientoPeriferico() {
        Activo activo = new Periferico(0, "PF-100", "Monitor", "LG", "24MP", "Lab 1",
                EstadoActivo.OPERATIVO, LocalDate.of(2025, 1, 10), 200, "Monitor", "HDMI");
        assertEquals(10.0, activo.calcularCostoMantenimiento(), 0.001);
    }

    @Test
    void calculaMantenimientoLicencia() {
        Activo activo = new LicenciaSoftware(0, "LS-100", "IDE", "JetBrains", "Ultimate", "Lab 2",
                EstadoActivo.OPERATIVO, LocalDate.of(2025, 1, 10), 500, "JetBrains", 20);
        assertEquals(100.0, activo.calcularCostoMantenimiento(), 0.001);
    }
}
