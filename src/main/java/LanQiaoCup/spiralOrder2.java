package LanQiaoCup;

import java.util.ArrayList;
import java.util.List;

public class spiralOrder2 {
    public List<Integer> spiralOrder(int[][] matrix) {
       List<Integer> result=new ArrayList<>();
       int l=0;
       int r=matrix[0].length-1;
       int t=0;
       int b=matrix.length-1;
       while(true){
           for (int i=l;i<=r;i++){
               result.add(matrix[t][i]);
           }
           t++;
           if (t>b) break;
           for (int i=t;i<=b;i++){
               result.add(matrix[i][r]);
           }
           r--;
           if (l>r) break;
           for (int i=r;i>=l;i--){
               result.add(matrix[b][i]);
           }
           b--;
           if (t>b) break;
           for (int i=b;i>=t;i--){
               result.add(matrix[i][l]);
           }
           l++;
           if (l>r) break;
       }
       return  result;
    }
}
