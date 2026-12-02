class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int o= 0;
        int z= 0;
        for(int stud : students){
            if(stud == 0) z++;
            else o++;
        }
        for(int sandwich : sandwiches){
            if(sandwich == 0){
                if(z== 0){
                    return o;
                }
                z--;
            }
            else{
                if(o== 0){
                    return z;
                }
                o--;
            }
        }
        return 0;
    }
}