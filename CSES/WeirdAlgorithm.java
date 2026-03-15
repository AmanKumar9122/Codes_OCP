import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class WeirdAlgorithm{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        sb.append(n);
        sb.append(" ");
        while(n!=1){
            if(n%2==0) n = n/2;
            else n = (n*3)+1;
            sb.append(n);
            sb.append(" ");
        }
        System.out.println(sb.substring(0, sb.length()-1));
    }
}