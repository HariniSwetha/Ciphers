package EnigmaMachine;

public class EnigmaMachine {

    private String rotor;
    private String reflector;
    private int rotorPosition;

    public EnigmaMachine(String rotor, String reflector, int initialPosition) {
        this.rotor = rotor;
        this.reflector = reflector;
        this.rotorPosition = initialPosition;
    }

    public char encrypt(char character) {
        // Rotate rotor
        rotorPosition = (rotorPosition + 1) % 26;

        // Pass through rotor
        int index = (character - 'a' + rotorPosition) % 26;
        char afterRotor = rotor.charAt(index);

        // Pass through reflector
        char afterReflector = reflector.charAt(afterRotor - 'a');

        // Pass back through rotor
        index = (rotor.indexOf(afterReflector) - rotorPosition + 26) % 26;
        char afterRotorReverse = (char) ('a' + index);

        return afterRotorReverse;
    }
}
