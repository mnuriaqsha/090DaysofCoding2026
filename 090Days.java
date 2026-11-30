import java.util.Scanner;
public class Day90 {
static void pemain(String n, String k, String ng){
System.out.println("Nama   : "+ n);
System.out.println("Klub   : "+ k);
System.out.println("Negara : "+ ng);
System.out.println("======================");
}
public static void main(String []args){
Scanner hi = new Scanner (System.in);

System.out.print("Masukkan nama: ");  
    String n = hi.nextLine();  
    System.out.print("Masukkan klub: ");  
    String k = hi.nextLine();  
    System.out.print("Masukkan Negara: ");  
    String ng = hi.nextLine();  
      
    pemain("Lamine Yamal","Barcelona","Spanyol");  
    pemain("Kliyan Mbappe","Real Madrid","France");  
      
    pemain(n, k, ng);  
      
}

}

Tulis ulang ai
