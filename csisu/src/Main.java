//Name: Jonathan Jia
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {


        //intializes the information of the 5 students to begin with, including Id number, first and last name and grades.
        int nextId = 5;
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the course management system!");
        boolean loop = true;
        ArrayList<Integer> iD = new ArrayList<Integer>();
        ArrayList<String> firstname = new ArrayList<String>();
        ArrayList<String> lastname = new ArrayList<String>();
        ArrayList<Double> mark = new ArrayList<Double>();
        iD.add(0);
        iD.add(1);
        iD.add(2);
        iD.add(3);
        iD.add(4);
        firstname.add("Parker");
        firstname.add("Jessica");
        firstname.add("Jenny");
        firstname.add("Emma");
        firstname.add("Steven");
        lastname.add("Walker");
        lastname.add("Lin");
        lastname.add("Chen");
        lastname.add("Qua");
        lastname.add("Lewis");
        mark.add(80.0);
        mark.add(52.0);
        mark.add(77.0);
        mark.add(99.0);
        mark.add(75.0);

        //The start of the whole system
        while(loop) {
            System.out.println("1.Add a student\n" +
                    "2.Average of class marks\n" +
                    "3.Minimum and Maximum mark in the class\n" +
                    "4.Display the list of the students\n" +
                    "5.Display the Mark Distribution\n" +
                    "6.Search a Student\n" +
                    "7.Display the top and bottom 20%\n" +
                    "8.Exit the program\n");
            //lets user choose the feature they wish to access based on the menu
            System.out.println("Enter your choice:");
            String option = sc.nextLine();
            int choice = Integer.parseInt(option);
            //error checking for valid input
            if (option.length() != 1 || option.charAt(0) < '1' || option.charAt(0) > '8') {
                System.out.println("invalid input");
            } else {
                // if user picks the  first option the program would ask for the first and last name of the student that the  user wants to add
                if (choice == 1) {
                    int studentadded = 0;
                    while (studentadded < 2) {
                        System.out.println("Enter their first name ");
                        String tempFirst = sc.nextLine();
                        firstname.add(tempFirst);
                        System.out.println("Enter their last name ");
                        String tempLast = sc.nextLine();
                        lastname.add(tempLast);
                        System.out.println("Enter their mark ");
                        double tempmark = sc.nextDouble();
                        mark.add(tempmark);
                        iD.add(nextId);
                        nextId++;
                        studentadded++;
                        //asks if another student will be added if no it returns to menu else it asks for the next student's  information
                        if (studentadded < 2) {
                            sc.nextLine();
                            System.out.println("Do you want to add another student");
                            String response = sc.nextLine().toLowerCase();
                            if (response.equals("no")) {
                                break;
                            } else {

                                System.out.println("Now enter next students information");
                            }
                        }

                    }


                }
                //if the user picked option 2, then all marks will be added and divded by the number of students to calculate and display the average in the course.
                if (choice == 2) {
                    double average = 0;
                    double sum = 0;
                    for (int i = 0; i < mark.size(); i++) {
                        sum += mark.get(i);

                    }
                    average = sum / (mark.size());
                    System.out.println("The average of the class is " + average);
                }
                // if the user picks option 3 it compares all the marks in the course and displays the students that got the highest/lowest mark
                if (choice == 3) {
                    double largest = mark.getFirst();
                    double smallest = mark.getFirst();
                    int highestiD = 0;
                    int lowestiD = 0;
                    for (int i = 0; i < mark.size(); i++) {
                        if (mark.get(i) > largest) {
                            largest = mark.get(i);
                            highestiD = i;
                        }
                        if (mark.get(i) < smallest) {
                            smallest = mark.get(i);
                            lowestiD = i;
                        }

                    }
                    System.out.println("The highest mark is " + largest + " is from " + firstname.get(highestiD) + " " + lastname.get(highestiD));
                    System.out.println("The lowest mark is " + smallest + " is from " + firstname.get(lowestiD) + " " + lastname.get(lowestiD));


                }
                // if the user picks option 4 it prints another menu asking if they want to edit a student/remove a student/exit
                if (choice == 4) {
                    for (int i = 0; i < iD.size(); i++) {
                        System.out.println("The name of the student is " + firstname.get(i) + " " + lastname.get(i) + " Their iD number is " + iD.get(i) + " The grade of the student is " + mark.get(i));
                    }
                    System.out.println("1.Edit a student\n" + "2.Remove a student \n" + "3.Return to main menu\n" + "Enter your option: ");
                    int optionc4 = sc.nextInt();
                    //if user chooses to edit a student, the program will ask for the ID number of the student user wish to edit.
                    if (optionc4 == 1) {
                        int location = 0;
                        System.out.println("Enter the ID number of the student you wish to edit");
                        int idnumberforedit = sc.nextInt();
                        for (int i = 0; i < iD.size(); i++) {
                            if (idnumberforedit == iD.get(i)) {
                                location = i;
                            }
                        }
                        // if user chooses to edit a student's information, the program will display the student's information and allow user to edit them.
                        System.out.println("You are now editing " + firstname.get(location) + " " + lastname.get(location) + "'s information");
                        while (true) {
                            System.out.println("1.Change iD number\n" + "2.Change firstname\n" + "3.Change lastname\n" + "4.Change grades\n" + "5.Exit\n" + "Enter your option: ");
                            int change = sc.nextInt();
                            if (change == 5) {
                                break;
                            } else {
                                if (change == 1) {
                                    System.out.println("What would you wish to change the iD number into, do not enter existing id number ");
                                    int tempiD = sc.nextInt();
                                    iD.set(location, tempiD);

                                }
                                if (change == 2) {
                                    sc.nextLine();
                                    System.out.println("What would you wish to change the firstname into ");
                                    String tempfirstname = sc.nextLine();
                                    firstname.set(location, tempfirstname);
                                }
                                if (change == 3) {
                                    sc.nextLine();
                                    System.out.println("What would you wish to change the lastname into ");
                                    String templastname = sc.nextLine();
                                    lastname.set(location, templastname);
                                }
                                if (change == 4) {
                                    System.out.println("What would you wish to change the grades into ");
                                    double tempgrade = sc.nextDouble();
                                    mark.set(location, tempgrade);
                                    sc.nextLine();
                                }
                            }
                        }

                    }
                    // if user chooses to remove a student, they would have to enter the  id number of the student again, and student's information will be removed.
                    if (optionc4 == 2) {
                        int location2 = -1;
                        System.out.println("Enter the ID number again of the student you wish to delete ");
                        int idnumberforedit2 = sc.nextInt();
                        //locates the information of the student using their id number
                        for (int i = 0; i < iD.size(); i++) {
                            if (idnumberforedit2 == iD.get(i)) {
                                location2 = i;
                            }

                        }
                        iD.remove(location2);
                        mark.remove(location2);
                        firstname.remove(location2);
                        lastname.remove(location2);
                    // any other input would exit the program
                    } else {
                        System.out.println("returning to main menu");
                    }


                }
                //if the user picks option 5 then a vertical chart containing the mark distribution will be displayed
                if (choice == 5){
                    //calculates how much students belong to each grade level
                    int countA = 0;
                    int countB = 0;
                    int countC = 0;
                    int countD = 0;
                    int countF = 0;
                    for (int i = 0; i < mark.size(); i++){
                        double m = mark.get(i);
                        if (m>=80.0){
                            countA++;
                        }else if(m >= 70.0){
                            countB++;
                        }else if(m>= 60.0){
                            countC++;
                        }else if(m>=50.0){
                            countD++;
                        }else{
                            countF++;
                        }

                    }
                    //calculates which grade has the most students
                    int max = countA;
                    if (countB>max){
                        max = countB;
                    }
                    if (countC>max){
                        max = countC;
                    }
                    if(countD>max){
                        max = countD;
                    }
                    if(countF > max){
                        max = countF;
                    }
                    //displays the chart vertically
                    for (int level = max; level >0; level--){
                        if (countA >= level){
                            System.out.print("  *  ");
                        }else{
                            System.out.print("     ");
                        }
                        if (countB >= level){
                            System.out.print("  *  ");
                        }else{
                            System.out.print("     ");
                        }

                        if (countC >= level){
                            System.out.print("  *  ");
                        }else{
                            System.out.print("     ");
                        }
                        if (countD >= level){
                            System.out.print("  *  ");
                        }else{
                            System.out.print("     ");
                        }
                        if (countF >= level){
                            System.out.print("  *  ");
                        }else{
                            System.out.print("     ");
                        }
                        System.out.println(" ");
                    }
                    System.out.println("  A    B    C    D   F");

                }
                // if user  picks option 6 then program asks for the name that they want to search for, if the  name is found their information will be displayed, otherwise it returns student is not found.
                if (choice == 6){
                    System.out.println("Enter the first name/last name/ part of the name that you want to search");
                    String search = sc.nextLine().toLowerCase();
                    boolean found = false;
                    double sum = 0.0;
                    for (int i = 0; i< mark.size(); i++){
                        sum += mark.get(i);
                    }
                    double average = sum/mark.size();
                    //converts all name in the array into lower cases, and checks if the name user entered were contained in any names.
                    for (int i = 0; i< firstname.size(); i++){
                        String firstnamechecker = firstname.get(i).toLowerCase();
                        String lastnamechecker  = lastname.get(i).toLowerCase();
                        if (firstnamechecker.contains(search) || lastnamechecker.contains(search)){
                            found = true;
                            System.out.println("Student found");
                            System.out.println("ID: " + iD.get(i));
                            System.out.println("Name: " + firstname.get(i) + " " + lastname.get(i));
                            System.out.println("Mark: " + mark.get(i));
                            if (mark.get(i) > average){
                                System.out.println("The student is above course average");
                            }else if(mark.get(i) == average){
                                System.out.println("The student is equal to course average");
                            }else{
                                System.out.println("The student is below the course average");
                            }

                        }

                    }
                    if (!found){
                        System.out.println("The student is not found");
                    }

                }
                //if the user picks option 7 the program displays the  students with the top 20%  mark in the course and bottom 20%.
                if (choice == 7){
                    //calculates 20% of the course population
                    int coursesize = mark.size();
                    int twentypercent = (int) Math.ceil(coursesize* 0.2);
                    ArrayList<Integer> index = new ArrayList<>();
                    for (int i =0; i< mark.size(); i++){
                        index.add(i);
                    }
                    //lists all the marks in order from lowest to highest
                    for (int i = 0; i < index.size()-1; i++){
                        for (int j = i+1; j <index.size(); j++){
                            if (mark.get(index.get(j)) < mark.get(index.get(i))){
                                int temp = index.get(i);
                                index.set(i, index.get(j));
                                index.set(j,temp);


                            }
                        }

                    }
                    // displays the bottom 20% and top 20% students
                    for (int i = 0; i< twentypercent; i++){
                        int bottomtwentyposition = index.get(i);
                        System.out.println("The bottom 20% students are " + firstname.get(bottomtwentyposition)+ "  " + lastname.get(bottomtwentyposition));


                    }
                    for (int i = index.size()-twentypercent; i < index.size(); i++){
                        int firsttwentyposition = index.get(i);
                        System.out.println("The top 20% students are  " + firstname.get(firsttwentyposition)+" " + lastname.get(firsttwentyposition));
                    }





                }
                if (choice == 8){
                    System.out.println("Thank you for using the CMS!");
                    break;
                }


            }
        }






    }
}