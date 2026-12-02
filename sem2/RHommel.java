/*
   Name: Jude Hommel
   date: 11-23-26
   description: A completely recursive implementation of various functionalitys for different data structures
   self-grade: 95/100 I think I followed the instructions to the best of my ability, however I could've cleaned up the main function inside of YourDriver a little more
   it looks a bit crowded

   I have written the code by myself and have not copied it from ay resources. Name: Jude Hommel
   Coddes without recursive implementation will get zero points.
   Codes without the additional  methods will not be graded. 

   additional  required methods: 
   Must add two additional recursive method using the following data structure(30 points)
   1. first method must get a linkList of String objects as its parameter and must return a linklist. This method must perform a new function. This method must be unique and not similar to the given methods. 
   2. Second method must get an Arraylist of double as a paramter and must return an array of double. This method must perform a new function. This method must be unique and not similar to the given methods.
   3. the additional methods must be called in the driver

   Must answer the following questions

   List the extra added methods:
   1. method 1:what does the method do? Why is this functionality important
   method 1 uses the quick sort algorithm to recursively sort a list of strings. This is important because it can be used to binary search through a sorted list of strings.
   Quick sort is also, on average, more time efficient than the previous sorting algorithms we've gone over.
   2. Method 2:what does the method do and why is this functionality important
   method 2 copies elements at random from an ArrayList of Double objects and appends them to the end of an array of primative doubles. This shuffles the values into different indices.

   PLease do not delete any of the given commnets throughout the code

*/

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;
public class RHommel
{
    // no code here
}
//must write code to test all the methods to make sure it is working correctly.(20 points)
/*Must call all the recursive methods including the new added methods by you.
  Must have enough code to initalize the lists and test the methods.
  This Driver cannot be similar to the given driver in any ways. 
  You must intilaize your list in your own way and not copying any codes from the given driver

*/
class YourDriver
{
    public static void main(String [] args)
    {
        // Reverse list
        LinkedList<Integer> list = new LinkedList<Integer>();
        for (int i = 0; i < 10; i++) 
        {
            list.add(i);
        }
        System.out.print("list before reversal: ");
        for (int i = 0; i < list.size(); i++) 
        {
            System.out.print(list.get(i) + ", ");
        }
        System.out.println();
        LinkedList<Integer> reversed = new LinkedList<Integer>();
        Recursive.listReversed(list, reversed);
        System.out.print("list after reversal: ");
        for (int i = 0; i < reversed.size(); i++) 
        {
            System.out.print(reversed.get(i) + ", ");
        }
        System.out.println();
        System.out.println();

        // Create fibonacci numbers
        LinkedList<Integer> fib = new LinkedList<Integer>();
        Recursive.fib(fib, 10);
        System.out.print("fibonacci numbers: ");
        for (int i = 0; i < fib.size(); i++) 
        {
            System.out.print(fib.get(i) + ", ");
        }
        System.out.println();
        System.out.println();

        // Print a list in reverse
        System.out.print("fibonacci numbers list printed in reverse: ");
        Recursive.printReverse(fib);
        System.out.println();
        System.out.println();

        // Check if a list is a palindrome
        LinkedList<String> notPalin = new LinkedList<String>();
        for (int i = 0; i < 10; i++) 
        {
            notPalin.add(Double.toString(Math.random()));
        }
        boolean b = Recursive.palindrome(notPalin);
        System.out.println("List notPalin is " + (b ? "" : "not ") + "a palindrome");

        LinkedList<String> palin = new LinkedList<String>();
        for (int i = 0; i < 10; i++) 
        {
            String s = Double.toString(Math.random());
            palin.add(s);
            palin.addFirst(s);
        }
        b = Recursive.palindrome(palin);
        System.out.println("List palin is " + (b ? "" : "not ") + "a palindrome");
        System.out.println();

        // Convert string to ascii code representation
        String s = "The quick brown fox jumped over the lazy dog";
        String ascii_s = Recursive.asccii(s);
        System.out.println(s + " converted to ascii codes is " + ascii_s);

        // Find longest string in a list
        LinkedList<String> strings = new LinkedList<String>();
        strings.add("string1");
        strings.add("Hello, World!");
        strings.add("test");
        strings.add("Supercalifragilisticexpialidocious");
        strings.add("string2");
        Recursive.longest(strings, "");
        System.out.println();

        // Check if 2 lists are equal, if one was flipped
        LinkedList<String> strings1 = new LinkedList<String>();
        strings1.add("string1");
        strings1.add("Hello, World!");
        strings1.add("test");
        strings1.add("Supercalifragilisticexpialidocious");
        strings1.add("string2");
        LinkedList<String> strings2 = new LinkedList<String>();
        strings2.addAll(strings1);
        b = Recursive.equalsReverse(strings1, strings2);
        System.out.println("List strings1 and strings2 are " + (b ? "" : "not ") + "equal reversed");

        strings2.clear();
        for (int i = strings1.size() - 1; i >= 0; i--)
        {
            strings2.add(strings1.get(i));
        }
        b = Recursive.equalsReverse(strings1, strings2);
        System.out.println("List strings1 and strings2 are " + (b ? "" : "not ") + "equal reversed");
        System.out.println();

        // Find average value in a list
        LinkedList<Integer> avgValList = new LinkedList<Integer>();
        for (int i = 0; i < 10; i++) 
        {
            avgValList.add(i);
        }
        int avg = Recursive.findAvg(avgValList, 0, avgValList.size());
        System.out.println("The average value in the LinkedList list is " + avg);
        System.out.println();

        // Quick sort list of strings
        LinkedList<String> unsortedStrings = new LinkedList<String>();
        unsortedStrings.add("string1");
        unsortedStrings.add("Hello World!");
        unsortedStrings.add("test");
        unsortedStrings.add("Supercalifragilisticexpialidocious");
        unsortedStrings.add("string2");
        System.out.print("Unsorted list strings: ");
        for (int i = 0; i < unsortedStrings.size(); i++) 
        {
            System.out.print(unsortedStrings.get(i) + ", ");
        }
        LinkedList<String> sorted = Recursive.quickSort(unsortedStrings);
        System.out.print("Sorted list strings: ");
        for (int i = 0; i < sorted.size(); i++) 
        {
            System.out.print(sorted.get(i) + ", ");
        }
        System.out.println();
        System.out.println();

        // Randomly mix up an array
        ArrayList<Double> listDoubles = new ArrayList<Double>();
        listDoubles.add(1.5);
        listDoubles.add(2.5);
        listDoubles.add(2.8);
        listDoubles.add(3.0);
        listDoubles.add(3.1);
        double[] arr = new double[listDoubles.size()];
        Recursive.randomlyMixArray(listDoubles, arr, 0);
        System.out.print("listDoubles before: ");
        for (int i = 0; i < listDoubles.size(); i++) 
        {
            System.out.print(listDoubles.get(i) + ", ");
        }
        System.out.println();
        System.out.print("after mixing: ");
        for (int i = 0; i < arr.length; i++) 
        {
            System.out.print(arr[i] + ", ");
        }
        System.out.println();
    }
}
/*Do not delete the given driver*/ 

