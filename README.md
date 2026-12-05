# Course Tracker

## Summary
This program allows a user to enter to keep track of their courses, utilizing object oriented programming and file I/O. The program prompts the user for their courses' names, grades earned, and credit hours. A GPA is then calculated, and the information is output into a file called "gpa.txt". The program assumes a 4.0 grade point scale, and ranges of 100-90, 89.99-80, 79.99-70, 69.99-60, 59.99-0, for A, B, C, D, and F, respectively.

## How it works

[Here is a video explanation of the programs components.](https://drive.google.com/file/d/14pF42SFLv8VrdkHFsN64HsVhqyYYOgFG/view?usp=sharing)

[Here is a video to demonstrate user input and file saving.](https://drive.google.com/file/d/1L3BLdHdZkkVrE1SgPuV670rV60JtV4f2/view?usp=sharing)

### The user is prompted for input.
Prompting is done through the Course classes mutator methods, for the most part. The initial question asking for the number of courses is done in Main. 

<img width="300" height="309" alt="User Input" src="https://github.com/user-attachments/assets/f2e7f842-96f8-433f-927d-156f31024d3c" />

### Input is used to calculate GPA

The data in an ArrayList of courses. Then the program iterates through the list, totaling the credits and assigning a grade point to each course. The grade points are multiplied by their respective courses credit hours. The product of the grade scores and respective credit hours is divided by the total amount of credits. The calculation is stored in a GPA object.

<img width="500" height="370" alt="GPA Calculation" src="https://github.com/user-attachments/assets/75e54b54-cb71-4790-9d64-775d1cd0ff83" />


### I save the data to a file
The file has a little bit of formatting. The courses are indented in a list, and the GPA is at the bottom. The file is overwritten every time the program is ran.

<img width="300" height="187" alt="Updated GPA" src="https://github.com/user-attachments/assets/a4a0f09a-ab5d-40a3-97d5-e38b09f58f97" />

## Reflection
This project was made for me to review some Java programming concepts, and also to explore new concepts such as Java file I/O, and exception handling. To expand on this, I could possibly implement a database to keep track of courses over multiple semesters and update the GPA.
