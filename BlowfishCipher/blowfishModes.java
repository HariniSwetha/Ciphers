import java.util.Arrays;
public class blowfishModes 
{
    public static byte[] pad(byte[] data, int blocksize)
    {
        int padLen = blocksize - (data.length % blocksize);
        byte[] padded = Arrays.copyOf(data, data.length + padLen);
        Arrays.fill(padded, data.length, padded.length, (byte) padLen);
        return padded;
    }

    public static byte[] unpad(byte[] data)
    {
        int padLen = data[data.length - 1];
        return Arrays.copyOf(data,data.length-padLen);
    }

    public static byte[] encryptECB(blowfish bf, byte[] plaintext)
    {
        plaintext = pad(plaintext, 8);
        byte[] ciphertext = new byte[plaintext.length];

        for(int i = 0; i<plaintext.length; i+=8)
        {
            int L = ((plaintext[i] & 0xFF) << 24) | ((plaintext[i+1] & 0xFF) << 16) |
            ((plaintext[i+2] & 0xFF)<< 8) | (plaintext[i+3] & 0xFF);

            int R = ((plaintext[i+4] & 0xFF) << 24) | ((plaintext[i+5] & 0xFF) << 16) |
            ((plaintext[i+6] & 0xFF)<<8) | (plaintext[i+7] & 0xFF);

            int[] encrypt = bf.encryptBlock(L,R);

            ciphertext[i] = (byte)(encrypt[0] >>> 24);
            ciphertext[i+1] = (byte)(encrypt[0] >>> 16);
            ciphertext[i+2] = (byte)(encrypt[0] >>> 8);
            ciphertext[i+3] = (byte)(encrypt[0]);
            ciphertext[i+4] = (byte)(encrypt[1] >>> 24);
            ciphertext[i+5] = (byte)(encrypt[1] >>> 16);
            ciphertext[i+6] = (byte)(encrypt[1] >>> 8);
            ciphertext[i+7] = (byte)(encrypt[1]);
        }

        return ciphertext;
    }

    public static byte[] decryptECB(blowfish bf, byte[] ciphertext)
    {
        byte[] plaintext = new byte[ciphertext.length];


        for(int i = 0; i<ciphertext.length; i+=8)
        {
            int L = ((ciphertext[i] & 0xFF) << 24) | ((ciphertext[i+1] & 0xFF) << 16) |
            ((ciphertext[i+2] & 0xFF)<<8) | (ciphertext[i+3] & 0xFF);

            int R = ((ciphertext[i+4] & 0xFF) << 24) | ((ciphertext[i+5] & 0xFF) << 16) |
            ((ciphertext[i+6] & 0xFF)<<8) | (ciphertext[i+7] & 0xFF);

            int[] decrypt = bf.decryptBlock(L, R);

            plaintext[i] = (byte)(decrypt[0] >>> 24);
            plaintext[i+1] = (byte)(decrypt[0] >>> 16);
            plaintext[i+2] = (byte)(decrypt[0] >>> 8);
            plaintext[i+3] = (byte)(decrypt[0]);
            plaintext[i+4] = (byte)(decrypt[1] >>> 24);
            plaintext[i+5] = (byte)(decrypt[1] >>> 16);
            plaintext[i+6] = (byte)(decrypt[1] >>> 8);
            plaintext[i+7] = (byte)(decrypt[1]);
        }

        return unpad(plaintext);
    }
}