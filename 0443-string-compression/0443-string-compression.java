class Solution {
    public int compress(char[] chars) {
        int n  = chars.length;
        int index = 0;
        int i = 0;

        while(i<n){
            char curr_char = chars[i];
            int count =0 ;

            //find duplicates
            while(i<n && chars[i]==curr_char){
                count++;
                i++;
            }

            //assign work
            chars[index]=curr_char;
            index++;

            if(count>1){
                String str = Integer.toString(count);

                for(int j = 0 ; j<str.length();j++){
                    chars[index++]=str.charAt(j);
                }
            }
        }
       return index;
    }
}