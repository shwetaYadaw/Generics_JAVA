/* Generics allow to write code that works with different data types while ensuring type safety. In simple words instead of writing separate code for int, string, etc.. you write one code using a placeholder type.
 we use generics :
 because avoid duplicate code
 provide type safety (no wrong data type)
 no need for type casting
 code becomes reusable and clean

 */
/*
without Generics:
ArrayList list = new ArrayList();
list.add("Hello");
String s = (String) list.get(0);

With Generics:
ArrayList<String> list = new ArrayList<>();
list.add("Hello");
String s = list.get(0);
 */

/*
class Box<T>{
T val;
void set(T val){
this.val=val;
}
T get(){
return val;
}
}
public class Generic1{
public static void main(String[] args){
Scanner sc= new Scanner(System.in);
Box<Integer> b1 = new Box<>();
b1.set(10);
Box<String> b2= new Box<>();
b2.set("Hi");
}
}
 */
/*
Generic in java allow us to create classes, methods, and interfaces that work with different data types while maintaining type safety. Instead of writing multiple versions of the same code, we use a placeholder type like <T> , making the code reusable , safer and easier to maintain

extra
<T> type
<K, V> ->Key , Value
used in collections like ArrayList, HashMap

 */









import java.util.Scanner;
class MyGeneric<T1>{
    int val;
    private T1 t1;
    public MyGeneric(int val,T1 t1){
        this.val=val;
        this.t1=t1;
    }
}
public class Generic1 {
    public static  void main(String[] args){


    }
}
