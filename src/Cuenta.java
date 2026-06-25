import java.util.Scanner;

public class Cuenta implements Operaciones {

//creamos atributos en este caso los datos de la persona a que usara la billetera

	private int numeroCuenta;
	private String nombreUsuario;
	private double saldo ;
	private String tipoMoneda;

	//creamos los constructores usando source cosntructores sin parametros
	
	public Cuenta() {
		super();
		this.numeroCuenta = 0;
		this.nombreUsuario = "";
		this.saldo = 0.0;
		this.tipoMoneda = "";
	}
//creamos constructores con parametros usando source

	public Cuenta(int numeroCuenta, String nombreUsuario, double saldo, String tipoMoneda) {
		super();
		this.numeroCuenta = numeroCuenta;
		this.nombreUsuario = nombreUsuario;
		this.saldo = saldo;
		this.tipoMoneda = tipoMoneda;
		}
	
	//ahora agregamos los getter and setters igualmente usando source

	public int getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(int numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public String getTipoMoneda() {
		return tipoMoneda;
	}

	public void setTipoMoneda(String tipoMoneda) {
		this.tipoMoneda = tipoMoneda;
	}	

// creamos metodos personalizados
	
	public void mostrarInformacion() {
         System.out.println("Su número de cuenta es    :"+ this.numeroCuenta);
         System.out.println("Su nombre de usuario es   :"+ this.nombreUsuario);
         System.out.println("Su saldo disponible es    :"+ this.saldo);
         
         }
 
	//creamos los metodos 
	//metodo para depositar dinero usando la variable saldo mas el monto a depositar
	@Override
	public boolean depositarDinero (double monto) {
		saldo = saldo + monto;
		System.out.println("Depósito realizado correctamente.");
		System.out.println("Nuevo saldo: " + saldo);
		return false;
	}
	//retiramos dinero usando parametros para que sea positivo
	@Override
	public boolean retirarDinero(double monto) {
		if (monto <= saldo) {
	        saldo -= monto;
	        System.out.println("Retiro realizado correctamente");
	        System.out.println("Nuevo saldo: " + saldo);
	        return true;
	    } else {
	        System.out.println("Saldo insuficiente");
	        return false;
	    }
	}
	@Override
	public void saldoActual() {
		System.out.println("su saldo actual es :"+ saldo);
		}
	
	

	@Override
	public void convertirMoneda() {

	    System.out.println("Seleccione la moneda:");
	    System.out.println("1. Dólar");
	    System.out.println("2. Euro");

	    Scanner leer = new Scanner(System.in);
	    int opcion = leer.nextInt();

	    if (opcion == 1) {

	        double saldoDolar = saldo / 950;
	        System.out.println("Su saldo en dólares es: " + saldoDolar);

	    } else if (opcion == 2) {

	        double saldoEuro = saldo / 1100;
	        System.out.println("Su saldo en euros es: " + saldoEuro);

	    } else {

	        System.out.println("Opción no válida");

	    }
	}
	}
		
	
	

	
	



