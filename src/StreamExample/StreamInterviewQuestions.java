package StreamExample;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * The Class Student.
 */
class Student {

    /** The id. */
    private int id;

    /** The first name. */
    private String firstName;

    /** The last name. */
    private String lastName;

    /** The age. */
    private int age;

    /** The gender. */
    private String gender;

    /** The departmant name. */
    private String departmantName;

    /** The joined year. */
    private int joinedYear;

    /** The city. */
    private String city;

    /** The rank. */
    private int rank;

    /**
     * Instantiates a new employee.
     *
     * @param id the id
     * @param firstName the first name
     * @param lastName the last name
     * @param age the age
     * @param gender the gender
     * @param departmantName the departmant name
     * @param joinedYear the joined year
     * @param city the city
     * @param rank the rank
     */
    public Student(int id, String firstName, String lastName, int age, String gender, String departmantName,
                   int joinedYear, String city, int rank) {
        super();
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.departmantName = departmantName;
        this.joinedYear = joinedYear;
        this.city = city;
        this.rank = rank;
    }

    /**
     * Gets the id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the id.
     *
     * @param id the new id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the first name.
     *
     * @param firstName the new first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Gets the last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the last name.
     *
     * @param lastName the new last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Gets the age.
     *
     * @return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the age.
     *
     * @param age the new age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Gets the gender.
     *
     * @return the gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * Sets the gender.
     *
     * @param gender the new gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * Gets the departmant name.
     *
     * @return the departmant name
     */
    public String getDepartmantName() {
        return departmantName;
    }

    /**
     * Sets the departmant name.
     *
     * @param departmantName the new departmant name
     */
    public void setDepartmantName(String departmantName) {
        this.departmantName = departmantName;
    }

    /**
     * Gets the joined year.
     *
     * @return the joined year
     */
    public int getJoinedYear() {
        return joinedYear;
    }

    /**
     * Sets the joined year.
     *
     * @param joinedYear the new joined year
     */
    public void setJoinedYear(int joinedYear) {
        this.joinedYear = joinedYear;
    }

    /**
     * Gets the city.
     *
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city.
     *
     * @param city the new city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the rank.
     *
     * @return the rank
     */
    public int getRank() {
        return rank;
    }

    /**
     * Sets the rank.
     *
     * @param rank the new rank
     */
    public void setRank(int rank) {
        this.rank = rank;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "Employee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", age=" + age
                + ", gender=" + gender + ", departmantName=" + departmantName + ", joinedYear=" + joinedYear + ", city="
                + city + ", rank=" + rank + "]";
    }

}

