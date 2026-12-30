class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        ArrayList<String> list = new ArrayList<>();
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);    //map each string index of array
        }
        for (int i = 0; i < arr.length; i++) {           // keep the strings that appear only once, in array order
            if (map.get(arr[i]) == 1) {
                list.add(arr[i]);
            }
        }
        if (list.size() < k) {       //if k value is more than the one's in the list
            return "";
        }
        return list.get(k - 1);      // index starts at 0
    }
}