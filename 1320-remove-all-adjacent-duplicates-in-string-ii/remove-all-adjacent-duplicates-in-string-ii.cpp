class Solution {
public:
// isme count sirf tabhi badega jb same char hog atop p wrna new add hoga and uska count++
    string removeDuplicates(string s, int k) {
        stack<pair<char,int>>st;
        for(char ch:s){
            if(!st.empty() && st.top().first==ch){ // if same in continuation then increase count 
                st.top().second++;
            }
            else st.push({ch,1}); // if ni to add kro
            if(st.top().second==k)st.pop(); //if eql to count then pop
        }
        string ans="";
        while(!st.empty()){  // ans string banao
            auto p=st.top();
            st.pop();
            ans+=string(p.second,p.first);
        }
        // we need to reverse the ans as stack give us backward ans
        reverse(ans.begin(),ans.end());
        return ans;
        }
    
};