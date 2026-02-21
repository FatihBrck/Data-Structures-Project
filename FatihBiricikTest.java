/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fatihbiricik;

/**
 *
 * @author Fatih
 */
public class FatihBiricikTest {

    public static void main(String[] args) {

        int[][] kart1 = {};// kart1 için istediğiniz sayıları girebilirsiniz -1 leri linked liste eklememektedir 
        int[][] kart2 = {}; // kart2 için istediğiniz sayıları girebilirsiniz -1 leri linked liste eklememektedir 
        int[] randomPermütasyon = {}; // istenilen sırada sayı çekilmesi için ayrılan dizi
        fatihBiricikGame game = new fatihBiricikGame(kart1, kart2, randomPermütasyon);
        game.startGame();
    }
}
