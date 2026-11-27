// sec: 9
// 1- Lujain Elsaeed 202503623
// 2- Fajar Mohammad Yaseen 202507829
// 3- Sohilah nasser 202503491
public class StudyTask {
private int taskID;
private String taskTitle;
private int courseID;
private String deadline;
private int priority;
private String status;
// constructor that initializes all instance variables
public StudyTask( int TI , String TT , int CI , String DL , int P , String S ) // We used the first letters of each variable name as 
parameter names
{
if ( TI < 100000 || TI > 999999 )
throw new IllegalArgumentException("❌Invalid Task ID (enter 6 digits only) ");
if (TT == null || TT.trim().isEmpty())
throw new IllegalArgumentException("Task title cannot be empty");
if (CI > 99999 || CI < 10000)
throw new IllegalArgumentException("❌Invalid Course ID (enter 5 digits only)");
if ( P < 1 || P > 3 )
throw new IllegalArgumentException("❌Invalid Priority (enter only 1 or 2 or 3)");
if (S == null || (!S.equalsIgnoreCase("Pending") && !S.equalsIgnoreCase("In Progress") && !S.equalsIgnoreCase("Completed")))
throw new IllegalArgumentException("Invalid Status");
String[] date = DL.split("/");
if (date.length != 3)
throw new IllegalArgumentException("❌Invalid Deadline (it must be in DD/MM/YYYY format)");
if( date[0].length() != 2 || date[1].length() != 2 || date[2].length() != 4 )
throw new IllegalArgumentException("❌Invalid Deadline (it must be in DD/MM/YYYY format)");
taskID = TI ;
taskTitle = TT ;
courseID = CI ;
deadline = DL ;
priority = P ;
status = S ;
}
// setter and getter for taskID
public void setTaskID( int TI )
{
if ( TI < 100000 || TI > 999999 )
throw new IllegalArgumentException("❌Invalid Task ID (enter 6 digits only)");
taskID = TI ;
}
public int getTaskID()
{
return taskID;
}
// setter and getter for taskTitle
public void setTaskTitle( String TT )
{
if (TT == null || TT.trim().isEmpty())
throw new IllegalArgumentException("Task title cannot be empty");
taskTitle = TT ;
}
public String getTaskTitle()
{
return taskTitle;
}
// setter and getter for courseID
public void setCourseID( int CI )
{
if (CI > 99999 || CI < 10000)
throw new IllegalArgumentException("❌Invalid Course ID (enter 5 digits only)");
courseID = CI ;
}
public int getCourseID()
{
return courseID;
}
// setter and getter for deadline

public void setDeadline( String DL )
{
String[] date = DL.split("/");
if (date.length != 3)
throw new IllegalArgumentException("❌Invalid Deadline (it must be in DD/MM/YYYY format)");
if( date[0].length() != 2 || date[1].length() != 2 || date[2].length() != 4 )
throw new IllegalArgumentException("❌Invalid Deadline (it must be in DD/MM/YYYY format)");
deadline = DL ;
}
public String getDeadline()
{
return deadline;
}
// setter and getter for priority
public void setPriority( int P )
{
if ( P < 1 || P > 3 )
throw new IllegalArgumentException("❌Invalid Priority (enter only 1 or 2 or 3) ");
priority = P ;
}
public int getPriority()
{
return priority;
}
// setter and getter for status
public void setStatus( String S )
{
if (S == null || (!S.equalsIgnoreCase("Pending") && !S.equalsIgnoreCase("In Progress") && !S.equalsIgnoreCase("Completed")))
throw new IllegalArgumentException("Invalid Status");
status = S ;
}
public String getStatus()
{
return status;
}
//equals method
public boolean equals(StudyTask St)
{
if (St != null && St.getTaskID() == taskID)
return true;
return false;
}
// toString method that returns all task information
public String toString()
{
return "Task ID: " + taskID
+ "\nTitle: " + taskTitle
+ "\nCourse ID: " + courseID
+ "\nDeadline: " + deadline
+ "\nPriority: " + priority
+ "\nStatus: " + status;
}
// isCompleted method that returns true if the task is completed
public boolean isCompleted()
{
if(status.equalsIgnoreCase("Completed"))
return true;
else
return false;
}
// isHighPriority method that returns true if the task has High priority
public boolean isHighPriority()
{
if( priority == 1 )
return true;
else
return false;
}
}
