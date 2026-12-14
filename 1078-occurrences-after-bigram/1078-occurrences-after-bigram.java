class Solution {
    public String[] findOcurrences(String text, String first, String second) {
        String[] arr = text.split(" ");
        ArrayList<String> list = new ArrayList<>();
        for(int i=0; i+2<arr.length; i++){
            if (arr[i].equals(first) && arr[i + 1].equals(second)) {
                list.add(arr[i + 2]);
            }
        }
        return list.toArray(new String[0]);
    }
}