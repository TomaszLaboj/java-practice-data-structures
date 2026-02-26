public class Main {
 public static void main (String[] args) {
     ArrayListInteger arrayListInteger = new ArrayListInteger();
     arrayListInteger.add(5);
     System.out.println(arrayListInteger.size());
     System.out.println(arrayListInteger.getList());
     arrayListInteger.remove(0);
     System.out.println(arrayListInteger.getList());

 }

}