import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Q1807A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        while(n-->0){
            String parts[] = br.readLine().split(" ");
            int a = Integer.parseInt(parts[0]);
            int b = Integer.parseInt(parts[1]);
            int c = Integer.parseInt(parts[2]);
            if(a+b==c) System.out.println("+");
            else System.out.println("-");
        }
    }
}