class Driver
{
    public static void main(String [] args)
    {
        ///********************************************************
        LinkedList<String> list = new LinkedList<String>();
        //filling the link list with some letters
        for(char i = 'a'; i < 'm'; i++)
        {
            list.add(((String)(i + "")));
        }   
        //testing the palindrom method    
        System.out.print(list + " is palindrome?  ");
        System.out.println(Recursive.palindrome(list));
        System.out.println("\n***********************************************\n");

        //***********************************************************************
        //creating a palindorm list to check the palindrom method
        LinkedList<String> list2 = new LinkedList<String>();
        for(char i = 'a'; i <= 'm'; i++)
        {
            list2.add(((String)(i + "")));
        }
        for(char i = 'm'; i >= 'a'; i--)
        {
            list2.add(((String)(i + "")));
        }    
        System.out.print(list2 + " is palindrome?  ");
        System.out.println(Recursive.palindrome(list2));
        System.out.println("\n**************************************************\n");

        //*******************************************************************************

        //testing the asccii method      
        System.out.println("\ntesting ascci metod");
        String s ="What goes around comes around"; 
        System.out.println("The list of the asccii code in the string " + s  + " is \n"+ Recursive.asccii(s));
        System.out.println("\n*****************************************************\n");

        //*********************************************************************************

        //testing the longest method to find the longest word in the list
        //filling in the array list
        LinkedList<String> myList = new LinkedList<String>();
        myList.add("Computers");
        myList.add("Philosophy");
        myList.add("building materials");
        myList.add("Costco warehouse");
        System.out.println("\ntesting longest string in the list of string" + myList.toString());

        System.out.println("The longest string is the list " + myList.toString() + 
                " is " + Recursive.longest(myList,""));
        System.out.println("\n*******************************************************\n");   
        //*********************************************************   
        //testing the equlas method to see if two list are equals in the reverse order 

        LinkedList<String> m1 = new LinkedList<String>();
        for(char i = 'a'; i <= 'm'; i++)
        {
            m1.add(((String)(i + "")));
        } 
        LinkedList<String> m2 = new LinkedList<String>();
        for(char i = 'm'; i >= 'a'; i--)
        {
            m2.add(((String)(i + "")));
        } 
        System.out.println(m1);
        System.out.println(m2);  
        // System.out.println(m1);
        // System.out.println(m2);
        System.out.println("Are the two list equalin the reverse order: " + Recursive.equalsReverse(m1,m2)); 
        for(char i = 'a'; i <= 'm'; i++)
        {
            m1.add(((String)(i + "")));
        } 
        for(char i = 'm'; i >= 'a'; i--)
        {
            m2.add(((String)(i + "")));
        } 


        m1.add("z");
        System.out.println(m1);
        System.out.println(m2);
        System.out.println("Are the two list equal in the reverse order: " + Recursive.equalsReverse(m1,m2));
        System.out.println("\n*********************************************************\n");

        //********************************************************************************

        //testing the average method    

        System.out.println("\ntesting the avg of the integers in a link list");
        LinkedList<Integer> list3 = new LinkedList<Integer>();
        Random rand = new Random();
        for(int i = 1; i <= 5; i++)
            list3.add((Integer)(rand.nextInt(20) + 1));
        int sum = 0;
        System.out.println(list3);
        System.out.print("The average is: " );
        System.out.println(Recursive.findAvg(list3,sum,list3.size()));
        System.out.println("**********************************");
        //*******************************************************
        //Calling the fib method
        LinkedList<Integer> fibList = new LinkedList<Integer>();
        System.out.println("The list of the first 12 fibinaci numbers: ");
        Recursive.fib(fibList,12);
        System.out.println(fibList);
        System.out.println("***************************");

        //***********************************
        //Testin the reverse method
        LinkedList<Integer> reverse = new LinkedList<Integer>();
        System.out.println(fibList);
        Recursive.listReversed(fibList,reverse);
        System.out.println("The reverse list is: ");
        System.out.println(reverse);
        System.out.println("\n************************************************************\n");

        //*******************************
        // calling the additional methods
    }
} //end of main method
/*
   In this program you must use the following methods from the LinkedList class
   getFirst
   removeFirst
   getLast
   removeLast
   size
   get(index)
   No loop can be used with any of the methods. methods with loop will get zero points.
   */
