package fatihbiricik;

import java.util.Random;
import java.util.Scanner;

public class fatihBiricikGame {

    int[][] kart1;
    int[][] kart2;
    int[] randomPermütasyon;

    fatihBiricikCard<Integer> card1 = new fatihBiricikCard<>();
    fatihBiricikCard<Integer> card2 = new fatihBiricikCard<>();

    public fatihBiricikGame(int[][] kart1, int[][] kart2, int[] randomPermütasyon) {
        this.kart1 = kart1;
        this.kart2 = kart2;
        this.randomPermütasyon = randomPermütasyon;
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        int[] rndNumbers = randomPermütasyon(randomPermütasyon);
        int cinko1Counter = 1;
        int cinko2Counter = 1;
        int permütasyonCounter = 0;
        card1.card(kart1);
        card2.card(kart2);
        System.out.println("Kart1--------------------------------");
        card1.printCard();
        System.out.println("Kart2--------------------------------");
        card2.printCard();
        System.out.println("Sayi Cekmek icin ENTER tusuna basiniz. Cikis icin ise 'exit' yaziniz.");
        while (card1.tombala() && card2.tombala()) {
            String kullanici = scanner.nextLine();

            if (kullanici.equals("")) {
                card1.search(rndNumbers[permütasyonCounter]);
                card2.search(rndNumbers[permütasyonCounter]);

                System.out.println("Kart1--------------------------------");
                card1.printCard();
                System.out.println("Kart2--------------------------------");
                card2.printCard();
                if (card1.cinko()) {
                    System.out.println("1. Oyuncu " + cinko1Counter++ + ". cinko yapti");
                }
                if (card2.cinko()) {
                    System.out.println("2. Oyuncu " + cinko2Counter++ + ". cinko yapti");
                }
                System.out.println("Cekilen Sayi : " + rndNumbers[permütasyonCounter++]);
                System.out.println("Sayi Cekmek icin ENTER tusuna basiniz. Cikis icin ise 'exit' yaziniz.");

            } else if (kullanici.equals("exit")) {
                System.out.println("Oyundan cikildi.");
                break;
            } else {
                System.out.println("Yanlış Girdiniz Tekrar giriniz.");
            }

        }
        if (!card1.tombala() || !card2.tombala()) {
        System.out.println("Kart1--------------------------------");
        card1.printCard();
        System.out.println("Kart2--------------------------------");
        card2.printCard();
        }
        if (!card1.tombala() && !card2.tombala()) {

            System.out.println("Iki Oyuncu da Tombala Yapti.");
        } else if (!card1.tombala()) {
            System.out.println("1. Oyuncu Tombala yapti");
        } else if(!card2.tombala()) {
            System.out.println("2. Oyuncu Tombala yapti");
        }
    }

    public int[] randomPermütasyon(int[] randomPermütasyon) { // random çekilecek sayıları oluşturan kod
        if (randomPermütasyon.length > 0) {
            return randomPermütasyon;
        } else {
            Random rand = new Random();
            int counter = 0;
            int[] permütasyon = new int[90];
            for (int i = 0; i < 90; i++) {
                while (true) {  // Dizi içerisinde olmayan sayı bulana kadar sonsuz döngüde dönücek
                    int number = rand.nextInt(1, 91);
                    for (int j = 1; j < permütasyon.length; j++) { // dizinin içerisinde random sayı var mı onu kontrol ediyor
                        if (number == permütasyon[j]) {
                            counter++;
                            break;
                        }
                    }
                    if (counter == 0) { // eğer random sayı dizinin içinde yok ise sayıyı diziye ekliyip sonsuz döngüyü kırıyor
                        permütasyon[i] = number;
                        break;
                    }
                    counter = 0;
                }
            }
            return permütasyon;
        }
    }

}
