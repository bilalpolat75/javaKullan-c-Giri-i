import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        String kullanıcıadı;
        String sifre;
        Scanner klavye = new Scanner(System.in);
        System.out.println("kullanıcı adını giriniz: ");
        kullanıcıadı = klavye.nextLine();
        System.out.println("şifrenizi giriniz: ");
        sifre = klavye.nextLine();
        if (kullanıcıadı.equalsIgnoreCase("admin" )&& sifre.equals("1234")){
            System.out.println("GİRİŞ BAŞARILI");
        }
        else {
            System.out.println("GİRİŞ YAPILAMADI");
        }
    }
}