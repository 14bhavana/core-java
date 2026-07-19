class Institution {

static String institutionName;
static String location;
static int institutionID;
static int noOfStudents;
static int noOfStaff;
static int noOfDepartments;
static long contactNumber;
static int noOfCourses;
static String institutionType;


public static boolean createInstitutioninfo(String iName, String add, int iId, int students, int staff, int departments, long phone, int courses, String type, boolean hostel) {

boolean isCreated = false;

institutionName = iName;
location = add;
institutionID = iId;
noOfStudents = students;
noOfStaff = staff;
noOfDepartments = departments;
contactNumber = phone;
noOfCourses = courses;
institutionType = type;


isCreated = true;

return isCreated;
}

public static void getInstitutioninfo() {

System.out.println("The institutionName is " + institutionName);
System.out.println("The location is " + location);
System.out.println("The institutionID is " + institutionID);
System.out.println("The noOfStudents is " + noOfStudents);
System.out.println("The noOfStaff is " + noOfStaff);
System.out.println("The noOfDepartments is " + noOfDepartments);
System.out.println("The contactNumber is " + contactNumber);
System.out.println("The noOfCourses is " + noOfCourses);
System.out.println("The institutionType is " + institutionType);


}

} 