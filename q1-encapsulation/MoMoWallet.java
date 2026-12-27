//Student Name - Faith Haruna
//Student ID - 22445110
//Question 1
public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    private static final double DAILY_LIMIT = 5000.0;


    public MoMoWallet(String ownerName, 
        String phoneNumber, 
        String pin
        )
    {
        checkPhoneNumber(phoneNumber);
        checkPin(pin);

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
}
    public String getOwnerName(){
        return ownerName;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public double getBalance(){
        return balance;
    }
    public double getWithdrawnToday(){
        return withdrawnToday;
    }
    public int getTransactionCount(){
        return transactionCount;
    }
    public String getMaskedPhone(){
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    public boolean deposit(double amount){
        if (amount<= 0){
            return false;
        }
        balance += amount;
        transactionCount ++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin){
        if (amount <= 0){
            return false;
        }
        if (!pin.equals(enteredPin)){
            return false;
        }
        if (amount > balance){
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount ++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String enteredPin){
        if (to == null || to == this){
            return false;
        }
        if (!withdraw(amount, enteredPin)){
            return false;
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin){
        if(!pin.equals(oldPin)){
            return false;
        }
        if(!isValidPin(newPin)){
            return false;
        }
        pin = newPin;
        return true;
    }

    @Override 
    public String toString(){
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);

    }

    private static void checkPhoneNumber(String phoneNumber){
        if(phoneNumber == null || !phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");

        }
    }

    private static void checkPin(String pin){
        if (!isValidPin(pin)){
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
    }

    private static boolean isValidPin(String pin){
        return pin != null && pin.matches("\\d{4}");
    }
}