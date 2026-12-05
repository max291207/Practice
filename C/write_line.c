#include<stdio.h>
int main(){
    FILE *fp;
    fp=fopen("text.txt", "a");
    char line[50];
    printf("Enter line: ");fgets(line, sizeof(line), stdin);
    fputs(line, fp);
    fclose(fp);
}