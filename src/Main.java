import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static int passcheck(String pass){
        int score =0;
        boolean hasChars = pass.matches(".*[^A-Za-z0-9].*");
        boolean hasUpper = pass.matches(".*[A-Z].*");
        boolean hasLower = pass.matches(".*[a-z].*");
        int length = pass.length();
        if (length>=8){
            score +=3;
        } else if (length>=6) {
            score+=2;
        }
        if(hasChars){
            score+=2;
        }
        if(hasLower&&hasUpper){
            score+=3;
        }
        return score;
    }
    static ArrayList<String> longest(ArrayList<String> arr_lngst){
        ArrayList<String> arr_longest_Q1 = new ArrayList<>();
        int longest = arr_lngst.getFirst().length();
        for(String word : arr_lngst){
            if (longest<word.length()){
                longest = word.length();
            }
        }
        for (String word : arr_lngst){
            if (word.length()==longest){
                arr_longest_Q1.add(word);
            }
        }
        return arr_longest_Q1;
    }
    static int counter(ArrayList<Integer> arr,int checking){
        int counter = 0;
        for (int index : arr){
            if (index==checking){
                counter++;
            }
        }
        return counter;
    }
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

    }
    static int random(int min, int max) {
        Random rand = new Random();
        return rand.nextInt((max - min) + 1) + min;
    }
    static void fibonacci(int terms){
        int first =0;
        int second=1;

        for (int i = 0; i < terms; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
///        Q1.Write a program to find all of the longest word in a given dictionary.

        ArrayList<String> arr_Q1 = new ArrayList<>();
        arr_Q1.add("cat");
        arr_Q1.add("dog");
        arr_Q1.add("red");
        arr_Q1.add("is");
        arr_Q1.add("am");
        int longest = arr_Q1.getFirst().length();
        int size = arr_Q1.size();
        ArrayList<String> arr_longest_Q1 = longest(arr_Q1);
        System.out.println(arr_longest_Q1);

///        Q2. Write a program that displays the number of occurrences of an element in the array.

        ArrayList<Integer> arr_Q2 = new ArrayList<>();
        arr_Q2.add(1);
        arr_Q2.add(1);
        arr_Q2.add(1);
        arr_Q2.add(3);
        arr_Q2.add(3);
        arr_Q2.add(5);
        System.out.println(arr_Q2);
            System.out.println("please enter a number to check its number of occurrences : ");
            int check_Q2 = sc.nextInt();
            int counter = counter(arr_Q2,check_Q2);
        System.out.println(check_Q2+" occurs "+counter+" Times ");

///        Q3.Write a program to find the k largest elements in a given array. Elements in the array can be in
///        any order.

        ArrayList<Integer> arr_Q3 = new ArrayList<>();
        arr_Q3.add(1);
        arr_Q3.add(4);
        arr_Q3.add(17);
        arr_Q3.add(7);
        arr_Q3.add(25);
        arr_Q3.add(3);
        arr_Q3.add(100);
        System.out.println(arr_Q3);
        System.out.println("please enter a number :");
        int topK_Q3 = sc.nextInt();
        arr_Q3.sort(Collections.reverseOrder());
        System.out.print(topK_Q3+" largest elements of the said array are: ");
        for (int i= 0;i<topK_Q3;i++) {
            System.out.print(arr_Q3.get(i) + " ");
        }


///        Q4. Create a method to reverse an array of integers. Implement the method without creating a new
///                array

            int [] arr_Q4 = {5,4,3,2,1};
        System.out.println("\nthe original array :");
        for(int or : arr_Q4){
            System.out.print(" "+or);
        }
            reverse(arr_Q4);
        System.out.println("\nthe array after reverse :");
            for(int ai : arr_Q4){
                System.out.print(" "+ai);
            }

///        5. Write a menu driven Java program with following option:
        boolean exit_Q5 = true;
        ArrayList<Integer> arr_Q5 = new ArrayList<>();
        while (exit_Q5) {
            System.out.println("1 to add new elements to the array : ");
            System.out.println("2 to display all the elements ");
            System.out.println("3 to search for an element ");
            System.out.println("4 to sort the array ");
            System.out.println("5 to Exit");
            int choise_Q5 = sc.nextInt();

            switch (choise_Q5) {
                case 1:
                    System.out.println("enter the counter :");
                    int counter_Q5 = sc.nextInt();
                    for (int i = 0; i < counter_Q5; i++) {
                        System.out.println("please enter a number :" );
                        int add = sc.nextInt();
                        arr_Q5.add(add);
                    }
                    break;
                case 2:
                    System.out.println(arr_Q5);
                    break;
                case 3:
                    System.out.println("enter the Index u want to search :");
                    int search_Q5 = sc.nextInt();
                    if (arr_Q5.isEmpty()) {
                        System.out.println("the array is empty");
                    } else System.out.println(arr_Q5.get(search_Q5));
                    break;
                case 4:
                    Collections.sort(arr_Q5);
                    break;
                case 5:
                    exit_Q5=false;
                    break;
                default:
                    System.out.println("Invalid input ");
            }
        }


///        Q6. Create a method that generates a random number within a given range. Allow the user to
///        specify the range and call the method to display random numbers.


        System.out.print("\nEnter the minimum value of the range: ");
        int min = sc.nextInt();
        System.out.print("Enter the maximum value of the range: ");
        int max = sc.nextInt();
        System.out.print("Enter the number of random numbers to generate: ");
        int count= sc.nextInt();
        System.out.println(count+"Random numbers within the specified range: ");
        for (int i = 0; i < count; i++){
            System.out.print(random(min, max)+" ");
        }

///        Q7. Write a program that checks the strength of a password. Create a method that evaluates a
///        password based on criteria like length, inclusion of special characters, and
///        uppercase/lowercase letters.

        sc.nextLine();
        System.out.println("\nplease enter your password : ");
        String pass = sc.nextLine();
        int score = passcheck(pass);
        if(score>=8){
            System.out.println("the password is strong ");
        }
        else if (score>=5) {
            System.out.println("the password is moderately");
        }else
            System.out.println("the password is weak");

///        Q8. Create a method that generates the Fibonacci sequence up to a specified number of terms.

        System.out.print("Enter the number of Fibonacci terms to generate :");
        int terms = sc.nextInt();
        System.out.println("Fibonacci sequence with "+terms+" terms:");
        fibonacci(terms);

    }
}