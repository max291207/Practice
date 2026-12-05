#include<stdio.h>
int main(){
    FILE *fp1, *fp2;
    fp1=fopen("numbers.txt", "r");
    fp2=fopen("unique.txt", "a");
    int num, arr1[10], arr2[10];
    int i = 0;
    if(fp1==NULL){
        printf("fp1 null");
    }
    if(fp2==NULL){
        printf("fp2 null");
    }
    while(fscanf(fp1, "%d", &num)==1){
        arr1[i]=num;
        i++;
        printf("%d", num);
    }
    int count=i;

    fclose(fp1);
    fclose(fp2);
}