public class A6 {
    public static void main(String[] args) {
        int p=3;
        int q=7;
        int r=9;

        p=(1+4)+r;
        p=(p+3)&q;
        p=(q&3)+q;

        System.out.println(p+q+r);
    }
}
