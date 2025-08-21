package Hello_World_med_input;

import java.util.Scanner; //Importerer Scanner for å lese data

public class Hello_User {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); //Lager ett Objekt fra scanner klassen for å bruke metodene

        System.out.print("Hva er ditt Fornavn: "); //Spør om input (print, istedenfor println, for at input felt er på samme linje)
        String Fornavn = input.next(); //input

        System.out.print("Hva er ditt Etternavn: "); //Spør om input
        String Etternavn = input.next(); //Input

        String FulltNavn = Fornavn + " " + Etternavn ; //kombinerer Fornavn og Etternavn til en string

        System.out.println("Tenk at jeg, " + FulltNavn + ", har naila oblig 1 allerede!");
    } //slutt på metoden main
} //slutt på klassen
