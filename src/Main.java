import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        while (t-->0){
            int n=in.nextInt();
            int q=in.nextInt();
            String s=in.nextLine();
            int[]arr=new int[q];
            List<Integer>list=new ArrayList<>();
            for(int i=0;i<q;i++){
                arr[i]=in.nextInt();
            }

            for(int i=0;i<q;i++){
                int count=0;
                int j=0;
                while (arr[i]!=0){
                    System.out.println(s.charAt(j));
                    if(s.charAt(j)=='A'){
                        arr[i]-=1;
                        count++;
                    }else {
                        arr[i]/=2;
                        count++;
                    }
                    j++;
                    if(j==s.length())j=0;
                }
                list.add(count);
            }
            for(int i=0;i<list.toArray().length;i++){
                System.out.println(list);
            }
        }

    }
}
