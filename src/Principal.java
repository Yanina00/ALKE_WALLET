import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
	System.out.println("$$$$****BILLETERA VIRTUAL****$$$$\n");	
	Scanner leerTeclado = new Scanner (System.in);
	Cuenta usuario1 = new Cuenta ();
	
	System.out.println("Ingrese su número de cuenta: ");
	int numeroCuenta =  leerTeclado.nextInt();
	System.out.println("Ingrese su nombre: ");
	String nombreUsuario = leerTeclado.next();
	System.out.println("Ingrese su saldo:  ");
	double saldo = leerTeclado.nextDouble();
	
	System.out.println("\n");
	
	usuario1.setNumeroCuenta(numeroCuenta);
	usuario1.setNombreUsuario(nombreUsuario);
	usuario1.setSaldo(saldo);
	
	
	usuario1.mostrarInformacion();

	System.out.println("Ingrese el monto a depositar:");
	double montoDeposito = leerTeclado.nextDouble();

	usuario1.depositarDinero(montoDeposito);

	usuario1.saldoActual();
	
	System.out.println("Ingrese el monto a retirar:");
	double montoRetiro = leerTeclado.nextDouble();

	usuario1.retirarDinero(montoRetiro);

	usuario1.saldoActual();
	
	System.out.println("Ingrese el valor de la moneda a convertir:");
	usuario1.convertirMoneda();

	}

}
