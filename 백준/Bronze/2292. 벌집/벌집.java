import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String Nnumber = scanner.nextLine();
        int N = Integer.parseInt(Nnumber);
        int answer = 0;
		int nownumber = 1;
		int plusnumber = 6;
        int loofCount = 1;
        while(true){
	        if(nownumber >= N){
			    answer = loofCount;
			    break;
			}
			nownumber += plusnumber;
			plusnumber += 6;
			loofCount++;
        }
        System.out.print(answer);
    }
}