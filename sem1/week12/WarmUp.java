package sem1.week12;
import java.util.ArrayList;
import java.util.Iterator;

public class WarmUp {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        ArrayList<Integer> number = new ArrayList<>();
        name.add("John");
        name.add("Jane");
        name.add("Bob");
        name.add("Mary");
//        System.out.println(name);

        number.add(123);
        number.add(456);
        number.add(789);
        number.add(987);
//        System.out.println(number);

        for(String names:name){
            System.out.println(names);
        }
        for(Integer num:number){
            System.out.println(num);
        }
    Iterator<String> iterator = name.iterator();
        while(iterator.hasNext()){
            if(iterator.next().equals("Bob")){
                iterator.remove();
            }
        }
        System.out.println(name);
        System.out.println(name.size());
        System.out.println(number.size());

    Iterator<Integer> iterator2 = number.iterator();
//        while(iterator2.hasNext()){
//            iterator2.remove();
//        }
    number.clear();
        System.out.println(name.get(2));
        System.out.println(name.get(1));


    }

}
