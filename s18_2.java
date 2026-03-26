//package Sorting_Algorithms;
import java.util.Scanner;
class CricketPlayer {
    int innNo,NOTime,totRuns;
    String name;
    float batAvg;
    CricketPlayer(int innNo,int NOTime,int totRuns,String name){
        this.innNo = innNo;
        this.name = name;
        this.NOTime = NOTime;
        this.totRuns = totRuns;
    }
    static void avg(CricketPlayer obj[],int n){
        int i;
        for(i=0 ; i<n ; i++){
            obj[i].batAvg = obj[i].totRuns/obj[i].innNo;
        }
    }

    static void sort(CricketPlayer obj[],int n){
        int i,j;
        // int innNo,NOTime,totRuns;
        // String name;
        // float batAvg;
        CricketPlayer tempObj;
        for(i=0 ; i<n ; i++){
            for(j=0 ; j<n-i-1 ; j++){
                if(obj[j].batAvg > obj[j+1].batAvg){
                    // innNo=obj[j].innNo; NOTime=obj[j].NOTime; totRuns=obj[j].totRuns; name=obj[j].name; batAvg=obj[j].batAvg;
                    // obj[j] = obj[j+1]
                    tempObj = obj[j];
                    obj[j] = obj[j+1];
                    obj[j+1] = tempObj;
                }
            }
        }
    }

    static void display(CricketPlayer obj[],int n){
        int i;
        for(i=0 ; i<n ; i++){
            System.out.println("\nPlayer Name: "+obj[i].name);
            System.out.println("No of Innings: "+obj[i].innNo);
            System.out.println("No of Times Not Out: "+ obj[i].NOTime);
            System.out.println("Total Runs: "+obj[i].totRuns);
            System.out.println("Batting Average: "+ obj[i].batAvg);
        }
    }
    
    public static void main(String args[]){
        CricketPlayer CP[] = new CricketPlayer[10];
        int i,n,totRuns,innNo,NOTime;
        String name;
        System.out.print("Enter no of players: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        for(i=0 ; i<n ; i++){
            System.out.print("Enter player name: ");
            name = sc.next();
            System.out.print("Total innings played: ");
            innNo = sc.nextInt();
            System.out.print("Enter total runs scored: ");
            totRuns = sc.nextInt();
            System.out.print("No of times not out: ");
            NOTime = sc.nextInt();
            CP[i] = new CricketPlayer(innNo,NOTime,totRuns,name);

        }
        avg(CP,n);
        sort(CP,n);
        display(CP,n);
    }
}

