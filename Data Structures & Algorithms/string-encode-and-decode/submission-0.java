class Solution {
    String delimiter = "#";

    public String encode(List<String> strs) {
        String result = "";
        for(String s:strs)
            result = result + String.valueOf(s.length()) + delimiter + s;
        return result;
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
