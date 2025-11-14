package DiffieHellman;

import java.math.BigInteger;
import java.security.SecureRandom;

public class DiffieHellman {

    private BigInteger privateKey;
    private BigInteger publicKey;
    private BigInteger sharedSecret;

    public DiffieHellman(BigInteger p, BigInteger g) {
        this.privateKey = new BigInteger(p.bitLength() - 1, new SecureRandom());
        this.publicKey = g.modPow(privateKey, p);
    }

    public BigInteger getPublicKey() {
        return publicKey;
    }

    public void generateSharedSecret(BigInteger otherPublicKey, BigInteger p) {
        this.sharedSecret = otherPublicKey.modPow(privateKey, p);
    }

    public BigInteger getSharedSecret() {
        return sharedSecret;
    }
}
