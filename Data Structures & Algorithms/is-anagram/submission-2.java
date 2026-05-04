class Solution {
    public boolean isAnagram(String s, String t) {


            if(s.length()!= t.length()){
                return false ;
                
            }
           int[]hash= new int [255];


        

           for(int i= 0;i<s.length() ; i++ ){

            
                hash[s.charAt(i)]+=1;


            


           }

           for(int i = 0 ;i<t.length() ; i++){


                hash[t.charAt(i)]--;

           } 

            for(int  i: hash){
                if(i!=0){
                    return false;


                }
            }

    return true;
    
            
            
    }
}