class Recursive
{
    /*This method gets a link list of integer values and returns a a new list in the reverse order of the original list
      Must implement it recursively*/
    public static void listReversed(LinkedList<Integer> list, LinkedList<Integer> reversed)
    {
        //base case when the size of the list is zero(this case will end the recursive call
        if (list.isEmpty())
        {
            return;
        }

        //add the last element of the list to the reverse list
        reversed.add(list.getLast());

        //remove the last element from the list
        list.removeLast();

        //call the listReverse with the two lists as the paramters
        listReversed(list, reversed); 
    }
    /*write a method to create the fibinaci series recursively
      fibonaci series for the first 8 numbers is:  1 1 2 3 5 8 13 21   
      This method must be implemented recursively
      max represents the number of the fibbonaci numbers that must be created*/
    public static void fib(LinkedList<Integer> list, int max)
    {
        //base case is if max is equla to zero
        if (max == 0)
        {
            return;
        }

        //if the list is empty 
        if (list.isEmpty())
        {
            //add 1 to the list
            list.add(1);
            max--;

            if (max > 0)
            {
                //add 1 to the list 
                list.add(1);
                max--;
            }
        }
        else
        {
            //find the sum of the last two numbers in the list, and the result to the list. You might have to type cast to Integer
            Integer lastVal = list.getLast();
            Integer secondLastVal = list.get(list.size() - 2);
            list.add(lastVal + secondLastVal);

            //decrement max by 1
            max--;
        }
        //call the fib with the list and max
        fib(list, max);
    }

    /*This method prints the content of a the link list in the reverse order recursively*/
    public static <T> void printReverse(LinkedList<T> list)
    {
        //base case is when the size of the list is zero
        if (list.isEmpty()) {
            return;
        }

        //print the last element in the list 
        System.out.print(list.getLast() + ", ");

        //remove the last element from the list  
        list.removeLast();

        // call the printReverse method and pass the list
        printReverse(list);
    }


