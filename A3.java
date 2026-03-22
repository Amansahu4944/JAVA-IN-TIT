public class A3 {
    public static void main(String[] args) {
        
    
    int pp=2;
    int qq=9;
    int rr=5;

    pp=(pp&rr)+pp;
    rr=rr+rr;
    rr=(rr+rr)&rr;
    System.out.println(pp+qq+rr);


}
}