//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double sum=0;
        double gpa;
        Student[] students ={
                new Student("Latifa Huseynli ",4.0),
                new Student("Gulay Nadirova ",2.0),
                new Student("Mehin Abdullazade",2.7),
                new Student("Revan Huseynli",3.1),
                new Student("Rena Nurullayeva",3.4),
        };
        //• Hər tələbə üçün getStatus() metodunun nəticəsini də çap edin
        //• Hər tələbə üçün getInitials() metodunun nəticəsini də çap edin
//        Bütün tələbələrin gpa dəyərlərinin ortalamasını hesablayın və çap edin (massiv üzərində
//                dövrlə cəm tapıb, tələbə sayına bölün)
        for (Student i:students){
            i.showInfo();
            sum+= i.getGpa();

            double average=sum/5.0;
            System.out.println(i.getStatus());
            System.out.println(i.getInitials());
            System.out.println("Average GPA "+ average);
        }
        Student max=students[0];
        for (int i=1;i< 5;i++){
            if  (students[i].getGpa()>max.getGpa()){
                max=students[i];
            }

        }
        System.out.println("Best Student "+ max.getFullname());
        Student.printSchoolReport();
        //• Bütün instance dəyişənlər private olmalıdır, kənardan birbaşa giriş olmamalıdır
        //• Bütün metodlar public olmalıdır
        //• studentID-ni heç bir yerdə əl ilə təyin etməyin, yalnız constructor daxilində avtomatik
        //hesablanmalıdır
        //• getStatus() metodunun geri dönüş tipi String olmalıdır, void olmamalıdır
        //• Class adı və fayl adı eyni olmalıdır (PascalCase formatında)
        //• Kodu test edərkən fərqli gpa dəyərləri ilə yoxlayın ki, getStatus() düzgün işləyir
    }
}