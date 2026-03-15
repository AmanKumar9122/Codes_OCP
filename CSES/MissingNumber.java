import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;

public class MissingNumber {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String parts[] = br.readLine().split(" ");
        HashSet<Integer> hs = new HashSet<>();
        int missing = 0;
        for(int i = 0; i < parts.length; i++) {
            hs.add(Integer.parseInt(parts[i]));
        }
        for(int i=1;i<=n;i++){
            if(!hs.contains(i)){
                missing = i;
                break;
            }
        }
        System.out.println(missing);
    }
}
