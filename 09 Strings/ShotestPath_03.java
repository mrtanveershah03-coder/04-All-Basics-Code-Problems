public class ShotestPath_03 {
    public static void shotestPath (String Direction){
        int x = 0;
        int y = 0;
        for(int i = 0; i<Direction.length(); i++){
            if(Direction.charAt(i)=='N'){
                y = y + 1;
            }
            else if (Direction.charAt(i)=='S'){
                y = y - 1;
            }
            else if(Direction.charAt(i)=='W'){
                x = x - 1;
            }
            else if (Direction.charAt(i)=='E'){
                x = x + 1;
            }
        }
        int shotpath = (int)Math.sqrt((x-x)) + (int)Math.sqrt(y*y);
        System.out.println("Shotest path is : " + shotpath);

    }
    public static void main (String args []){
        String Direction = "WNEENESENNN";
        shotestPath(Direction);
    }
}