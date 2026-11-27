// sec: 9
// 1- Lujain Elsaeed 202503623
// 2- Fajar Mohammad Yaseen 202507829
// 3- Sohilah nasser 202503491
import java.util.Scanner;
import java.util.InputMismatchException;
public class SmartStudyPlannerApplication {
private SmartStudyPlannerManager manager = new SmartStudyPlannerManager(); // object to manage courses, tasks, and sessions
private Scanner input = new Scanner(System.in); //object to read user input
// To display the menu
public void displayMenu()
{
System.out.println(" ✨Menu Options: ");
System.out.println("1- Add Course ");
System.out.println("2- Add Study Task ");
System.out.println("3- Add Study Session ");
System.out.println("4- Update Task Status ");
System.out.println("5- Search Study Task ");
System.out.println("6- Delete Study Task ");
System.out.println("7- Delete Course ");
System.out.println("8- Display All Courses ");
System.out.println("9- Display All Study Tasks ");
System.out.println("10- Display High Priority Incomplete Tasks ");
System.out.println("11- Display Sessions by Task ID ");
System.out.println("12- Calculate Overall Task Completion ");
System.out.println("0- Exit the menu ");
}
//To add a course
public void addCourse()
{
System.out.print("Enter Course ID: ");
String courseIDInput = input.nextLine();
while (courseIDInput.trim().isEmpty())
{
System.out.println("❌ Course ID cannot be empty");
System.out.print("Enter Course ID: ");
courseIDInput = input.nextLine();
}
int courseID;
try {
courseID = Integer.parseInt(courseIDInput);
}
catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}
System.out.print("Enter Course Name: ");
String courseName = input.nextLine();
while (courseName.trim().isEmpty())
{
System.out.println("❌ Course name cannot be empty");
System.out.print("Enter Course Name: ");
courseName = input.nextLine();
}
System.out.print("Enter Instructor Name: ");
String instructorName = input.nextLine();
while (instructorName.trim().isEmpty())
{
System.out.println("❌ Instructor name cannot be empty");
System.out.print("Enter Instructor Name: ");
instructorName = input.nextLine();
}
System.out.print("Enter Credit Hours: ");
String creditHoursInput = input.nextLine();
while (creditHoursInput.trim().isEmpty())
{
System.out.println("❌ Credit hours cannot be empty");
System.out.print("Enter Credit Hours: ");
creditHoursInput = input.nextLine();
}
int creditHours;
try {
creditHours = Integer.parseInt(creditHoursInput);
}

catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}
try {
Course course = new Course(courseID, courseName, instructorName, creditHours);
manager.addCourse(course);
System.out.println("✅ Course added successfully!");
}
catch (IllegalArgumentException e) {
System.out.println(e.getMessage());
}
}
//To add a task
public void addTask()
{
System.out.print("Enter Task ID: ");
String taskIDInput = input.nextLine();
while (taskIDInput.trim().isEmpty())
{
System.out.println("❌ Task ID cannot be empty");
System.out.print("Enter Task ID: ");
taskIDInput = input.nextLine();
}
int taskID;
try {
taskID = Integer.parseInt(taskIDInput);
}
catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}
System.out.print("Enter Task Title: ");
String taskTitle = input.nextLine();
while (taskTitle.trim().isEmpty())
{
System.out.println("❌ Task title cannot be empty");
System.out.print("Enter Task Title: ");
taskTitle = input.nextLine();
}
System.out.print("Enter Course ID: ");
String courseIDInput = input.nextLine();
while (courseIDInput.trim().isEmpty())
{
System.out.println("❌ Course ID cannot be empty");
System.out.print("Enter Course ID: ");
courseIDInput = input.nextLine();
}
int courseID;
try {
courseID = Integer.parseInt(courseIDInput);
}
catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}
System.out.print("Enter Deadline (DD/MM/YYYY): ");
String deadline = input.nextLine();
while (deadline.trim().isEmpty())
{
System.out.println("❌ Deadline cannot be empty");
System.out.print("Enter Deadline (DD/MM/YYYY): ");
deadline = input.nextLine();
}
System.out.print("Enter Priority (1 for High, 2 for Medium , 3 for Low): ");
String priorityInput = input.nextLine();
while (priorityInput.trim().isEmpty())
{
System.out.println("❌ Priority cannot be empty");
System.out.print("Enter Priority (1 for High, 2 for Medium , 3 for Low): ");
priorityInput = input.nextLine();
}
int priority;
try {

priority = Integer.parseInt(priorityInput);
}
catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}
System.out.print("Enter status (Pending, In Progress, or Completed): ");
String status = input.nextLine();
while (status.trim().isEmpty())
{
System.out.println("❌ Status cannot be empty");
System.out.print("Enter status (Pending, In Progress, or Completed): ");
status = input.nextLine();
}
try {
StudyTask task = new StudyTask(taskID, taskTitle, courseID, deadline, priority, status);
manager.addStudyTask(task);
System.out.println("✅ Study Task added successfully!");
}
catch (IllegalArgumentException e) {
System.out.println(e.getMessage());
}
}
//To add a study session
public void addSession()
{
System.out.print("Enter Session ID: ");
String sessionIDInput = input.nextLine();
while (sessionIDInput.trim().isEmpty())
{
System.out.println("❌ Session ID cannot be empty");
System.out.print("Enter Session ID: ");
sessionIDInput = input.nextLine();
}
int sessionID;
try {
sessionID = Integer.parseInt(sessionIDInput);
}
catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}
System.out.print("Enter Task ID: ");
String taskIDInput = input.nextLine();
while (taskIDInput.trim().isEmpty())
{
System.out.println("❌ Task ID cannot be empty");
System.out.print("Enter Task ID: ");
taskIDInput = input.nextLine();
}
int taskID;
try {
taskID = Integer.parseInt(taskIDInput);
}
catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}
System.out.print("Enter Duration Hours: ");
String durationInput = input.nextLine();
while (durationInput.trim().isEmpty())
{
System.out.println("❌ Duration cannot be empty");
System.out.print("Enter Duration Hours: ");
durationInput = input.nextLine();
}
int durationHours;
try {
durationHours = Integer.parseInt(durationInput);
}
catch (NumberFormatException e) {
System.out.println("❌ Invalid input, please enter a number");
return;
}

