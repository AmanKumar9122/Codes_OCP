import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Repetitions {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int count = 1;
        int maxi = 1;
        for (int i = 1; i <= s.length()-1; i++) {
            if(s.charAt(i-1)==s.charAt(i)) count++;
            else count = 1;
            maxi = Math.max(maxi, count);
        }
        System.out.println(maxi);
    }
}
