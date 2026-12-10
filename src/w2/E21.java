package w2;

public class E21{
    public static void main(String[] args){

        String str = null;
        int[] nums = {3, 1, 4, 1, 5};
        int sum = 0;

//        for(int i = 0; i <= nums.length; i++){sum += num;}
        for (int num : nums) sum += num;
//
        double avg = (double)sum / nums.length;
//        int avg = sum / nums.length;
        System.out.println("平均值：" + avg);
////
//        int len = 0;
//        if(str != null){
//            len = str.length();
//        }
////        int len = str.length();
//        System.out.println("字符串长度=" + len);
    }
}
