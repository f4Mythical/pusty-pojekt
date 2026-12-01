public class Szyfr {
    public static String szyfrujcezarem(String tekst, int klucz) {
        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder wynik = new StringBuilder();
        klucz = klucz % 26;
        for(int i = 0; i <tekst.length(); i++){
            char znak = tekst.charAt(i);
            if(znak == ' '){
                wynik.append(" ");
            }
            else {
                int pozycja = alfabet.indexOf(znak);
                int nowaPozycja = (pozycja + klucz + 26) % 26;
                wynik.append(alfabet.charAt(nowaPozycja));
            }

        }
        return wynik.toString();
    }

}
