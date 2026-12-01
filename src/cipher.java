public class cipher {
    public static String cipherCeasar(String stringToCipher, int key){
        String ciphered = "";
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        if (key > 26){
            key = key % 26;
        }
        String movedAlphabet = alphabet.substring(key) + alphabet.substring(0, key);
        for (int i = 0; i < stringToCipher.length(); i++) {
            char letter = stringToCipher.charAt(i);

            if (letter == ' '){
                ciphered = ciphered + ' ';
            }
            else{
                int index = alphabet.indexOf(letter);
                ciphered = ciphered + movedAlphabet.charAt(index);
            }
        }

        return ciphered;
    }
}
