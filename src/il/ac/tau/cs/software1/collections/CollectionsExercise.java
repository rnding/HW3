package il.ac.tau.cs.software1.collections;

import java.lang.classfile.constantpool.IntegerEntry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counter = new HashMap<>();

		for (Map<Character, Set<String>> map : mapsList)
		{
			for (Character key : map.keySet())
			{
				counter.putIfAbsent(key, new HashMap<>());
				for (String val : map.get(key))
				{
					counter.get(key).put(val, counter.get(key).getOrDefault(val,0) + 1);
				}
			}
		}

		System.out.println(counter);;

		Map<Character, Integer> result = new HashMap<>();

		for (Character key : counter.keySet())
		{
			Integer mostMatchedCounter = 0;
			for (String match : counter.get(key).keySet())
			{
				Integer currentMatches = counter.get(key).get(match);
				if (currentMatches > mostMatchedCounter)
				{
					mostMatchedCounter = currentMatches;
				}
			}
			result.put(key, mostMatchedCounter);			
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> lstCopy = new ArrayList<Integer>(lst);
		weirdComparator myComparator = new weirdComparator(p);
		Collections.sort(lstCopy, myComparator);	
		return lstCopy;
	}
}
