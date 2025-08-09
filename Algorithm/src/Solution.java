/**
 * @ClassName: Solution
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/5/27 11:53
 * Version：1.0
 */
public class Solution{

    public int singleNumber(int nums[]){

        int result = 0;
        for(int i = 0; i < nums.length; i++) {
            result ^= nums[i];
        }
        return result;
    }

}