    /*This method returns true if the list is palindrome
      must be implemented recursively
      no loop can be used. This method must be implemented using the LinkedList objects */
    public static <T> boolean palindrome(LinkedList<T> list)   
    {
        // Create temp list so that we don't remove elements from the original
        LinkedList<T> tmp = new LinkedList<T>();
        tmp.addAll(list);

        //base case if the size of the list is 1 or 2 return true 
        if (tmp.size() <= 2)
        {
            return true;
        }

        // check the equality of the first and last element in the list and store the result in a boolen variable called b  
        boolean b = tmp.removeFirst().equals(tmp.removeLast());

        return b && palindrome(tmp);
    }


    /*This method gets a string and finds the sequence of the asccii codes in the given string
      for example if The   the string is "abcdef" then the return must be " 97 98 99 100 101 102"*/
    public static String asccii(String s)  
    {
        //if the length of the string is 0 return "";
        if (s.length() == 0)
        {
            return "";
        }

        //get the ascii code of the first letter in the string and store it int variable called code 
        int code = (int) s.charAt(0);

        //remove the first letter from the String s by using the substring method
        s = s.substring(1);
        return code + " " + asccii(s);
    }

    /*This method gets an arralist and a string, return the longets string in the list
      This method must be implemented recursively
      no loop can be used*/
    public static String longest(LinkedList<String> list, String longest)  
    {
        //if the list size is zero return longest
        if (list.size() == 0)
        {
            return longest;
        }

        //get the first element in the list by using the getFirst method and store it in a variable called s
        String s = list.getFirst();

        if (s.length() > longest.length())
        {
            //set longest to s
            longest = s;
            //remove the first element from the list using removeFirst method
            list.removeFirst();
        }  
        else
        {
            //remove the first element
            list.removeFirst();
        }
        return longest(list,longest);
    }

    /*This method compares two Link list to see if they conatin the same values in the reversse order
      1 2 3 4 5
      5 4 3 2 1
      should return true for the two list otherwise should return false
      */
    public static Boolean equalsReverse(LinkedList<String> list1, LinkedList<String> list2)    
    {
        //if the two list don't have the same size return false
        if (list1.size() != list2.size())
        {
            return false;
        }

        //if the size of either of the list is zero return true
        if (list1.size() == 0 || list2.size() == 0)
        {
            return true;
        }

        //get the first element in the list 1   
        String s1 = (String)list1.getFirst();
        // get the last element in the list 2
        String s2 = (String)list2.getLast();

        //if the first and last element are not equal return false
        if (!s1.equals(s2))
        {
            return false;
        }

        //remove the first element from the list 1
        list1.removeFirst();

        //remove the last element from the list 2
        list2.removeLast();
        return equalsReverse(list1,list2);
    }
    /*
       this method finds the average of the integers in a list recursively.
       non-recursive solutions are not acceptable
       */
    public static int findAvg(LinkedList<Integer> list, int sum, int size)
    {
        //if the size of the list is zero return sum/size
        if (list.size() == 0) {
            return sum/size;
        }

        //add the first element to the sum
        //remove the first element
        sum += list.removeFirst();
        return findAvg(list,sum,size);
    }

    private static void partition(LinkedList<String> list, String pivot, LinkedList<String> smaller, LinkedList<String> bigger)
    {
        if (list.isEmpty())
        {
            return;
        }

        String s = list.removeFirst();

        if (s.compareTo(pivot) > 0)
        {
            bigger.add(s);
        }
        else
        {
            smaller.add(s);
        }
        partition(list, pivot, smaller, bigger);
    }

    //additionl method 1
    public static LinkedList<String> quickSort(LinkedList<String> list)
    {
        if (list.size() < 2)
        {
            return list;
        }

        String pivot = list.removeFirst();

        LinkedList<String> smaller = new LinkedList<String>();
        LinkedList<String> bigger = new LinkedList<String>();

        partition(list, pivot, smaller, bigger);

        smaller = quickSort(smaller);
        bigger = quickSort(bigger);

        smaller.add(pivot);
        smaller.addAll(bigger);
        return smaller;
    }

    //addditional method 2
    public static double[] randomlyMixArray(ArrayList<Double> list, double[] arr, int index)
    {
        if (index >= arr.length || list.isEmpty())
        {
            return arr;
        }

        ArrayList<Double> tmp = new ArrayList<Double>();
        tmp.addAll(list);
        int randomIndex = (int) (Math.random() * tmp.size());

        arr[index] = tmp.remove(randomIndex);

        return randomlyMixArray(tmp, arr, index + 1);
    }
} //end of class
