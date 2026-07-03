public class Student {
    //1-ci hissə: Student class-ı
    //Student adlı bir class yaradın. Aşağıdaki instance dəyişənləri əlavə edin, hamısı private olsun:
    //• fullName (String tipi)
    //• studentID (int tipi)
    //• gpa (double tipi)
    //Aşağıdaki static dəyişənləri əlavə edin:
    //• studentCount (static int, başlanğıc dəyəri 0, indiyə qədər yaradılan bütün tələbələrin sayını
    //saxlayır)
    //• SCHOOL_NAME (static final String, dəyəri "1 nömrəli tam orta məktəb")
    private String fullname;
    private int studentID;
    private double gpa;
    private static int studentCount=0;
    private static final String SCHOOL_NAME="1 nömrəli tam orta məktəb ";
    //2-ci hissə: Constructor
    //Constructor yazın. fullName və gpa parametr kimi gəlsin. studentID isə əl ilə verilmir, constructor
    //daxilində avtomatik təyin olunur: studentCount dəyərinə görə hesablanır (məsələn, ilk tələbə üçün
    //1001, ikinci üçün 1002 və bu cür davam edir). Hər constructor çağırıldıqda studentCount 1
    //artırılmalıdır.
    public Student(String fullname, double gpa){
        this.fullname=fullname;
        this.gpa=gpa;
        studentID=1000+studentCount;
        studentCount++;
    }
//    3-cü hissə: Instance metodları
//    Aşağıdaki public instance metodları yazın:
//
//            • showInfo(): this açar sözündən istifadə edərək fullName, studentID, gpa və SCHOOL_NAME-
//    i bir yerdə çap etsin
//
//• getStatus(): gpa 3.5-dən yuxarıdırsa "Əla", 2.5 ilə 3.5 arasındadırsa "Yaxşı", 2.5-dən
//    aşağıdırsa "Zəif" mətnini qaytarsın (geri dönüş tipi String olmalıdır)
//• getInitials(): fullName-dəki hər sözün ilk hərfini birləşdirib qaytarsın. Bunun üçün String-in
//    substring(), charAt() və split() metodlarından (boşluğa görə bölmək üçün) istifadə edin
    public void showInfo(){
        System.out.println("Name: "+this.fullname);
        System.out.println("ID: "+this.studentID);
        System.out.println("GPA: "+this.gpa);
        System.out.println("School Name: "+SCHOOL_NAME);
    }
    public String getStatus(){
        if (gpa>3.5){
            return "Əla";
        }
        else if (gpa>=2.5) {
            return "Yaxşı";
        }
        else {
            return "Zəif";
        }
    }

    public String getInitials() {
        String[] words=fullname.split(" ");
        String initials="";
        for (int i=0;i< words.length;i++){
            initials += words[i].substring(0,1);

        }
        return initials;
    }
//    Aşağıdaki public static metodu yazın:
//            • printSchoolReport(): SCHOOL_NAME və studentCount-u birgə çap etsin. Bu metod yalnız
//    static dəyişənlərə müraciət etməlidir, instance dəyişənlərə müraciət etməməlidir
    public static void printSchoolReport(){
        System.out.println("School name "+SCHOOL_NAME);
        System.out.println("Student count "+ studentCount);
    }
    public String getFullname(){
        return fullname;
    }
    public double getGpa(){
        return gpa;
    }
    public int getStudentID(){
        return studentID;
    }

}
