class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groupOfAnagrams=new ArrayList<>();
        String chk="null";
        int slen=strs.length;
        for(int i=0 ; i<slen ;i++){
            char[] refStr=strs[i].toCharArray();
            List<String> list=new ArrayList<>();
            if(strs[i].equals(chk)) continue;
            list.add(strs[i]);
            Arrays.sort(refStr);
            for(int j=i+1; j<slen; j++){
                char[] str=strs[j].toCharArray();
                Arrays.sort(str);
                if(Arrays.equals(refStr,str)) {
                    list.add(strs[j]);
                    strs[j]=chk;
                }
            }
            groupOfAnagrams.add(list);
        }
        return groupOfAnagrams;
    }
}
