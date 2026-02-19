import java.util.*;

class  third {
    public static void main (String [] main ){
        System.out.println(" this is the main function for  the run ! ");
        third obj = new third(); 
        List<String> ans  = obj.readBinaryWatch(1);
        System.out.println(ans);
        Scanner sc = new Scanner(System.in) ;
        int a = sc.nextInt() ; 
        System.out.println(a);
        if(a>45)
        {
            System.out.println("he is not under rohit ok ! ");
        }else{
            System.out.println("he is under rohit ok ! ");
        }


    }

    public List<String> readBinaryWatch(int turnedOn) {
        List<String> result = new ArrayList<>();

        for (int hh = 0; hh <= 11; hh++) {
            for (int mm = 0; mm <= 59; mm++) {

                if (Integer.bitCount(hh) + Integer.bitCount(mm) == turnedOn) {
                    String hour = String.valueOf(hh);
                    String minute = (mm < 10 ? "0" : "") + mm;
                    result.add(hour + ":" + minute);
                }

            }
        }

        return result;
    }

}