class Solution {
    String delimiter = "#";

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder(); 
        for(String s:strs)
        {
            encoded.append(s.length()).append(delimiter).append(s);
        }

        return encoded.toString();


    }

    public List<String> decode(String str) {
    List<String> decodedList = new ArrayList<>();
    int i = 0;

    while (i < str.length()) {
        int j = i;
        while (str.charAt(j) != '#') {
            j++;
        }
        int len = Integer.parseInt(str.substring(i, j));
        i = j + 1 + len;
        decodedList.add(str.substring(j + 1, i));
    }

    return decodedList;
}

}
