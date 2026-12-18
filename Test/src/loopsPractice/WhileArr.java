package loopsPractice;

public class WhileArr {

    public static void main(String[] args) {


        int [] arr= {12,213,324,324,234,2435,324};

        int sub =0;
        int i = 0;

        while (i < arr.length){
            sub = sub + arr[i];
            i++;

        }
        System.out.println(sub);

    }
}
