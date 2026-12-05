#include<stdio.h>
#include<ctype.h>
int main(){
    FILE *fp=fopen("text.txt", "r");
    char c;
    while((c=fgetc(fp))!=EOF){
        printf("%c", toupper(c));
    }
}