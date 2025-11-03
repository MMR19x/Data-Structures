
public class Main {
    public static void main(String[] args) {

List l1  = new List<Integer>(10);
l1.AddLast(5);
l1.AddLast(8);
l1.AddLast(11);
l1.AddLast(14);
l1.AddLast(17);

l1.Display();
System.out.println("#############");
Object[] reversed =  l1.reverse();
for (Object n : reversed){
    System.out.println(n);
}
    }
}