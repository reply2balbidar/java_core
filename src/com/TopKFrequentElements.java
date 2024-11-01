import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopKFrequentElements
{
    public static List<Integer> topKFrequent(int[] nums, int k) {
        // Count the frequency of each element in the array
        Map<Integer, Long> countMap = Arrays.stream(nums).boxed().collect(
                                     Collectors.groupingBy(Function.identity(),Collectors.counting()));
        
        return countMap.entrySet().stream().sorted(
            (e1,e2)-> Long.compare(e2.getValue(), e1.getValue()))
            .limit(k)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
	public static void main(String[] args) {
	   int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        System.out.println(topKFrequent(nums, k));
	
	}
}
