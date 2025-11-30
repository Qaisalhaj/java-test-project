package test6;

import java.util.Scanner;

public class Test6 {
    static  Scanner s = new Scanner(System.in);
    public static void main(String[] args) {
       
        System.out.println("enter the size of the matrix");
        System.out.print("for rows :");
        int r = s.nextInt();
        System.out.print("for columns :");
        int c = s.nextInt();
        double x [][]= new double [r][c];
        insert(x);
        for (;;){
            System.out.println("choose operation:\n 1-swap two rows\n 2-multiply by a nonzero constant\n 3-multiply a row by a nonzero constant and add to another row");
            int y=s.nextInt();
           
            switch(y){
                case 1:
                    System.out.println("enter 2 rows");
                    System.out.print("first row : ");
                    int rowF = s.nextInt();
                    System.out.print("second row : ");
                    int rowS = s.nextInt();
                    swap(rowF,rowS,x);
                    break;
                
                case 2:
                    System.out.println("enter a constant and a row");
                    System.out.print("insert your constant : ");
                    double X = s.nextDouble();
                    System.out.print("row  : ");
                    int row = s.nextInt();
                    mult(X,row,x);
                    break;
                
                case 3: 
                    System.out.println("enter a constant and 2 rows");
                    System.out.print("insert your constant : ");
                    double C = s.nextDouble();
                    System.out.print("first row : ");
                    int row1 = s.nextInt();
                    System.out.print("second row : ");
                    int row2 = s.nextInt();
                    multsum(C,row1,row2,x);
                    break;
                
                
                default:
                    System.out.println("chose operation from 1-3");
                    
            }
        }
    }
    private static void swap(int rowx , int rowy, double x[][] ){
        System.out.println("opreation performed : R"+rowx+"<->R"+rowy);
        rowx--;
        rowy--;
        double temp;
        for(int i = 0;i<x[0].length;i++){
            temp = x[rowx][i];
            x[rowx][i]=x[rowy][i];
            x[rowy][i]=temp;
        }
        print(x);
    }
    
    private static void mult(double constant,int row , double x[][]){
        System.out.println("operation performed"+constant+"R"+row);
        row--;
        for(int i=0;i<x[0].length;i++){
            x[row][i]*=constant;
        }
        print(x);
    }
    
    private static void multsum(double constant,int rowx,int rowy,double x [][]){
        System.out.println("operation performed : "+constant+"R"+rowx+"R"+rowy+"->"+rowy);
        rowx--;
        rowy--;
        for(int i=0;i<x[0].length;i++){
            x[rowy][i]=x[rowy][i]+constant*x[rowx][i];
        }
        print(x);
    }
    
    private static void print(double x[][]){
        for(int i =0;i<x.length;i++){
            for(int j=0;j<x[0].length;j++){
                System.out.print(x[i][j]+" ");
            }
            System.out.println();
        }
    }

    private static void insert(double [][] x) {
        System.out.println("insert matrix elements");
        for (int i=0;i<x.length;i++){
            for(int j=0;j<x[i].length;j++){
                x[i][j]=s.nextInt();
                
            }
        }
        System.out.println("the matrix you entered is: ");
        print(x);
        
    }
}            