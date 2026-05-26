import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            int[] arr = new int[]{1,7,2,3,4,11,4,4,5,123,6,7,7,7,16,8,9,10};
            //even numbers
            List<Integer> ans = Arrays.stream(arr).boxed().filter(n->n%2==0).toList();
            System.out.println("Even nymbers");
            System.out.println(ans.toString());
            //odd numbers
            List<Integer> oddList = Arrays.stream(arr).boxed().filter(n->n%2!=0).toList() ;
             System.out.println("Odd numbers");
            System.out.println(oddList.toString());
            // square numbers
            List<Integer> squareList = Arrays.stream(arr).boxed().map(n->n*n).toList();
            System.out.println("Square numbers");
            System.out.println(squareList.toString());
            //cubeNumbers
            List<Double> cubeList = Arrays.stream(arr).boxed().map(n->Math.pow(n,3)).toList();
            System.out.println("Cube numbers");
            System.out.println(cubeList.toString());
            //Max number
            Integer max_num = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).findFirst().orElse(-1) ;
        System.out.println("Max number");
            System.out.println(max_num.toString());
            //Min Number
            int min_num = Arrays.stream(arr).min().getAsInt() ;
        System.out.println("Min number");
            System.out.println(Integer.toString(min_num));
            //Second Highest
            Integer second_highest = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(-1);
        System.out.println("SecondHIghest  number");
            System.out.println(second_highest.toString());
            // duplicates
            Set<Integer> seen = new HashSet<>();
            List<Integer> duplicates = Arrays.stream(arr).boxed().filter(n->!seen.add(n)).distinct().toList() ;
        System.out.println("Duplicates  number");
            System.out.println(duplicates.toString());
            //unique elements
            List<Integer> unique = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                            .entrySet().stream()
                    .filter(n->n.getValue()==1L)
                    .map(Map.Entry::getKey).toList();
        System.out.println("Unique  number");
            System.out.println(unique.toString());
            //sort ascending
            List<Integer> sorted = Arrays.stream(arr).boxed().sorted(Comparator.naturalOrder()).toList() ;
        System.out.println("sorted  number");
            System.out.println(sorted.toString());
            // sort descending
            List<Integer> sorted_desc  = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).toList() ;
        System.out.println("sorted desc  number");
        System.out.println(sorted_desc.toString());
        //Sum of all numbers
        Integer  sumofall = Arrays.stream(arr).boxed().reduce((a, b)->a+b).orElse(-1);
        System.out.println("sum of all numbers");
        System.out.println(sumofall.toString());
        //average of all numbers
        Double avg = (double) ((Arrays.stream(arr).boxed().reduce((a, b)->a+b)).orElse(-1)/ arr.length);
        System.out.println("average of numbers");
        System.out.println(avg.toString());
        //numbers starting with 1
        List<String> startingwithone  = Arrays.stream(arr).boxed().map(n->n+"").filter(n->n.startsWith("1")).toList();
        System.out.println("Starting with 1");
        System.out.println(startingwithone.toString());
        // top 3 numbers
        List<Integer> top3  = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).limit(3).toList();
        System.out.println("Top 3 elements ");
        System.out.println(top3.toString());
        //Merge Lists without duplicates
        List<Integer> list1 = Arrays.asList(1,2,4,4,5,6);
        List<Integer> list2  = Arrays.asList(7,8,9,9,10);
        List<Integer> merged = Stream.concat(list1.stream(), list2.stream()).distinct().toList() ;
        System.out.println("Merge two list without duplicates");
        System.out.println(merged.toString());
        // partition even and odd
        Map<Boolean,List<Integer>> partitionnum = Arrays.stream(arr).boxed().collect(Collectors.partitioningBy(
                n->n%2==0
        ));
        System.out.println("partitoned even and odd");
        System.out.println(partitionnum.get(true));
        System.out.println(partitionnum.get(false));
        //parallel stream example
        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
        List<Integer> square = list.parallelStream().map(n->n*n).toList();
        System.out.println("square of numbers by parallel stream");
        System.out.println(square.toString());
        //convert List to Set
        List<Integer> list5 = Arrays.asList(1,2,4,5,6,6,7,7,8,9);
        Set<Integer> set = list5.stream().collect(Collectors.toSet());
        System.out.println("cpnverting list to Set");
        System.out.println(set.toString());

        // Strings streams questions

        String str = "rahulwilldoitoneday";
        //duplicate elements
        Set<Character> seenc = new HashSet<>() ;
        List<Character> dupchars = str.chars().mapToObj(c->(char)c).filter(n->!seenc.add(n)).toList();
        System.out.println("duplicate elements in string");
        System.out.println(dupchars.toString());
        //first non repeated character
        Character firstNonRepeated = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(n->n.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);
        System.out.println("First non repeated character");
        System.out.println(firstNonRepeated.toString());
        //character frequencies
        Map<Character,Long> freq_map = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
        System.out.println("Frequencies of character in String");
        System.out.println(freq_map.toString());
        //Join Strings
        String str1 = "rahul";
        String str2 = "willdo";
        String str3 = "itoneday";
        String result = Stream.concat(
                Stream.concat(str1.chars().mapToObj(c->(char)c),str2.chars().mapToObj(n->(char) n)),
                str3.chars().mapToObj(m->(char)m)
        ).map(String::valueOf).collect(Collectors.joining());
        System.out.println("Join Strings");
        System.out.println(result);
        //convert lowercase to uppercase
        String upper  = str.chars().mapToObj(c->(char)c).map(Character::toUpperCase).map(String::valueOf).collect(Collectors.joining());
        System.out.println("Lowercase to uppercase");
        System.out.println(upper);
        // longest String
        List<String> listString = Arrays.asList("rahul","will","do","it","one","day","letsgooooooo");
        String longest = listString.stream().sorted(Comparator.comparingInt(String::length).reversed()).findFirst().orElse("null");
        System.out.println("Longest String");
        System.out.println(longest);
        //shortest String
        String shortest = listString.stream().sorted(Comparator.comparingInt(String::length)).findFirst().orElse(null)  ;
        System.out.println("Shortest String");
        System.out.println(shortest);
        //sort strings by length
        List<String> sortedByLength = listString.stream().sorted(Comparator.comparingInt(String::length)).toList() ;
        System.out.println("Sort by lenght");
        System.out.println(sortedByLength.toString());
        //remove duplicates in string
        String uniquestring = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(n->n.getValue()==1L).map(Map.Entry::getKey)
                .map(String::valueOf).collect(Collectors.joining());
        System.out.println("unique string removed duplicates");
        System.out.println(uniquestring);

        List<Employee> employees = Employee.getSampleData();
        //employee wth highest salary
        Employee emp = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .findFirst().orElse(null);
        System.out.println("Employee with highest salary");
        System.out.println(emp.toString());
        //Second highest salary
        Employee secondhighestsalary = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(1).findFirst().orElse(null);
        System.out.println("second highest Salary");
        System.out.println(secondhighestsalary.toString());
        //department wise highest salary
        Map<String,Optional<Employee>> departmentWiseHighestSalary = employees.stream().collect(Collectors.groupingBy(
                Employee::getDepartment ,
                Collectors.maxBy(Comparator.comparing(Employee::getSalary))
        ));
        System.out.println("department wise highest salary");
        System.out.println(departmentWiseHighestSalary.toString());
        //department wise average salary
        Map<String,Double> departmentwiseAverageSalary = employees.stream().collect(Collectors.groupingBy(
                Employee::getDepartment ,
                Collectors.averagingDouble(Employee::getSalary)
        ));
        System.out.println("department wise average salary");
        System.out.println(departmentwiseAverageSalary.toString());
        //Grouing employees by Department
        Map<String , List<Employee>> groupingByDepart = employees.stream().collect(Collectors.groupingBy(
                Employee::getDepartment

        ));
        System.out.println("grouping by department");
        System.out.println(groupingByDepart.toString());
        //Count Employees by department
        Map<String,Long> countByDepart = employees.stream().collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.counting()
        ));
        System.out.println("Counting emp by Depart");
        System.out.println(countByDepart.toString());
        //sort Employees by Salary
        List<Employee> sortBySalary = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).toList();
        System.out.println("sort BY salary");
        System.out.println(sortBySalary.toString());
        //sort Emp by Age
        List<Employee> sortByAge = employees.stream().sorted(Comparator.comparingInt(Employee::getAge)).toList() ;
        System.out.println("sorting by age");
        System.out.println(sortByAge.toString());
        //Employees older than 30-
        List<String> olderThanThirty = employees.stream().filter(e->e.getSalary()>=30).map(e->e.getName()).toList() ;
        System.out.println("Emp older than 40");
        System.out.println(olderThanThirty.toString());
        //Youngest Employee
        Employee youngest = employees.stream().sorted(Comparator.comparing(Employee::getAge)).findFirst().orElse(null);
        System.out.println("Youngest Employee");
        System.out.println(youngest);
        //Oldest Employee
        Employee Oldest = employees.stream().sorted(Comparator.comparing(Employee::getAge).reversed()).findFirst().orElse(null);
        System.out.println("Oldest");
        System.out.println(Oldest);
        //department wise oldest emp
        Map<String,Optional<Employee>> departwiseOldest = employees.stream().collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(
                        Comparator.comparingInt(Employee::getAge)
                )
        ));
        System.out.println("department wise oldest empl");
        System.out.println(departwiseOldest.toString());
        //top 3 hiest salaried emps
        List<Employee> top3HighestSalaried = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3).collect(Collectors.toList());
        System.out.println("Top 3 highest salary");
        System.out.println(top3HighestSalaried.toString());
        //find duplicate employee names
        List<String> duplicateEmp = employees.stream().collect(Collectors.groupingBy(
                Employee::getName,
                LinkedHashMap::new,
                Collectors.counting()
        )).entrySet().stream().filter(n->n.getValue()>1).map(Map.Entry::getKey).toList() ;
        System.out.println("Duplicate emp name");
        System.out.println(duplicateEmp.toString());
        //Employees whose name starts with A
        List<String> startingwithA = employees.stream().map(Employee::getName).filter(name -> name.startsWith("A"))
                .toList() ;
        System.out.println("Name starting with A");
        System.out.println(startingwithA.toString());

    }
}