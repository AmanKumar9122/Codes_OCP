import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Apartments {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] applicants = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            applicants[i] = Integer.parseInt(st.nextToken());
        }

        int[] apartments = new int[m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++) {
            apartments[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(applicants);
        Arrays.sort(apartments);

        int i = 0;
        int j = 0;
        int matches = 0;
        
        while (i<n && j<m) {
            if(Math.abs(applicants[i]-apartments[j])<=k){
                matches++;
                i++;
                j++;
            } else if (apartments[j]<applicants[i]-k) {
                j++;
            } else {
                i++;
            }
        }
        System.out.println(matches);
    }
}
