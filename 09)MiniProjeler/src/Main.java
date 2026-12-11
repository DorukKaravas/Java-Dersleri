
import java.util.Random;
import java.util.Scanner;

//5 tahmin hakkıyla sayı tahmin oyunu
public class Main {

    public static void main(String[] args) {
        //sayıyı rastgele seç
        Random myRandom = new Random();
        int sayi = myRandom.nextInt(101);
        
        //Kullaniciya oyunu anlatalim ve tahminini alalim
        Scanner myScanner = new Scanner(System.in);
        System.out.println("0 ile 100 arasinda bir sayi tuttum 5 hakkin var tahmin et; Tahminini alayim: ");
        
        int sayac = 1;
        
        while(sayac <= 5){
            int tahmin = myScanner.nextInt();
            sayac++;
            if(sayi > tahmin){
                System.out.println("Daha buyuk bir sayi sec");
            }
            if(sayi < tahmin){
                System.out.println("Daha kucuk bir sayi sec");
            }
            if(sayi == tahmin){
                System.out.println("Tebrikler dogru tahmin ettin");
                break;
            }
        }
    }
    
}
