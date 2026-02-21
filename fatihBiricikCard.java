package fatihbiricik;

import java.util.Random;

/**
 *
 * @author Fatih
 */
public class fatihBiricikCard<T> {

    fatihBiricikNode<Integer> head;
    boolean isCinko = false;

    void card(int[][] card) {
        Random rand = new Random();
        if (card.length > 0) {

            fatihBiricikNode<Integer> temp = null;
            fatihBiricikNode<Integer> above = null;

            for (int i = 0; i < card.length; i++) {
                fatihBiricikNode<Integer> rowHead = new fatihBiricikNode<>(null); // Satır başı için geçici düğüm
                if (i == 0) {
                    head = rowHead;
                } else {
                    above.down = rowHead;
                }
                above = rowHead;
                temp = rowHead;
                for (int j = 0; j < card[0].length; j++) {
                    if (card[i][j] != -1) {
                        fatihBiricikNode<Integer> newNode = new fatihBiricikNode<>(card[i][j]);
                        temp.next = newNode;
                        temp = temp.next;
                    }
                }
            }

        } else {
            // 3 satır ve 9 sütun için düğümleri oluştur
            fatihBiricikNode<Integer> temp = null;
            fatihBiricikNode<Integer> above = null;

            for (int i = 0; i < 3; i++) {
                fatihBiricikNode<Integer> rowHead = new fatihBiricikNode<>(null); // Satır başı için geçici düğüm
                if (i == 0) {
                    head = rowHead;
                } else {
                    above.down = rowHead;
                }
                above = rowHead;
                temp = rowHead;
                int bosluk = 0;

                for (int j = 0; j < 9; j++) {

                    if (bosluk < 4 && rand.nextInt(9 - j) < 4 - bosluk) {
                        bosluk++;
                    } else {
                        while (true) {
                            int randomNumber = 0;
                            if (j < 8) {
                                randomNumber = j * 10 + rand.nextInt(10);
                            } else {
                                randomNumber = j * 10 + rand.nextInt(11);
                            }
                            if (isThere(randomNumber)) {
                                if (randomNumber != 0) {
                                    fatihBiricikNode<Integer> newNode = new fatihBiricikNode<>(randomNumber); // Rastgele veri olarak 0-99 arası bir sayı
                                    temp.next = newNode;
                                    temp = temp.next;
                                    break;

                                }
                            }
                        }
                    }
                }
            }
        }

    }

    public boolean isThere(int data) {
        int counter = 0;
        fatihBiricikNode<Integer> row = head;
        while (row != null) {
            fatihBiricikNode<Integer> col = row;
            while (col != null) {

                if (col.data != null) {
                    if (col.data == data) {
                        counter++;

                    }
                }

                col = col.next;
            }

            row = row.down;
        }

        if (counter == 0) {
            return true;
        } else {
            return false;
        }
    }

    public void printCard() {
        int counter = 0;
        int xCounter = 0;
        if (head == null) {
            System.out.println("Empty Linked List.");
        } else {
            fatihBiricikNode<Integer> row = head;
            while (row != null) {
                fatihBiricikNode<Integer> col = row;
                counter = 0;
                xCounter = 0;
                while (col != null) {

                    if (col.data != null) {
                        while (true) {
                            if (col.data - counter * 10 <= 9) {
                                if (col.isThere == true) {
                                    System.out.print(String.format("%5s", col.data + "*"));

                                } else {
                                    System.out.print(String.format("%5s", col.data));
                                }
                                counter++;
                                break;
                            } else if (col.data == 90 && xCounter == 4) {
                                if (col.isThere == true) {
                                    System.out.print(String.format("%5s", col.data + "*"));

                                } else {
                                    System.out.print(String.format("%5s", col.data));
                                }
                                counter++;
                                break;
                            } else {
                                System.out.print(String.format("%5s", "X"));
                                counter++;
                                xCounter++;
                            }

                        }
                    }
                    col = col.next;
                }
                for (int i = 0; i < 4 - xCounter; i++) {
                    System.out.print(String.format("%5s", "X"));
                }
                System.out.println();
                row = row.down;
            }
        }
    }

    public boolean cinko() {
        fatihBiricikNode<Integer> row = head;
        int counter = 0;
        int colCounter = 0;
        while (row != null) {
            fatihBiricikNode<Integer> temp = row;
            // Satır boyunca düğümleri dolaş ve aranan değeri ara
            while (temp != null) {
                // Aranan değer ile düğümün değerini karşılaştır
                if (temp.isThere == true) {
                    counter++;
                }
                temp = temp.next; // Sonraki düğüme geç
            }
            if (counter == 5) {
                colCounter++;

            }
            counter = 0;
            row = row.down; // Bir sonraki satıra geç
        }

        if (colCounter == 1 && isCinko == false) {
            isCinko = true;
            return true;
        } else if (colCounter == 2 && isCinko == true) {
            isCinko = false;
            return true;
        } else {
            return false;
        }
    }

    public boolean tombala() {
        fatihBiricikNode<Integer> row = head;
        int counter = 0;
        // Satırları dolaş
        while (row != null) {
            fatihBiricikNode<Integer> temp = row;

            // Satır boyunca düğümleri dolaş ve aranan değeri ara
            while (temp != null) {
                // Aranan değer ile düğümün değerini karşılaştır
                if (temp.isThere == true) {
                    counter++;
                }
                temp = temp.next; // Sonraki düğüme geç
            }
            row = row.down; // Bir sonraki satıra geç
        }
        if (counter == 15) {
            return false;
        } else {
            return true;
        }
    }

    void search(int search) {
        fatihBiricikNode<Integer> row = head;

        // Satırları dolaş
        while (row != null) {
            fatihBiricikNode<Integer> temp = row;

            // Satır boyunca düğümleri dolaş ve aranan değeri ara
            while (temp != null) {
                // Aranan değer ile düğümün değerini karşılaştır
                if (temp.data != null && temp.data.equals(search)) {
                    // Düğümde aranan değer bulundu, işaretle
                    temp.isThere = true;
                    break; // Arama işlemini sonlandır
                }
                temp = temp.next; // Sonraki düğüme geç
            }
            row = row.down; // Bir sonraki satıra geç
        }
    }
}
