public class InsufficientFundsException extends Exception{
    private double shortfall;
    public InsufficientFundsException(double shortfall){
        super(String.format("insufficient funds. short by $%.2f"));
        this.shortfall=shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}
