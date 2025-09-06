package banco; 

public class Programa {

	public static void main(String[] args) {
		
		Conta conta1 = new Conta();
		conta1.titular = "Gabriel Tomaz";
		conta1.saldo = 10000;
		conta1.limite = 1000;
		conta1.numero = 1;
		
/*		System.out.println("Saldo atual: " + conta1.saldo);
		conta1.saca(200);
		System.out.println("Saldo atual depois do saque: " + conta1.saldo);
		conta1.deposita(15);
		System.out.println("Saldo atual depois do depósito: " + conta1.saldo); */
		// boolean consegui = conta1.saca(20000);
		if(conta1.saca(20000)) {
			System.out.println("Consegui sacar!");
		} else {
			System.out.println("Não consegui sacar!");
		}
		/* Conta conta2 = new Conta();
		conta2.titular = "Gabriella Izidoro";
		conta2.saldo = 5000;
		conta2.limite = 500;
		conta2.numero = 2; */
		/* Conta conta2 = conta1;
		conta2.deposita(200);
		conta1.deposita(200); */
		Conta conta2 = new Conta();
		conta2.saldo = 1000;
		conta2.titular = "Fabão";
		conta2.transferePara(conta1, 200);
		
		System.out.println("O saldo da conta " + conta1.titular + " é " + conta1.saldo);
		
	}
}
