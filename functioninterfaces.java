import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class functioninterfaces {
    public static void main(String[] args) {
        {
            Predicate<Integer>pass=marks->marks>=35;
             System.out.println(pass.test(80));
            System.out.println(pass.test(20));
        }
        { 
            Consumer<String>student=name->System.out.println("Student name is: "+name);
            student.accept("Roni das");
        }  
        {
            Function<Integer,Integer>square=num->num*num;
            System.out.println("Square of 5 is: "+square.apply(5));
        }  
        {
            Supplier<String>greeting=()->"Hello, welcome to the world of Java!";
            System.out.println(greeting.get());
        }
    }

    
}
