public class Random {
    public static void main(String[] args) {

        for(int i=0;i<10000;i++){

            int zbroj=0;
            int privremeni=i;
            while(privremeni>0){

                if(i<10){

                    int novi=0;
                    novi=privremeni%10;
                    zbroj=zbroj+(int)Math.pow(novi,1);
                    privremeni/=10;
                }

                else if(i>=10 && i<100){

                    int novi=0;
                    novi=privremeni%10;
                    zbroj=zbroj+(int)Math.pow(novi,2);
                    privremeni/=10;
                }

                else if(i>=100 && i<1000){

                    int novi=0;
                    novi=privremeni%10;
                    zbroj=zbroj+(int)Math.pow(novi,3);
                    privremeni/=10;
                }

                else{

                    int novi=0;
                    novi=privremeni%10;
                    zbroj=zbroj+(int)Math.pow(novi,4);
                    privremeni/=10;
                }

            }

            if(i==zbroj){

                System.out.println(i);
            }

        }
    }
}
