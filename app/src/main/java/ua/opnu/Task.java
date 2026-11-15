package ua.opnu;

import java.util.*;

public class Task {
    public static void main(String[] args) {

    }

    public void removeShorterStrings(List<String> list) {
        int startIndex = (list.size() / 2) * 2 - 2;

        for (int i = startIndex; i >= 0; i -= 2) {
            if (list.get(i).length() > list.get(i + 1).length()) {
                list.remove(i + 1);
            }
            else {
                list.remove(i);
            }
        }
    }

    public void stutter(List<String> list) {
        for (int i = list.size() - 1; i >= 0; i--) {
            list.add(i, list.get(i));
        }
    }

    public void switchPairs(List<String> list) {
        int startIndex = (list.size() / 2) * 2 - 2;
        String temp;
        for (int j = startIndex; j >= 0; j -= 2){
            temp = list.get(j);
            list.set(j, list.get(j + 1));
            list.set(j + 1, temp);
        }
    }

    public void removeDuplicates(List<String> list) {
        for (int i = list.size() - 1; i > 0; i--) {
            if (list.get(i).equals(list.get(i - 1))) {
                list.remove(i);
            }
        }
    }

    public void markLength4(List<String> list) {
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i).length() == 4) {
                list.add(i, "****");
            }
        }
    }

    public boolean isPalindrome(Queue<Integer> queue) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        int size = queue.size();
        for (int i =0; i < size; i++){
            int val = queue.poll();
            stack.push(val);
            queue.offer(val);
        }

        boolean isPal = true;

        for (int i = 0; i < size; i++) {
            int qVal = queue.poll();
            int sVal = stack.pop();

            if (qVal != sVal) {
                isPal = false;
            }

            queue.offer(qVal);
        }
        return isPal;
    }

    public void reorder(Queue<Integer> queue) {
        int size = queue.size();
        int negative = 0;

        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < size; i++) {
            int n = queue.poll();
            if (n < 0) {
                stack.push(n);
                negative++;
            }
            else {
                queue.offer(n);
            }
        }

        while(!stack.isEmpty()){
            queue.offer(stack.pop());
        }

        for (int i = 0; i < size - negative; i++){
            queue.offer(queue.poll());
        }
    }

    public void rearrange(Queue<Integer> queue) {
        ArrayDeque<Integer> oddNumbers = new ArrayDeque<>();
        int size = queue.size();

        for (int i = 0; i < size; i++) {
            int el = queue.poll();
            if (el % 2 == 0) {
                queue.offer(el);
            }
            else {
                oddNumbers.offer(el);
            }
        }

        while (!oddNumbers.isEmpty()) {
            queue.offer(oddNumbers.poll());
        }
    }

    public int maxLength(Set<String> set) {
        int maxSize = 0;

        for (String el: set){
            maxSize = Math.max(maxSize, el.length());
        }
        return maxSize;
    }

    public void removeEvenLength(Set<String> set) {
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().length() % 2 == 0) {
                iterator.remove();
            }
        }
    }

    public int numInCommon(List<Integer> list1, List<Integer> list2) {
        Set<Integer> common = new HashSet<>(list1);
        common.retainAll(new HashSet<>(list2));
        return common.size();
    }

    public boolean isUnique(Map<String, String> map) {
        Set<String> values = new HashSet<>(map.values());
        return values.size() == map.size();
    }

    public Map<String, Integer> intersect(Map<String, Integer> map1, Map<String, Integer> map2) {
        Map<String, Integer> result = new HashMap<>();
        for (String key : map1.keySet()) {
            if (map2.containsKey(key) && map1.get(key).equals(map2.get(key))) {
                result.put(key, map1.get(key));
            }
        }
        return result;
    }

    public Map<String, Integer> reverse(Map<Integer, String> map) {
        Map<String, Integer> result = new HashMap<>();
        for (int key : map.keySet()) {
            String value = map.get(key);
            if (!result.containsKey(value) || key > result.get(value)) {
                result.put(value, key);
            }
        }
        return result;
    }

    public int rarest(Map<String, Integer> map) {
        Map<Integer, Integer> counts = new HashMap<>();

        for (int value : map.values()) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
        }

        int rarestValue = 0;
        int smallestCount = Integer.MAX_VALUE;

        for (int value : counts.keySet()) {
            int count = counts.get(value);
            if (count < smallestCount || count == smallestCount && value < rarestValue) {
                smallestCount = count;
                rarestValue = value;
            }
        }

        return rarestValue;
    }

    public int maxOccurrences(List<Integer> list) {
        Map<Integer, Integer> counts = new HashMap<>();
        int max = 0;

        for (int value : list) {
            int count = counts.getOrDefault(value, 0) + 1;
            counts.put(value, count);

            if (count > max) {
                max = count;
            }
        }

        return max;
    }

}
