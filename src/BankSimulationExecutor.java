import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BankSimulationExecutor {
	private static class BankAccount {
		private int balance = 1000;
		private final List<String> transactionLog = new ArrayList<>();

		public synchronized void deposit(int amount) {
			balance += amount;
			String message = "Deposited " + amount + ", Balance: " + balance;
			transactionLog.add(message);
			System.out.println(message);
		}

		public synchronized void withdraw(int amount) {
			String message;
			if (balance >= amount) {
				balance -= amount;
				message = "Withdrawn " + amount + ", Balance: " + balance;
			} else {
				message = "Insufficient funds for " + amount;
			}

			transactionLog.add(message);
			System.out.println(message);
		}

		public int getBalance() {
			return balance;
		}

		public List<String> getTransactionLog() {
			return new ArrayList<>(transactionLog);
		}
	}

	private static class Customer implements Runnable {
		private final BankAccount account;
		private final String action;
		private final int amount;

		public Customer(BankAccount account, String action, int amount) {
			this.account = account;
			this.action = action;
			this.amount = amount;
		}

		@Override
		public void run() {
			if (action.equals("deposit")) {
				account.deposit(amount);
			} else if (action.equals("withdraw")) {
				account.withdraw(amount);
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {
		BankAccount account = new BankAccount();
		ExecutorService executor = Executors.newFixedThreadPool(2);

		executor.submit(new Customer(account, "deposit", 500));
		executor.submit(new Customer(account, "withdraw", 700));
		executor.submit(new Customer(account, "withdraw", 600));

		executor.shutdown();
		if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
			executor.shutdownNow();
		}

		System.out.println("Final Balance: " + account.getBalance());
		System.out.println("Transaction count: " + account.getTransactionLog().size());
	}
}
