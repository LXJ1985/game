package com.lxj;

import java.util.Random;

/**
 * @ClassName: GetSum
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/4/29 18:12
 * Version：1.0
 */
public class GetSum {
    public static void main(String[] args) {
        GetSum sum = new GetSum();
        int num_one=0;
        int num_two=0;
        int num_three=0;
        int counter = 0;
        String txt = "";
        while (true){
            num_one = sum.random_get_num()[new Random().nextInt(504)];
            num_two = sum.random_get_num()[new Random().nextInt(504)];
            num_three = sum.random_get_num()[new Random().nextInt(504)];

            txt = num_one + "" + num_two + "" + num_three + "";
            if(sum.check_dup(txt)) continue;
            if (num_one + num_two == num_three){
                System.out.println(num_one + "+" + num_two + "=" + num_three);
                counter++;
                if(counter<100)continue;
                break;
            }
        }
    }

    public boolean check_dup(String txt){
        int i;
        int j;
        boolean flag = false;
        for(i=0;i<txt.length();i++) {
            for (j = i + 1; j < txt.length(); j++) {
                if (txt.substring(i, i + 1).equals(txt.substring(j, j + 1))) {
                    flag = true;
                }
            }
        }
//        System.out.println(txt + "："+flag);
        return flag;
    }

    public int num(int a,int b, int c){
        return a*100 + b*10 + c;
    }
    public int[] random_get_num(){
        //get a random num
        int[] num = new int[504];
        int counter=0;
        for(int i=1;i<10;i++)
        {
            for(int j=1;j<10;j++)
            {
                if(j==i)continue;
                for(int k=1;k<10;k++)
                {
                    if(k==i || k==j)continue;
                    num[counter] = num(i, j, k);
                    counter++;
                }
            }
        }
        return num;
    }

    public int random_get_num(int a){
        //get a random num
        int num = 0;
        int counter=0;
        for(int i=1;i<10;i++)
        {
            for(int j=1;j<10;j++)
            {
                if(j==i)continue;
                for(int k=1;k<10;k++)
                {
                    if(k==i || k==j)continue;
                    if(counter != a) {
                        break;
                    }
                    num = num(i, j, k);
                    //System.out.println(num);
                    counter++;
                }
            }
        }
        return num;
    }
}
