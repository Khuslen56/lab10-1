public class BankSimulationUnsafe {
	private static class BankAccount {
		private int balance = 1000;

		public void deposit(int amount) {
			int currentBalance = balance;
			pause();
			balance = currentBalance + amount;
			System.out.println("Deposited " + amount + ", Balance: " + balance);
		}

		public void withdraw(int amount) {
			int currentBalance = balance;
			pause();
			if (currentBalance >= amount) {
				balance = currentBalance - amount;
				System.out.println("Withdrawn " + amount + ", Balance: " + balance);
			} else {
				System.out.println("Insufficient funds for " + amount);
			}
		}

		public int getBalance() {
			return balance;
		}

		private void pause() {
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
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
		Thread[] customers = new Thread[3];

		customers[0] = new Thread(new Customer(account, "deposit", 500));
		customers[1] = new Thread(new Customer(account, "withdraw", 700));
		customers[2] = new Thread(new Customer(account, "withdraw", 600));

		for (Thread t : customers) {
			t.start();
		}

		for (Thread t : customers) {
			t.join();
		}

		System.out.println("Final Balance: " + account.getBalance());
	}
}
