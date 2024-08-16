package ComparableAndComparator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class EmployeeNew implements Comparable<EmployeeNew>{
    private int id;
    private String name;

    public EmployeeNew(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(EmployeeNew o) {
        return this.getId() - o.getId();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Student implements Comparable<Student> {
    private int rollNo;
    private int age;
    private String name;
    private String random;

    public Student(int rollNo, int age, String name, String random) {
        this.rollNo = rollNo;
        this.age = age;
        this.name = name;
        this.random = random;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRandom() {
        return random;
    }

    public void setRandom(String random) {
        this.random = random;
    }

    @Override
    public int compareTo(Student student) {
        if (this.getAge() > student.getAge()) {
            return 1;
        } else if (this.getAge() < student.getAge()) {
            return -1;
        } else {
            if (this.getRollNo() > student.getRollNo()) {
                return 1;
            } else {
                return -1;
            }
        }
    }

}

public class ComparableAndComparator {
    public static void main(String[] args) {

        int [] arr = new int[4];
        arr[0] = 1;
        arr[1] = 6;
        arr[2] = 10;
        arr[3] = 2;

        for (int i = 0; i < 4; i++) {
            System.out.print(arr[i]+", ");
        }

        Arrays.sort(arr);
        System.out.println("");
        for (int i = 0; i < 4; i++) {
            System.out.print(arr[i]+", ");
        }

        System.out.println("");
        EmployeeNew [] empArr = new EmployeeNew[4];
        empArr[0] = new EmployeeNew(1, "John");
        empArr[1] = new EmployeeNew(9, "Amit");
        empArr[2] = new EmployeeNew(5, "Paul");
        empArr[3] = new EmployeeNew(10, "Ami");

        // below code will give error, if Comparable Interface is not implemented by Employee class
//        Arrays.sort(empArr);
//        for (EmployeeNew e : empArr) {
//            System.out.print(e.getId() + " : " + e.getName() + ", ");
//        }

        // but if we don't want to implement Comparable Interface then we can use Comparator
        Comparator<EmployeeNew> idCom = (e1, e2) -> {
            if (e1.getId() > e2.getId())
                return -1;
            else
                return 1;
        };

        Arrays.sort(empArr, idCom);
        for (EmployeeNew e : empArr) {
            System.out.print(e.getId() + " : " + e.getName() + ", ");
        }

        System.out.println("\nIs it error?");
        Student [] student = new Student[5];
        student[0] = new Student(3, 26,"Saad", "sa");
        student[1] = new Student(16, 27, "Fahad", "fa");
        student[2] = new Student(30, 22, "Waji", "wa");
        student[3] = new Student(4, 27, "Jaza", "ja");
        student[4] = new Student(19, 27, "Umar", "ua");

        List<Student> list = new ArrayList<>();
        list.add(new Student(3, 26,"Saad", "sa"));
        list.add(new Student(16, 27, "Fahad", "fa"));
        list.add(new Student(30, 22, "Waji", "wa"));
        list.add(new Student(4, 27, "Jaza", "ja"));
        list.add(new Student(19, 27, "Umar", "ua"));

        System.out.println("Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans Ans ");
        list.stream()
                .sorted((s1, s2)->{
                    if (s1.getAge() > s2.getAge()) {
                        return 1;
                    } else if (s1.getAge() < s2.getAge()) {
                        return -1;
                    } else {
                        if (s1.getRollNo() > s2.getRollNo()) {
                            return 1;
                        } else {
                            return -1;
                        }
                    }
                })
                .forEach(System.out::println);


        Arrays.sort(student);
        for (Student s : student) {
            System.out.print(s.getName() + " ");
        }

        System.out.println("\n ---- Comparator ----");
        Comparator<Student> ageComparator = (s1, s2) -> {
            if (s1.getAge() > s2.getAge())
                return 1;

            else if (s1.getAge() < s2.getAge())
                return -1;

            else
                return 0;
        };
        Arrays.sort(student, ageComparator);
        for (Student s : student) {
            System.out.print(s.getAge() + " is "+s.getRollNo()+"; ");
        }
        System.out.println("\nSee Above Result %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%^^^^^^^^^%%%%%%%");

        Comparator<Student> studentComparator = (s1, s2) -> {
            if (s1.getAge() > s2.getAge()) {
                return 1;
            } else if (s1.getAge() < s2.getAge()) {
                return -1;
            } else {
                if (s1.getRollNo() > s2.getRollNo()) {
                    return 1;
                } else {
                    return -1;
                }
            }
        };

        /*Comparator<Student> studentComparator1 = (s1, s2) -> s1.getName().compareTo(s2.getName());
        Comparator<Student> studentComparator2 = (s1, s2) -> s1.getRandom().compareTo(s2.getRandom());*/


        Arrays.sort(student, studentComparator);
        for (Student s : student) {
            System.out.print(s.getAge() + " is "+s.getRollNo()+"; ");
        }

        System.out.println("");
        Comparator<Student> studentComparator1 = (s1,s2) -> {
            if (s1.getRollNo()>s2.getRollNo())
                return 1;
            else
                return -1;
        };
        Arrays.sort(student, studentComparator1);
        for (Student s : student) {
            System.out.print(s.getName() + " ");
        }

        Comparator<EmployeeNew> employeeNewComparator = (e1, e2) -> e1.getName().compareTo(e2.getName());
        Arrays.sort(empArr, employeeNewComparator);
        for (EmployeeNew e : empArr) {
            System.out.println(e.getId() + " : " + e.getName());
        }



        System.out.println("Comparable Lambda");
        Comparable<String> stCom = k -> {
            if (k.equals("Saad"))
                return 1;
            else
                return -1;
        };
        System.out.println(stCom.compareTo("Fahad"));
        System.out.println(stCom.compareTo("Saad"));


        System.out.println("another ex");

        Comparable<Integer> comparable = k -> k.compareTo(2);
        System.out.println(comparable.compareTo(5));
        System.out.println(comparable.compareTo(1));
        System.out.println(comparable.compareTo(2));

        Comparable<Integer> xyz = k -> {
            if (k > 2)
                return 1;
            else
                return -1;
        };


        Comparable<Student> studentComparable = s -> {
            if (s.getAge()>1) {
                return 1;
            }
            else
                return -1;
        };

        System.out.println("Lets check ------------");
        EmployeeNew employeeNew = new EmployeeNew(10, "pmi");
        int a = employeeNew.compareTo(new EmployeeNew(19, "umi"));
        System.out.println(a);
        a = employeeNew.getName().compareTo("asd");
        System.out.println(a);
    }

    // custom class which we wanted to sort through Arrays.sort(). That class need to implement
    // Comparable and the override compareTo() method
    // Now Arrays.sort() will use overrided compareTo() method for default sorting. While if we want to sort in some other
    // way, for example: through employee name, then along with array name, we can pass comparator variable to
    // Arrays.sort() as well. And in case of using comparator, the class EmployeeNew don't have to implement Comparable Interface
}
