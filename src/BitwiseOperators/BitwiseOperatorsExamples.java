package BitwiseOperators;

public class BitwiseOperatorsExamples {
    public static void main(String[] args) {
        int a = 12; // 1100 in binary
        int b = 5;  // 0101 in binary

        // AND operator
        int andResult = a & b; // 1100 & 0101 = 0100 (4 in decimal)
        System.out.println("a & b = " + andResult);

        // OR operator
        int orResult = a | b; // 1100 | 0101 = 1101 (13 in decimal)
        System.out.println("a | b = " + orResult);

        // XOR operator
        int xorResult = a ^ b; // 1100 ^ 0101 = 1001 (9 in decimal)
        System.out.println("a ^ b = " + xorResult);

        // NOT operator
        int notResult = ~a; // ~1100 = 0011 (in binary, 2's complement = -13 in decimal)
        System.out.println("~a = " + notResult);

        // Left shift operator
        int leftShiftResult = a << 2; // 1100 << 2 = 110000 (48 in decimal)
        System.out.println("a << 2 = " + leftShiftResult);

        // Right shift operator
        int rightShiftResult = a >> 2; // 1100 >> 2 = 0011 (3 in decimal)
        System.out.println("a >> 2 = " + rightShiftResult);

        // Unsigned right shift operator
        int unsignedRightShiftResult = a >>> 2; // 1100 >>> 2 = 0011 (3 in decimal)
        System.out.println("a >>> 2 = " + unsignedRightShiftResult);
    }
}
