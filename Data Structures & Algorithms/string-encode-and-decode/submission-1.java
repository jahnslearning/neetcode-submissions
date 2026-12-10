class Solution {
    String delimiter = "#";

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for(String s:strs)
            result.append(s.length()).append(delimiter).append(s);
        return result.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedList = new ArrayList<String>();
        int i=0;
        while(i < str.length())
        {
            int j = i;
            while(str.charAt(j)!='#')
                j++;
            
            int len = Integer.parseInt(str.substring(i, j));
            
            decodedList.add(str.substring(j+1, j + len + 1));
            i = j + len + 1;

        }
        return decodedList;


    }
}
