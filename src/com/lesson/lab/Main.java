package com.lesson.lab;

import java.util.Objects;

public class Main {
    public static void main(String[] args){
        // created array object of Student class
        Student[] students = new Student[5];
        // set the values through the constructor
        students[0] = new Student(1,"John", 19);
        // TODO 1:  create other 4 object of student class and assign to the array Students
        students[1] = new Student(2, "Arunava", 22);
        students[2] = new Student(3, "Aishi", 21);
        students[3] = new Student(4, "Arjun", 23);
        students[4] = new Student(5, "Parul", 21);
        // TODO 2: Uncomment the method call once you have completed the mentioned tasks
        int IndexToDelete = 3;
        removeElement(IndexToDelete, students);

        AddElement(new Student(6, "Rajdeep", 24), students);

        int IndexToUpdate = 2;
        updateElement(IndexToUpdate, students);
    }
    public static void removeElement(int IndexToDelete, Student[] originalArray){
        //TODO 3: create a new array with a length less than the existing one. For example, if your existing array is students, the new array's size will be students.length - 1
        Student[] newStudentsArr = new Student[originalArray.length-1];
        int newIndex = 0; // separate index for new array
        //TODO 4 : use a ‘for loop’ to copy all elements from the existing array to the new array, except for the element at the index you want to remove
        for (int i = 0; i < originalArray.length; i++) {
            if (i != IndexToDelete) {
                newStudentsArr[newIndex] = originalArray[i];
                newIndex++;
            }
        }
        //TODO 5: if needed, add the new array back to your original array variable

        //TODO 6: call printArray method and pass "Remove" and new array.
        printArray("Remove", newStudentsArr);
    }
    public static void AddElement(Student newStudent,Student[] originalArray){
        //TODO 7: define a new array with a length of students.length + 1. This ensures there is space for the new element.
        Student[] newStudentArr = new Student[originalArray.length+1];
        // TODO 8: use a ‘for loop’ to copy all elements from the existing students array to the new array. Iterate over each element and assign it to the corresponding index in the new array.
        int newIndex = 0;
        for (Student student : originalArray) {
            newStudentArr[newIndex] = student;
            newIndex++;
        }
        // TODO 9: create a newStudent object and assign it to the last index of the new array, which is newArray[newArray.length - 1].
        newStudentArr[newStudentArr.length-1] = newStudent;
        // TODO 10: place these three steps inside the addElement method in your class. printArray("Add",newArray);
        printArray("Add", newStudentArr);
    }
    public static void updateElement(int indexToUpdate, Student[] originalArray){
        // TODO 11: locate the element you need to update. Use the element's index of the array.
        //TODO 12: once you have the index, access the element and update its properties.
        // Use the ‘setter’ method in the Student class to change values like name, age, or ID.
        originalArray[indexToUpdate].setName("Anwesha");
        printArray("Update",originalArray);
    }
    public static void printArray(String message, Student[] students){
       /* TODO 13: include a print statement to indicate the current action being performed,
           such as ‘Removing student’, ‘Adding student’, or ‘Updating student’
        */
        if (Objects.equals(message, "Remove")){
            System.out.println("Removing student");
        } else if (Objects.equals(message, "Add")) {
            System.out.println("Adding student");
        } else {
            System.out.println("Updating student");
        }
        // TODO 14: use a ‘for loop’ to go through each element in the array.
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].getRollNumber()+", "+students[i].getName()+", "+students[i].getAge());
        }
        // TODO 15: within the loop, use the ‘getter’ method to fetch each student's details and print them using the student object.

    }
}
