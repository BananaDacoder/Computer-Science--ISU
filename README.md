# Computer-Science--ISU
iD- An ArrayList that stores all the ID numbers of the students
firstname-An ArrayList that stores all the firstnames of the students
lastname-An ArrayList that stores all the last names of students
Mark- An ArrayList that stores all the grades of students
While(loop) is used because the number of iterations is unknown.
Error checking- converts the inputted option number into a string, and if the length of the string does not equal to 1 or the character at index 0 is less than 1 or 8, the program would return invalid input. 

Part(A 
While the number of students added is less than 2 each round, the program would ask for the information of the added student, and the information will be stored in a temporary holder, in which the information of the student will be added to the arraylist by adding the temporary holder.
After each iteration, the program checks if the added student counter is less than 2. If it is it presents the user with two options: add another student, and exit

Part(B
All marks will be extracted by using a for-loop and stored in the variable sum, to get the average, sum is divided by the size/number of elements of the arraylist mark.

Part(C
highestiD and lowestiD are two variables that store the index number corresponding to the highest mark and the lowest mark, which acts like an id for accessing other information
using a for loop for every element inside the mark arraylist is compared to the highest mark and lowest mark, if a mark is greater than the highest mark or lower than the lowest mark, it becomes the corresponding highest/lowest mark stored in largest/smallest.

Part(D
A for loop is used to present the user with all the students' information, including First/Last name, Grades, and id number
Optionc4- used to store the user's choice of action during this part.
If the user picks to edit a student, then the id number of the student needs to be entered. With the id number, a for loop is run to check through the entire iD array list to locate the index of the ID, because the same person would have their information stored in the same index position across all array lists. Finding the index of the ID allows access to the rest of a specific student's information.
A while loop is used to edit a student because it allows the user to edit different parts of a student's information; the edit menu remains after one edit is done.
change-- stores the user's decision of which part of the information they wish to edit
.set() is used to replace old information in the array with a new one.
if user chooses to remove a student, then all information located in the same index position as the id number will be removed.

Part(E
A counter for each grade level is created to store how many students belong to each grade level.
The grade with the most students is calculated by setting countA  to the variable max(grade with the most students) and comparing it with the rest of the other grades. The grade with the most population becomes max, and max is used in the for loop. Inside the for loop the variable level is set to equal max, and its value decreases by one each iteration. Every grade level will be compared to the level; if its value is greater then level, then a  *  will be displayed to show that a student exists at that spot. For example, the variable  level is equal to 5, meaning the code would iterate 5 times. If grade A has 5 students, then each time it's compared to the level, its value is always larger than or equal to the level. Therefore, 5 *  will be displayedto show that there are 5 students in grade A.

Part(F
Variable found is set to false to indicate if the user inputted name is found or not.
All names inside the firstname arraylist and the lastname arraylist is switched to lowercase. The for loop checks each name inside the firstname and lastname arraylists, and .contains() is used so the names do not have to fully match; as long as part of the name is found, the student can be located.
After the student is found varible found is set to true,  the student's mark will be compared to the average, if the student is not found, found remains false, and the program will print "student is not found".

Part(G
coursesize is  set to equal the size of the arraylist mark for calculations.
twentypercent stores 20% of the course population, calculated by using course size multiplied by 0.2
index- An ArrayList created to store all marks from lowest to highest
Grades are sorted by using a for loop inside a for loop, where j is the next index after i. If student at j has a lower mark than student at i, their value in the index array list will be swapped, which is the students' index positions in the original mark arraylist, sorted by grades from lowest to highest
To display the bottom 20%, the first 20% of students will be displayed as the list is sorted from lowest to highest grade, and to display the highest 20%, the last 20% will be taken from the index list, as they represent the highest grades. which is done by using index.size()-twentypercent

Part(H
If option 8 is chosen, then "thank you for using the CMS!" will be displayed, and the "break" will exit the entire while loop.







