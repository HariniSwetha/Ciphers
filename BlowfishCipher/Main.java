import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        String keyStr = ab.next();
        String msg = ab.next();
        blowfish bf = new blowfish(keyStr.getBytes());
        System.out.println("The plaintext is: " + msg);

        byte[] ciphertext = blowfishModes.encryptECB(bf, msg.getBytes());
        System.out.println("The ciphertext is(hex): " + bytesToHex(ciphertext));

        byte[] decrypted = blowfishModes.decryptECB(bf, ciphertext);
        System.out.println("Decrypted: " + new String(decrypted));

        ab.close();
    }
    private static String bytesToHex(byte[] bytes)
    {
        StringBuilder sb = new StringBuilder();
        for(byte b : bytes)
        {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}