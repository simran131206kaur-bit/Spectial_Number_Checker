import java.util.Scanner;
public class NumberCategories 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        sc.close();
      
        boolean found = false;
        if (isNiven(num)) 
        {
            System.out.println(num + " is a Niven (Harshad) Number");
            found = true;
        }
        if (isArmstrong(num)) 
        {
            System.out.println(num + " is an Armstrong Number");
            found = true;
        }
        if (isPalindrome(num)) 
        {
            System.out.println(num + " is a Palindrome Number");
            found = true;
        }
        if (isComposite(num)) 
        {
            System.out.println(num + " is a Composite Number");
            found = true;
        }
        if (isAutomorphic(num)) 
        {
            System.out.println(num + " is an Automorphic Number");
            found = true;
        }
        if (isHappy(num)) 
        {
            System.out.println(num + " is a Happy Number");
            found = true;
        }
        if (isSpy(num)) 
        {
            System.out.println(num + " is a Spy Number");
            found = true;
        }
        if (isNeon(num)) 
        {
            System.out.println(num + " is a Neon Number");
            found = true;
        }
        if (isDuck(num)) 
        {
            System.out.println(num + " is a Duck Number");
            found = true;
        }

        if (!found) 
            System.out.println(num + " does not belong to any of the given special number categories.");
    }

    static boolean isNiven(int num) // Nevin Number
    { // Number is divisible by sum of its digits (eg. 18)
        int sum = 0, temp = num;
        while (temp > 0) 
        {
            sum += temp % 10;
            temp /= 10;
        }
        return num % sum == 0;
    }

    static boolean isArmstrong(int num) // Armstrong Number
    { // Number is equal to the number of its digits raised to the power of the number of digits in the number (eg. 153)
        int temp = num, digits = String.valueOf(num).length();
        int sum = 0;
        while (temp > 0) 
        {
            int r = temp % 10;
            sum += Math.pow(r, digits);
            temp /= 10;
        }
        return sum == num;
    }

    static boolean isPalindrome(int num) // Palindrome Number
    { // Reverse of the numebr is equal to the origional number (eg. 121)
        int rev = 0, temp = num;
        while (temp > 0) 
        {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }
        return rev == num;
    }

    static boolean isComposite(int num) // Composite Number
    { // Number having more than two factors (eg. 18)
        if (num <= 3) 
          return false; // 1, 2, 3 are not composite
        for (int i = 2; i <= (num / 2); i++)
            if (num % i == 0)
                return true;
        return false;
    }

    static boolean isAutomorphic(int num) // Automorphic Number
    { // Number whose square ends with the sam edigits as the origional number (eg. 25)
        long sq = (long) num * num;
        return String.valueOf(sq).endsWith(String.valueOf(num));
    }
  
    static boolean isHappy(int num) // Happy Number
    { // repeatedly replacing a numebr by the sum of it's digits eventually resulting in 1 (eg. 19)
        int slow = num, fast = num;
        do {
            slow = sumOfSquares(slow);
            fast = sumOfSquares(sumOfSquares(fast));
        } while (slow != fast);
        return slow == 1;
    }

    static int sumOfSquares(int n) // Sum of square of digits of a number
    { // Additional function created to reduce the code length and complexity of isHappy function.
        int sum = 0;
        while (n > 0) 
        {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }
        return sum;
    }

    static boolean isSpy(int num) // Spy Number
    { // Sum of digits of a number is equal to the product of digits of that number (eg. 123)
        int sum = 0, prod = 1, temp = num;
        while (temp > 0) 
        {
            int r = temp % 10;
            sum += r;
            prod *= r;
            temp /= 10;
        }
        return sum == prod;
    }

    static boolean isNeon(int num) // Neom Number
    { // Number whose square's digits sum is equal to the origional number (eg. 9)
        int sq = num * num;
        int sum = 0;
        while (sq > 0) 
        {
            sum += sq % 10;
            sq /= 10;
        }
        return sum == num;
    }

    static boolean isDuck(int num) // Duck Number
    { // Number containing zero but not at 0th index (eg. 108)
        String s = String.valueOf(num);
        return s.indexOf('0') > 0; // contains zero but not at first position
    }
}
