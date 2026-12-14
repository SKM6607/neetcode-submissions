class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        int totalLength = 0;
        for (int i = 0; i < strs.size(); i++) {
            String currentString = strs.get(i);
            int currentLength = currentString.length();
sb.append("S*").append(currentLength).append("*").append(currentString).append("*");
            totalLength += currentLength;
        }
        return sb.append("TL*" + totalLength).toString();
    }

    public List<String> decode(String str) throws NumberFormatException {
        List<String> list = new ArrayList<>();  
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            StringBuilder sb = new StringBuilder();
            if (ch == 'S') {
                // FIND LENGTH
                StringBuilder lengthOfString = new StringBuilder();
                int pos = i + 2;
                for (; pos < str.length(); pos++) {
                    char ch2 = str.charAt(pos);
                    if (ch2 == '*')
                        break;
                    lengthOfString.append(ch2);
                }
                String lenStr = lengthOfString.toString();
                int length;
                try {
                    length = Integer.parseInt(lenStr);
                } catch (NumberFormatException e) {
                    length = 0;
                    continue;
                }
                pos++;
                for (int j = pos; j < pos + length; j++) sb.append(str.charAt(j));
                list.add(sb.toString());
            }
        }
        return list;
    }
}
