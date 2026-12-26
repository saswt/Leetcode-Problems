import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // Since bulb numbers are between 1 and 100, use a fixed boolean array
        boolean[] isOn = new boolean[101];
        
        // Toggle the state of each bulb encountered
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }
        
        // Collect all bulbs that remain on in ascending order
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}