try {
StudySession session = new StudySession(sessionID, taskID, durationHours);
manager.addStudySession(session);
System.out.println("✅ Study Session added successfully!");
}
catch (IllegalArgumentException e) {
System.out.println(e.getMessage());
}
}
// To update task
public void updateTask()
{
System.out.print("Enter Task ID: ");
int taskID = input.nextInt();
input.nextLine();
System.out.print("Enter The New Status: ");
String newStatus = input.nextLine();
try {
if (manager.updateTaskStatus(taskID, newStatus))
System.out.println("✅ Task status updated successfully!");
else
System.out.println("# Task is not Found");
}
catch (IllegalArgumentException e) {
System.out.println(e.getMessage());
}
}
// To search task
public void searchTask()
{
System.out.print("Enter Task ID: ");
int taskID = input.nextInt();
input.nextLine();
StudyTask t1 = manager.searchTask(taskID);
if(t1 != null)
System.out.println(t1.toString());
else
System.out.println("# Task Not Found");
}
// To delete task
public void deleteTask()
{
System.out.print("Enter Task ID: ");
int taskID = input.nextInt();
input.nextLine();
if (manager.searchTask(taskID) == null)
{
System.out.println("# Task is not Found");
return;
}
System.out.println("⚠ If this task has study sessions they will be deleted too");
System.out.print("Do you still want to delete it? (Y/N): ");
String answer = input.nextLine().trim();
if (answer.equalsIgnoreCase("Y"))
manager.deleteTask(taskID);
else
System.out.println("Deletion cancelled");
}
// To delete cours
public void deleteCourse()
{
System.out.print("Enter Course ID: ");
int courseID = input.nextInt();
input.nextLine();
manager.deleteCourse(courseID);
}
// To display all courses

public void displayAllCourses()
{
manager.displayCourses();
}
// To display all study tasks
public void displayAllStudyTasks()
{
manager.displayStudyTasks();
}
// To display high priority incomplete tasks
public void displayHPriorityIncompleteTasks()
{
manager.displayHpriorityNC();
}
// To display study sessions for a task
public void displaySessionsForTask()
{
System.out.print("Enter Task ID: ");
int taskID = input.nextInt();
input.nextLine();
manager.displaySessionsByTask(taskID);
}
// To display overall task completion percentage
public void calculateCompletionPercentage()
{
double per = manager.calculateTaskCompletion();
if (per == -1 )
System.out.println("# No tasks exist");
else
System.out.println("# Overall Task Completion: " + per + "%");
}
// to run menu
public void runMenu()
{
int choice = -1;
do
{
System.out.println();
displayMenu();
System.out.print("\nEnter your option #: ");
try
{
choice = input.nextInt();
input.nextLine();
System.out.println();
switch (choice)
{
case 1: addCourse(); break;
case 2: addTask(); break;
case 3: addSession(); break;
case 4: updateTask(); break;
case 5: searchTask(); break;
case 6: deleteTask(); break;
case 7: deleteCourse(); break;
case 8: displayAllCourses(); break;
case 9: displayAllStudyTasks(); break;
case 10: displayHPriorityIncompleteTasks(); break;
case 11: displaySessionsForTask(); break;
case 12: calculateCompletionPercentage(); break;
case 0: System.out.println("Exiting Smart Study Planner#"); break;
default: System.out.println("Invalid option, Please try again #");
}
} catch (InputMismatchException e)
{
System.out.println("❗Invalid input Please enter numbers only");
input.nextLine();
choice = -1;
}
} while (choice != 0);
}
// main method
public static void main(String[] args)
{
SmartStudyPlannerApplication app = new SmartStudyPlannerApplication();
System.out.println();

System.out.println("=====#Smart Study Planner#=====");
app.runMenu();
}
}
