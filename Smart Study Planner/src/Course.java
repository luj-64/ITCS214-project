// sec: 9
// 1- Lujain Elsaeed 202503623
// 2- Fajar Mohammad Yaseen 202507829
// 3- Sohilah nasser 202503491
public class Course {
private int courseID ;
private String courseName ;
private String instructorName ;
private int creditHours ;
// the constructor that initializes all instance variables
public Course (int CI , String CN , String IN , int CH ) // We used the first two letters of each variable name as parameter names
{
if( CI > 99999 || CI < 10000 )
throw new IllegalArgumentException("❌Invalid Course ID (enter 5 digits only)");
if (CN == null || CN.trim().isEmpty())
throw new IllegalArgumentException("❌Course name cannot be empty");
if (IN == null || IN.trim().isEmpty())
throw new IllegalArgumentException("❌Instructor name cannot be empty");
if( CH > 6 || CH < 1 )
throw new IllegalArgumentException("❌Invalid Credit hours (it must be from 1 to 6)");
courseID = CI;
courseName = CN;
instructorName = IN;
creditHours = CH;
}
// setter and getter for courseID
public void setCourseID( int CI )
{
if( CI > 99999 || CI < 10000 )
throw new IllegalArgumentException("❌Invalid Course ID (enter 5 digits only) ");
courseID = CI ;
}
public int getCourseID()
{
return courseID;
}
// setter and getter for courseName
public void setCourseName( String CN )
{
if (CN == null || CN.trim().isEmpty())
throw new IllegalArgumentException("❌Course name cannot be empty");
courseName = CN ;
}
public String getCourseName()
{
return courseName;
}
// setter and getter for instructorName
public void setInstructorName( String IN ){
if (IN == null || IN.trim().isEmpty())
throw new IllegalArgumentException("❌Instructor name cannot be empty");
instructorName = IN ;
}
public String getInstructorName()
{
return instructorName;
}
// setter and getter for creditHours
public void setCreditHours( int CH )
{
if( CH > 6 || CH < 1 )
throw new IllegalArgumentException("❌Invalid Credit hours (it must be from 1 to 6)");
creditHours = CH ;
}

public int getCreditHours()
{
return creditHours;
}
// equals method
public boolean equals(Course Cr)
{
if (Cr!= null && Cr.getCourseID() == courseID)
return true;
return false;
}
// toString mehod that returns a string containing all course information
public String toString()
{
return "Course ID: " + courseID
+ "\nCourse Name: " + courseName
+ "\nInstructor: " + instructorName
+ "\nCredit Hours: " + creditHours;
}
}
