import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;

public class DistinctNumbers {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String parts[] = br.readLine().split(" ");
        HashSet<String>hs = new HashSet<>();
        for (String s:parts) hs.add(s); 
        System.out.println(hs.size());
    }
}