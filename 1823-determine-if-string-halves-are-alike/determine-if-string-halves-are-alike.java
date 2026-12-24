class Solution {
    public boolean halvesAreAlike(String s) {
        HashSet<Character>vowel=new HashSet<>(
            Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U')
        );
        int mid=s.length()/2;
        int count=0;
        for(int i=0;i<mid;i++){
            

            if(vowel.contains(s.charAt(i)))count++;
            if(vowel.contains(s.charAt(mid+i)))count--;
            
        }
        return count==0;
         

    }
}