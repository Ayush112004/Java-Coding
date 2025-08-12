import java.util.Scanner;

public class StackUsingArray {
    int cap,top;
    int a[];
    public StackUsingArray(int cap){
        this.cap=cap;
        int top=-1;
        a=new int[cap];
    }
    public boolean push(int x){
        if(top>=cap-1){
            System.out.println("Stack overflow");
            return false;
        }
        a[++top]=x;
        return true;
    }

    public int pop(int x){
        if(top<0){
            System.out.println("Stack underflow");
            return 0;
        }
        return a[top--];
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int cap=sc.nextInt();
        StackUsingArray s = new StackUsingArray(cap);
        for(int i=0;i<11;i++){
            s.push(i);
        }
        for(int i=0;i<11;i++){
            s.pop(i);
        }

    }
}
