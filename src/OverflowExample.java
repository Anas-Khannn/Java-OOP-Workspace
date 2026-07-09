public class OverflowExample {

    public static void main(String[] args) {

        int maxInt = 2147483647;
        byte maxByte = 127;

        System.out.println("Maximum value of int: " + maxInt);
        System.out.println("Maximum value of byte: " + maxByte);

        System.out.println("Overflow example with int: " + (maxInt + 1));
        System.out.println("Overflow example with byte: " + (byte)(maxByte + 1));

        System.out.println("Underflow example with int: " + (Integer.MIN_VALUE - 1));
        System.out.println("Underflow example with byte: " + (byte)(Byte.MIN_VALUE - 1));
    }
}
