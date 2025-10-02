import java.util.ArrayList;
import java.util.Hashtable;

public class arr{

    public static void main(String args[]){
        int i;
        int [] a={10,20,30};
        for (i=0;i<3;i++){
            System.out.println("Val"+a[i]);
        }
        String str1 ="Hello";
        String str2="Hi";
        String str3 = str1+str2;
        System.out.println("a1"+str3);

        StringBuffer str11= new StringBuffer("HELLO2");
        StringBuffer str11= new StringBuffer("HI2");
        str11.append(str22);
        System.out.println("al"+str11);

        ArrayList arrList = new ArrayList();
        arrList.add("AA");
        arrList.add("BB");
        arrList.add(200);
        System.out.println("array list:"+arrList);
        System.out.println("array List" +arrList.get(0));

        Hashtable <Integer,String> hash1 = new Hashtable<>();

        hash1.put(256,"AAAA");
        hash1.put(20,"BBB");
        System..out.println("hash val = "+hash1);
        System..out.println("hash val = "+hash1.get(20));
        System..out.println("hash val = "+hash1.get(256));


    }
}