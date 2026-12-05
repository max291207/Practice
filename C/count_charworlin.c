#include<stdio.h>
int main(){
    FILE *fp;
    fp=fopen("text.txt", "r");
    int ch=0, words=0, lines=1, spaces=0;
    char c;
    while((c=getc(fp))!= EOF){
        ch++; 
        if(c==' ' || c=='\n'){
            if(spaces==0){
            words++;
            spaces++; //counting spaces so that we dont count multiple spaces as multiple words
            }
        }
        else{spaces=0;} //resetting spaces to 0 once new word starts

        if(c=='\n'){
            lines++; 
        }
    }
    fseek(fp, -1, SEEK_END);
    if((c=getc(fp))!=' ' && c!='\n'){ //if theres no white space, incrementing word to account for the last word(since theres no space)
        words++;
    }
    printf("\ncharacters: %d\nwords: %d\nlines: %d\n", ch, words, lines);
    fclose(fp);
}