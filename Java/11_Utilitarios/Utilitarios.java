public class Utilitarios {
    public static double maior(double a,double b){return a>b?a:b;}
    public static double maior(double a,double b,double c){return maior(maior(a,b),c);}
    public static double maior(double a,double b,double c,double d){return maior(maior(a,b,c),d);}
    public static void main(String[] args){System.out.println(maior(3,9));System.out.println(maior(3,9,4));System.out.println(maior(3,9,4,12));}
}
