#include<stdio.h>
int main(){
    FILE *fp;
    fp=fopen("text.txt","r");
    char c;
    while((c=getc(fp)) != EOF){
        printf("%c", c);
    }
    fclose(fp);
}