package com.lxj;

import java.io.IOException;
import java.util.Scanner;

/**
 * @ClassName: getPrimeNum
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/5/2 18:34
 * Version：1.0
 */
public class getPrimeNum {
    public static void main(String[] args) throws IOException {
        Scanner sn = new Scanner(System.in);
        int n = sn.nextInt();
        System.out.println("enter number is:"+n);
//        getNum1(n);
        getSum2(n);

    }
    public static void getNum1(int n) {
        /** 把遍历的边界缩小到sqrt(N)。效率再次加快!
            因为如果一个数不是素数是合数，那么一定可以
            由两个自然数相乘得到，其中一个大于或等于它
            的平方根，一个小于或等于它的平方根。并且成
            对出现，所以只用计算到该数的平方根以下看除
            了1有没有该数的因数，若没有，则是素数。
        */

        Scanner sn = new Scanner(System.in);

        int num = 0;
        boolean sign;
        for(int i=2;i<(n/2);i++){
            if(i%2==0 && i!=2) continue;
            sign=true;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    sign=false;
                    break;
                }
            }
            if(sign){
                System.out.println(n+"以内的素数有"+i);
                num++;
            }
        }
        System.out.println(n+"以内的素数共有"+num+"个");
    }

    //求0~n-1的质数个数（埃氏筛选法）
    public static void getSum2(int n){
        int sum=0;
        int[] arr=new int[n];
        arr[0]=1;
        arr[1]=1;
        boolean flag;
        int now=2;
        while(now<n){
            for (int i = now+now; i < n; i+=now) {
                arr[i]=1;
            }
            flag=false;
            for (int i = now+1; i < n; i++) {
                if(arr[i]==0){
                    now=i;
                    flag=true;
                    break;
                }
            }
            if(!flag){
                break;
            }
        }
        for (int i = 0; i < n; i++) {
            if(arr[i]==0){
                System.out.println(n+"以内的素数有"+i);
                sum++;
            }
        }
        System.out.println(sum);
    }
}