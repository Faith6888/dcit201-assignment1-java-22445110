//Student Name - Faith Haruna
//Student ID - 22445110
//Question 1

public class WalletTest {
    public static void main(String [] args){
        MoMoWallet first = new MoMoWallet("Faith", "0246785511", "1567");
        MoMoWallet second = new MoMoWallet("John", "0234561111", "1838");

        System.out.println("Valid deposit of 8000: " + first.deposit(8000));
        System.out.println("Invalid deposit of -100: " + first.deposit(-100));
        System.out.println("A withdrawal made with a wrong pin: "+ first.withdraw(1000, "1234"));
        System.out.println("Withdraw 1000: "+ first.withdraw(1000, "1567"));
        System.out.println("Transfer 600 to John: "+first.transfer(second, 600, "1567"));
        System.out.println("The second person withdraws 900 (this is more than the available balance):"
            + second.withdraw(900, "1838")
        );
        System.out.println("The first person withdraws 4000(past the given daily limit): " +
            first.withdraw(4000, "1567")
        );
        System.out.println("Change PIN: " + first.changePin("1567", "1234"));

        try {
            new MoMoWallet("Yaw", "12345", "1111");
            System.out.println("Invalid phone number was accepted");
        }
        catch (IllegalArgumentException e){
            System.out.println("Caught : " + e.getMessage());

        }

        System.out.println(first);
        System.out.println(second);

    }
}