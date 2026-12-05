#include<stdio.h>
#include<string.h>

int main(){
    char sentence[100]; //replace str(setence) with len, it increases big O notation apparently
    
    printf("enter ");
    fgets(sentence, 100, stdin);
    int flag = 0;
    for (int i = 0; i<strlen(sentence)/2 - 1; i++){
    if (sentence[i]!=sentence[strlen(sentence)-i-2]) 
        flag = 1;
        break;
    }
    if (flag==0){
        printf("its a palindrome");
    }
    else{
        printf("its not");
    }
    return 0;
}