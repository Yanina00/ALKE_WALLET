import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class cuentaTest {

	@Test
	public void testDepositarDinero() {

	    Cuenta cuenta = new Cuenta(1, "Yanina", 1000, "CLP");
	    cuenta.depositarDinero(500);
	    assertEquals(1500, cuenta.getSaldo(), 0.01);
	}

	@Test
	public void testRetirarDinero() {

	    Cuenta cuenta = new Cuenta(1, "Yanina", 1000, "CLP");
	    cuenta.retirarDinero(500);
	    assertEquals(500, cuenta.getSaldo(), 0.01);
	}
	@Test
	public void testRetiroSaldoInsuficiente() {

	    Cuenta cuenta = new Cuenta(1, "Yanina", 1000, "CLP");
	    boolean resultado = cuenta.retirarDinero(2000);

	    assertFalse(resultado);
	}
	
}

