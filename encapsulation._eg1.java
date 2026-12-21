class BankAcc{
    private double balance;
        public void deposit(double amnt){
            if(amnt>0){
                balance =balance+amnt;
                System.out.println("Amount deposited:" +amnt);
            }else{
                System.out.println("Invalid deposit amount");
            }
        }
        
        public void withdraw(double amnt){
            if(amnt>0 && amnt<=balance){
                balance = balance - amnt;
                System.out.println("Amount withdrawn:" + amnt);
            }else{
                System.out.println("Insufficent amount");
            }
        }

        public void displayBalance(){
            System.out.println("Current Balance:" + balance);
        }

        public static void main(String[] args){
            BankAcc acc = new BankAcc();
            acc.deposit(5000);
            acc.withdraw(2000);
            acc.displayBalance();
        }
        
    
}