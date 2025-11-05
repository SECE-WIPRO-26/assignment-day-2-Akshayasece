package DayTwo;

public class IsOdd {
    static int isOdd(int num) {
        if (num != 0 && num % 2 != 0)
            return 2;
        else
            return 1;
    }

    public static void main(String[] args) {
        System.out.println(isOdd(5));   
        System.out.println(isOdd(-4));  
        System.out.println(isOdd(0));   
    }
}

