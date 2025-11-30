package test5;

public class Test5 {
    
static void printMatrix (float a [][],int n){
    for (int i = 0 ; i<n ;i++){
        for(int j=0;j<=n;j++)
            System.out.print(a[i][j]+"");
        System.out.println("");
    }
}
static int performoperation(float a[][],int n){
    int i,j,k=0,c,flag=0,m=0;
    float pro =0;
    
    for(i = 0;i<n;i++){
        if(a[i][i]==0){
            c=1;
            while ((i+c)<n&&a[i+c][c]==0)
                c++;
            if((i+c)==n){
                flag = 1;
                break;
            }
            for(j=i,k=0;k<=n;k++){
            float temp = a[j][k];
            a[j][k]=a[j+c][k];
            a[j+c][k]=temp;
        }
        }
        for ( j=0;j<n;j++){
            if(i!=j){
                float p = a[j][i]/a[i][i];
                
                for (k=0;k<=n;k++)
                    a[j][k]=a[j][k]-(a[i][k])*p;
            }
        }
    }
    return flag;
}
static void printresult(float a[][],int n,int flag){
    System.out.print("result is : ");
    
    if (flag ==2)
        System.out.println("infinite solutions exists ");
    else if (flag == 3)
        System.out.println("no solution exists");
    else {
        for ( int i = 0;i<n;i++)
            System.out.print(a[i][n]/a[i][i]+"");
    }
}
static int CheckConsistency(float a[][], int n, int flag)
{
    int i, j;
    float sum;
     
    
    flag = 3;
    for (i = 0; i < n; i++)
    {
        sum = 0;
        for (j = 0; j < n; j++)    
            sum = sum + a[i][j];
        if (sum == a[i][j])
            flag = 2;    
    }
    return flag;
}
        
    public static void main(String[] args) {
        float a[][] = {{ 1, 2, 3, 9 },
                    { -1, 3, 0, -4 },
                    { 2, 5, 5, 17 }};
                     
    // Order of Matrix(n)
    int n = 3, flag = 0;
     
    // Performing Matrix transformation
    flag = performoperation(a, n);
     
    if (flag == 1)    
        flag = CheckConsistency(a, n, flag);
 
    // Printing Final Matrix
    System.out.println("Final Augmented Matrix is : ");
    printMatrix(a, n);
    System.out.println("");
     
    // Printing Solutions(if exist)
    printresult(a, n, flag);
    }
    
}
