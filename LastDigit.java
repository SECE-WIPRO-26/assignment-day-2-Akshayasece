package DayTwo;

public class LastDigit {
    static int getLastDigit(int num) {
        num = Math.abs(num);
        return num % 10;
    }

    public static void main(String[] args) {
        System.out.println(getLastDigit(197));   
        System.out.println(getLastDigit(-197));  
    }
}

