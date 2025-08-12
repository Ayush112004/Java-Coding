public class TOH {
    static int towerOfHanoi(int n, int from, int to, int aux) {
        towerOfHanoi(n-1,1, 3, 2);
        System.out.println("Move Disk" + n + "from" + from + "to" + to);
        towerOfHanoi(n-1, 3, 2, 1);
    }
    public static void main(String[] args) {
        System.out.println(towerOfHanoi(3, 1, 2, 3));
    }
}