public class StreamInterviewQuestions {
    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
                new Student(1, "Rohit", "Mall", 30, "Female", "Electronics Engineering", 2015, "Mumbai", 122),
                new Student(2, "Pulkit", "Singh", 56, "Male", "Computer Engineering", 2018, "Delhi", 67),
                new Student(3, "Ankit", "Patil", 25, "Female", "Instrumentation Engineering", 2019, "Delhi", 164),
                new Student(4, "Satish Ray", "Malaghan", 30, "Male", "Mechanical Engineering", 2014, "Kerala", 26),
                new Student(5, "Roshan", "Mukd", 23, "Male", "Biotech Engineering", 2022, "Mumbai", 12),
                new Student(6, "Chetan", "Star", 24, "Male", "Mechanical Engineering", 2023, "Karnataka", 90),
                new Student(7, "Arun", "Vittal", 26, "Male", "Instrumentation Engineering", 2014, "Delhi", 324),
                new Student(8, "Saad", "Dev", 31, "Male", "Computer Engineering", 2014, "Karnataka", 433),
                new Student(9, "Sonu", "Shankar", 27, "Female", "Computer Engineering", 2018, "Delhi", 7),
                new Student(10, "Shubham", "Pandey", 76, "Male", "Instrumentation Engineering", 2017, "Mumbai", 98)
        );

        // Sample for idea:
        System.out.println("Sample for idea");
        Map<String, List<Student>> sample = list.stream().collect(Collectors.groupingBy(Student::getGender));
        Iterator<Map.Entry<String, List<Student>>> it;
        for (it = sample.entrySet().iterator(); it.hasNext();) {
            Map.Entry<String, List<Student>> next = it.next();

            System.out.println("Key: "+next.getKey()+" => Value: "+next.getValue());
        }


        // Sample 2 for idea:
        System.out.println("\n\nSample for idea");
        Map<String, Double> collect3 = list.stream()
                .collect(Collectors
                        .groupingBy(
                                Student::getGender,
                                Collectors.averagingInt(k -> k.getAge())
                        )
                );
        System.out.println(collect3);

        // 1: Find list of students whose first name starts with alphabet A
        System.out.println("\n\n1:");
        List<Student> updatedList1 =  list.stream().filter(k->k.getFirstName().startsWith("A")).collect(Collectors.toList());
        updatedList1.forEach(System.out::println);


        System.out.println("\n\n2:");
        // 2: Group The Student By Department Names
        Map<String, List<Student>> updatedList2 = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName));
        Iterator<Map.Entry<String, List<Student>>> itr;
        for (itr = updatedList2.entrySet().iterator(); itr.hasNext();) {
            Map.Entry<String, List<Student>> current = itr.next();
            System.out.println("*"+current.getKey()+"*");
            System.out.println(current.getValue().get(0)); //current.getValue().get(0)
        }


        System.out.println("\n\n3:");
        // 3: Find the total count of student using stream
        long count = list.stream().count();
        System.out.println(count);


        System.out.println("\n\n4:");
        // 4: Find the student with max age
        Optional<Student> maxAgeStudent = list.stream().max((s1, s2) -> {
            if (s1.getAge() > s2.getAge())
                return 1;
            else
                return -1;
        });
        System.out.println(maxAgeStudent.get());


        System.out.println("\n\n5:");
        // 5: Find the max age
        long maxAge = list.stream().map(k -> k.getAge()).max((a, b) -> {
            if (a > b)
                return 1;
            else
                return -1;
        }).get();
        System.out.println(maxAge);


        System.out.println("\n\n6:");
        // 6: Find all departments names
        List<String> departmentNames = list.stream().map(k -> k.getDepartmantName()).distinct().collect(Collectors.toList());
        departmentNames.forEach(System.out::println);


        System.out.println("\n\n7:");
        // 7: Find the count of student in each department
        list.stream().collect(Collectors.groupingBy(Student::getDepartmantName)).entrySet().iterator().forEachRemaining(k->{
            System.out.println(k.getKey()+" have "+k.getValue().stream().count()+" students");
        });


        System.out.println("\n\n8:");
        // 8: Find the list of students whose age is less than 30
        list.stream().filter(k->k.getAge()<30).forEach(System.out::println);


        System.out.println("\n\n9:");
        // 9: Find the list of students whose rank is in between 50 and 100
        list.stream().filter(k->k.getRank() > 50 && k.getRank() < 100).forEach(System.out::println);

        System.out.println("\n\n10:");
        // 10: Find the average age of male and female students
        list.stream().collect(Collectors.groupingBy(Student::getGender)).entrySet().iterator().forEachRemaining(k->{
            List<Integer> collect = k.getValue().stream().map(a -> a.getAge()).collect(Collectors.toList());
            int sum = 0;
            for (int i = 0; i < collect.size(); i++) {
                sum = sum + collect.get(i);
            }

            System.out.println(k.getKey()+" average age is "+sum/collect.size());
        });


        System.out.println("\n\n11:");
        // 11: Print department and number of students it contains
        list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.counting()))
                .entrySet().iterator().forEachRemaining(k->{
                    System.out.println(k.getKey()+" : "+k.getValue());
                });


        System.out.println("\n\n12:");
        // 12: Find the department who is having maximum number of students
        Map.Entry<String, Long> stringLongEntry = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(stringLongEntry.getKey()+" : "+stringLongEntry.getValue());


        System.out.println("\n\n13:");
        // 13: Find the Students who stay in Delhi and sort them by their names
        list.stream().filter(k->k.getCity()=="Delhi")
                .sorted((s1, s2)->s1.getFirstName().compareTo(s2.getFirstName()))
                .forEach(System.out::println);


        System.out.println("\n\n14:");
        // 14: Find the average rank in all departments
        list.stream().collect(Collectors.groupingBy(Student::getDepartmantName)).entrySet().iterator().forEachRemaining(k->{
            int rankSum = 0;
            for (int i = 0; i < k.getValue().size(); i++) {
                rankSum = rankSum + k.getValue().get(i).getRank();
            }

            System.out.println("Average Rank of "+k.getKey()+" is "+rankSum/k.getValue().size());
        });


        System.out.println("\n\n14: (Another way)");
        // 14: Find the average rank in all departments
        Map<String, Double> collect = list.stream()
                .collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.averagingInt(Student::getRank)));
        System.out.println("Average rank in all departments  : "+collect);


        System.out.println("\n\n15:");
        // 15: Find the highest rank in each department
        Map<String, Optional<Student>> collect1 = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName,
                Collectors.maxBy((s1, s2) -> {
            if (s1.getRank() > s2.getRank())
                return -1;
            else
                return 1;
        })));
        System.out.println("Highest rank in each department (1st Idea)  : "+collect1);

        Map<String, Optional<Student>> studentData = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName,
                Collectors.minBy(Comparator.comparing(Student::getRank))));
        System.out.println("Highest rank in each department (2nd Idea)  : "+studentData);


        System.out.println("\n\n16:");
        // 16: Find the list of students and sort them by their rank
        list.stream().sorted((s1, s2)->{
            if (s1.getRank() > s2.getRank())
                return 1;
            else
                return -1;
        }).map(k->k.getFirstName()).forEach(k->System.out.print(k+ ", "));


        System.out.println("\n\n17:");
        // 17: Find the student who has second rank
        Student student = list.stream().sorted(Comparator.comparing(Student::getRank)).skip(1).findFirst().get();
        System.out.println("Second highest rank student  : "+student);


        System.out.println("\n\n18:");
        // 18: Length of string : strings which come under that category
        List<String> strings = Arrays.asList("apple", "banana", "cherry", "date", "grapefruit");
        strings.stream().collect(Collectors.groupingBy(String::length)).entrySet().iterator().forEachRemaining(k->{
            System.out.println(k.getKey()+" : "+k.getValue());
        });


        System.out.println("\n\n19:");
        // 19: Find the longest string in a list of strings using Java streams
        Optional<String> max = strings.stream().max(Comparator.comparingInt(String::length));
        System.out.println(max.get());


        System.out.println("\n\n20:");
        // 20: Calculate the average age of a list of Students objects using Java streams
        Double avgAge = list.stream().collect(Collectors.averagingInt(Student::getAge));
        System.out.println(avgAge);


        System.out.println("\n\n21:");
        // 21: Check if a list of integers contains a prime number using Java streams
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10, 11, 12, 13, 14, 15);
        boolean containsPrime = numbers.stream()
                .anyMatch(k->StreamInterviewQuestions.isPrime(k));
        System.out.println("List contains a prime number: " + containsPrime);


        System.out.println("\n\n22:");
        // 22: Merge two sorted lists into a single sorted list using Java streams:
        List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);
        List<Integer> mergedList = Stream.concat(list1.stream(), list2.stream()).sorted().collect(Collectors.toList());
        mergedList.forEach(k->System.out.print(k+", "));


        System.out.println("\n\n23:");
        // 23: Find the intersection of two lists using Java streams:
        List<Integer> inter1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> inter2 = Arrays.asList(3, 4, 5, 6, 7);
        List<Integer> intersection = inter1.stream().filter(inter2::contains).collect(Collectors.toList());
        System.out.println(intersection);


        System.out.println("\n\n24:");
        // 24: Remove duplicates from a list while preserving the order using Java streams:
        List<Integer> numbersWithDuplicates = Arrays.asList(6, 2, 3, 2, 4, 1, 1, 6, 5);
        List<Integer> noDuplicates = numbersWithDuplicates.stream().distinct().collect(Collectors.toList());
        System.out.println(noDuplicates);

        System.out.println("\n\n25:");
        // 25: Find the kth smallest element in an array using Java streams:
        int[] array = {2, 7, 1, 50, 6};
        int n = 3;
        OptionalInt first = Arrays.stream(array).sorted().skip(n - 1).findFirst();
        System.out.println(first.getAsInt());


        System.out.println("\n\n26:");
        // 26: Given a list of strings, find the frequency of each word using Java streams:
        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
        words.stream().collect(Collectors.groupingBy(String::valueOf)).entrySet().iterator().forEachRemaining(k->{
            System.out.println(k.getKey()+" : "+k.getValue().size());
        });
        // Another idea for 26
        Map<String, Long> collect2 = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));


        System.out.println("\n\n27:");
        // 27: Implement a method to partition a list into two groups based on a predicate using Java streams:
        List<Integer> listOfNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<Boolean, List<Integer>> partitioned = listOfNumbers
                .stream()
                .collect(Collectors.partitioningBy(p -> p % 2 == 0));
        List<Integer> evenNumbers = partitioned.get(true);
        List<Integer> oddNumbers = partitioned.get(false);
        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Odd numbers: " + oddNumbers);


        System.out.println("\n\n28:");
        // 28: First sort by name and then find student with highest rank
        Optional<Student> max1 = list.stream()
                .sorted((s1, s2) -> s1.getFirstName().compareTo(s2.getFirstName()))
                .max((s1, s2) -> {
                    if (s1.getRank() > s2.getRank())
                        return 1;
                    else
                        return -1;
                });
        System.out.println("Highest Rank = > "+max1.get().getFirstName());

    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}