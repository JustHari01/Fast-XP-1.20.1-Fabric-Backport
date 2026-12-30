package dev.justhari.fastxp;

public final class CheckRepeat {
    public static void main(String[] args) {
        Repeat repeat = new Repeat();
        int checks = 0;
        for (int rate = 0; rate <= 50; rate++) {
            for (int available = 0; available <= 51; available++) {
                repeat.release();
                for (int tick = 0; tick < 3; tick++) {
                    int limit = available;
                    int[] calls = {0};
                    repeat.run(rate, () -> ++calls[0] <= limit);
                    int budget = tick == 0 ? Math.min(rate, 1) : rate;
                    if (calls[0] != Math.min(available + 1, budget)) throw new AssertionError();
                    checks++;
                }
            }
        }
        System.out.println("PASS repeat budget and early stop: " + checks);
    }
}

