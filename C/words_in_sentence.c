#include<stdio.h>
#include<string.h>
void main(){
    char sentence[100];
    int counter = 1;
    printf("enter a string :");
    fgets(sentence, 100, stdin);
    int i = 0;
    while (sentence[i]!='\0'){
        if (sentence[i]==' ' && sentence[i+1]!=' '){
            counter++; 
        }
        i++;
    }
    printf("number of words are : %d", counter);
}