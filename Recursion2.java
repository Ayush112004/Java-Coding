public class Recursion2{
    // static void print(int n,int p){
    //     if(p==0){
    //         return;
    //     }
    //     System.out.println((int)Math.pow(n, p));
    //     print(n, p-1);
    // }

    static void print(int n,int p){
            if(p==0){
                return;
            }
            if(p%2==0){
                System.out.println((int)Math.pow(n, p/2)* (int)Math.pow(n, p/2));
            }
            else{
                System.out.println((int)Math.pow(n, p/2)* (int)Math.pow(n, p/2)*n);
            }
            print(n, p-1);
        }
    public static void main(String[] args) {
        print(5, 2);
    }
}