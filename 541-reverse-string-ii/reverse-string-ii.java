class Solution {
    public String reverseStr(String s, int k) {

        char []ans=s.toCharArray();
      for(int start=0;start<ans.length;start+=2*k) { 
        int i=start;
        int j=Math.min(start+k-1,ans.length-1);

        while (i<j){
            char temp=ans[i];
            ans[i]=ans[j];
            ans[j]=temp;
            i++;
            j--;
        }}
        return new String(ans);
    }
}