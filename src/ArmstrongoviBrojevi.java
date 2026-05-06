public class ArmstrongoviBrojevi {
    public static void main(String[] args) {

        for(int i=0;i<10000;i++){

            int zbroj=0;
            int privremeni=i;
            while(privremeni>0){

                int novi=0;
                novi=privremeni%10;
                zbroj=zbroj+(int)Math.pow(novi,3);
                privremeni/=10;
            }

            if(i==zbroj){

                System.out.println(i);
            }

        }
    }
}
