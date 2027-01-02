class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                list.add(ch -'0');
            }
        }
        Collections.sort(list);
        for (int i = list.size() - 2; i >= 0; i--) {
            if (list.get(i) < list.get(list.size() - 1)) {
                return list.get(i);
            }
        }
        return -1;
    }
}