public class BitManipulation {
    // Exactly one value occurs once, and every other value occurs twice.
    public static int singleNumber(int[] values) {
        int result = 0;
        for (int value : values) result ^= value;
        return result;
    }

    private static int mask(int index) {
        if (index < 0 || index >= Integer.SIZE) {
            throw new IllegalArgumentException("Expected a bit index from 0 to 31");
        }
        return 1 << index;
    }

    public static boolean isSet(int value, int index) {
        return (value & mask(index)) != 0;
    }

    public static int clearBit(int value, int index) {
        return value & ~mask(index);
    }

    public static int countSetBits(int value) {
        int count = 0;
        while (value != 0) {
            value &= value - 1;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[] {4, 1, 2, 1, 2}));
        System.out.println(isSet(13, 2));
        System.out.println(clearBit(13, 2));
        System.out.println(countSetBits(13));
    }
}
