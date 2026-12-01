package AoC_2025;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class AoC_2025_day1part2 {
    public static void main(String[] args) throws IOException {
        List<String> items = Files.readAllLines(Path.of("large_input_day1_2025.txt"));

        int count = 0;
        int dial = 50;

        for (String item : items) {
            char dir = item.charAt(0);
            int steps = Integer.parseInt(item.substring(1));

            if (dir == 'R') {
                count += (dial + steps) / 100;
                dial = (dial + steps) % 100;
            } else if (dir == 'L') {
                if (dial == 0) {
                    count += steps / 100;
                } else if (steps >= dial) {
                    count += 1 + (steps - dial) / 100;
                }
                dial = Math.floorMod(dial - steps, 100);
            }
        }

        System.out.println(count);
    }
}