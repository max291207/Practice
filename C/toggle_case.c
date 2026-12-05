#include<stdio.h>
#include<string.h>

int main(){
    char sentence[100];
    fgets(sentence, 100, stdin);
    int i = 0;
    while(sentence[i]!='\0'){
        if (sentence[i]>=65 && sentence[i]<=90){
            sentence[i]+=32;
        }
        else if (sentence[i]>=97 && sentence[i]<=122){
            sentence[i]-=32;
        }
        i++;
    }
    puts(sentence);
    return 0;
}