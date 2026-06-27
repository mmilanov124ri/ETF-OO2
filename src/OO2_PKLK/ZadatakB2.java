package OO2_PKLK;

interface Operation {
    boolean accept(int number);
}

class DivisibleByNumber implements Operation{
    private int divisor;

    public DivisibleByNumber(int divisor){
        this.divisor = divisor;
    }

    @Override
    public boolean accept(int number) {
        return number % divisor == 0;
    }
}




public class ZadatakB2 {
    public static void main(String[] args) {
        int[] numbers = {12,14,20,22,24,28,31,42,44,50,60};

        Operation divisibleBy2 = new DivisibleByNumber(2);
        Operation divisibleBy3 = new DivisibleByNumber(3);

        Operation evenDigitsum = number -> {
            int n = Math.abs(number);
            int sum = 0;

            while(n>0){
                sum += n%10;
                n /= 10;
            }

            return sum % 2 == 0;
        };
        for(int number : numbers){
            if(divisibleBy2.accept(number) && divisibleBy3.accept(number) && evenDigitsum.accept(number)){
                System.out.println(number);
            }
        }


    }
}
