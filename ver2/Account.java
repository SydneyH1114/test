package ver2;

public class Account {
	private double balance;
    private String name;

    
    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
    
    public Account(double balance) {
        this("Unknown", balance);
    }
// New Comment for balance
    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0) {
            balance -= amount;
        }
    }

    public void mergeAccount(Account a) {
        if (this.getName().equals(a.getName())) {
            this.balance += a.getBalance();
        }
    }

    @Override
    public String toString() {
        String msg = "name=" + name + ", balance=$" + balance;
        return msg;
	
	
		}
	}
			