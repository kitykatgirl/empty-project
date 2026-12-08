public class cipher {
    public static String cipherCeasar(String stringToCipher, int key){
        String ciphered = "";
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        if (key > 26){
            key = key % 26;
        }
        String movedAlphabet;
        if (key < 0){
            key = -key;
            movedAlphabet = alphabet.substring(alphabet.length() - key) + alphabet.substring(0,alphabet.length()- key);
        }
        else{
            movedAlphabet = alphabet.substring(key) + alphabet.substring(0, key);
        }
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

    public static String cipherCeasar2(String stringToCipher, int key){
        String ciphered = "";
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < stringToCipher.length(); i++) {
            char letter = stringToCipher.charAt(i);
            int code = (int)letter + key;
            if (letter == ' '){
                ciphered = ciphered + ' ';
            }
            else{
                if (code>(int)'z'){
                    code = code - 26;
                }
                if (code<(int)'a'){
                    code = code + 26;
                }
                ciphered = ciphered + (char)code;
            }
        }
        return ciphered;
    }

    public static String cipherSquare(String stringToCipher){
        String ciphered = "";
        int side = 1;
        while (side*side < stringToCipher.length()){
            side++;
        }
        for (int i = 0; i < side; i++) {
            for (int j = 0; j < stringToCipher.length(); j=j+side) {
                ciphered += stringToCipher.charAt(i);
            }
        }
        return ciphered;
    }
}
