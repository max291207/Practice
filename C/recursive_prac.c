#include<stdio.h>
long factorial(int n){
    if(n==1){
        return 1;
    }
    return n*factorial(n-1);
}

long power(int n, int m){
    if (m==1){
        return n;
    }
    return n*power(n, m-1);
}

int main(){
    int n, m;
    scanf("%d %d", &n, &m);
    printf("factorail: %ld\n", factorial(n));
    printf("n power m : %ld", power(n, m));
    return 0;
}