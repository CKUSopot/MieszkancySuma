/**
 * 3. Wzorując się na przykładzie 1 napisz program MieszkancySuma, który – podobnie jak
 * w zadaniu 2 – założy tablicę przechowującą informację o liczbie osób zamieszkującą 3
 * budynki w każdym po 10 mieszkań. Program powinien wypełniać ją losową liczbą
 * (całkowitą) mieszkańców z przedziału 1-8 a następnie wyliczyć sumę mieszkańców
 * mieszkających w każdym z trzech budynków.
 */
public class MieszkancySuma {
    public static void main(String[] args) {
        final int ileBud = 3;
        final int ileLokalow = 10;
        int[][] meszkancy = new int[ileBud][ileLokalow];
        for (int bud = 0; bud < ileBud; bud++) {
            int suma = 0;
            System.out.printf("--------Blok numer %d:\n", bud+1);
            for (int lokal = 0; lokal < ileLokalow; lokal++) {
                meszkancy[bud][lokal] = (int) (Math.round(Math.random()*7) + 1);
                if(meszkancy[bud][lokal] == 1)
                    System.out.printf("W mieszkanie numer %d jest %d mieszkaniec\n", lokal+1, meszkancy[bud][lokal]);
                else
                    System.out.printf("W mieszkanie numer %d są %d mieszkancow\n", lokal+1, meszkancy[bud][lokal]);
                suma += meszkancy[bud][lokal];
            }
            //double srednia = suma / ileLokalow;
            System.out.printf("Suma mieszkańców mieszkających w bloku %d jest: %d\n", bud+1, suma);
        }
    }
}