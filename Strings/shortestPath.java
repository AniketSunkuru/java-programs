// Q)Given a route containing 4 directions (E,W,N,S),find
// the shortest path to reach destination

//formula is sqrt((x2-x1)^2+(y2-y1)^2)

import java.util.*;

public class shortestPath {
    public static float getShortestPath(String path){
        int x = 0, y = 0;
        for(int i =0;i<path.length();i++){
            char dir = path.charAt(i);
            //south
            if(dir == 'S'){
                y--;
            }
            else if(dir == 'N'){
                y++;
            }
            else if(dir == 'E'){
                x++;
            }
            else{
                x--;
            }
        }

        int x2 = x*x;
        int y2 = y*y;
        return (float)Math.sqrt(x2+y2);

    }
    public static void main(String[] args) {
        String path = "WNEENESENNN";
        System.out.println("Shortest path is :" + getShortestPath(path));
    }
}
