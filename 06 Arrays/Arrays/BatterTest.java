import java.util.*;
public class BatterTest {
    public static void main(String args []){
        TestBatter bt = new TestBatter();
        Scanner sc = new Scanner(System.in);
        String batterName = sc.next();
        int batterRuns = sc.nextInt();
        int batterMatches = sc.nextInt();
        bt.batterDetails(batterName,batterRuns,batterMatches);
        System.out.println(bt);
        bt.computeBattingAverage();
    }
}

class TestBatter{
    String batterName;
    private int batterRuns;
    private int batterMatches;
    private double batting_avg;

    public void batterDetails(String name, int runs, int matches){
        this.batterName = name;
        this.batterRuns = runs;
        this.batterMatches = matches;
    }

    public void computeBattingAverage(){
        double avrage = 0;
        avrage = batterRuns / batterMatches;
        System.out.println("Batting_Avg: " + avrage);
    }

    public String toString(){
        return "Name: " + batterName + "\n Runs: " + batterRuns + "\n Matches: "+ "\n Name: " + batterName;
    }
}