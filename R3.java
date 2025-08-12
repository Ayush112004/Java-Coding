public class R3{
    static void print(int n){
        if(n==0){
            return;
        }
        System.out.println("Pre");
        print(n-1);
        System.out.println("In");
        print(n-1);
        System.out.println("Post");
    }
    public static void main(String[] args) {
        print(2);
    }
}