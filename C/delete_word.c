#include<stdio.h>
#include<string.h>
int main(){
    char sentence[100], final_str[100]; 
    char word[20];

    //getting input
    printf("enter sentence : ");
    fgets(sentence, 100, stdin);

    printf("enter word : ");
    fgets(word, 20, stdin);

    //finding length of word
    int len = strlen(word);
    len-=1;

    //finding length of sentence
    int size = strlen(sentence);
    size-=1;
    sentence[size]='\0'; //to remove that \n 
    int i = 0, j, k = 0;
    while (sentence[i]!='\0'){

        //assuming the word matches already
        int flag = 1;
        for (j = 0; j<len; j++){ //checking if it doesn't match
            if (sentence[i+j]!=word[j]){
                flag = 0;
                break;
            }
        }
        if(flag && (i == 0 || sentence[i - 1] == ' ') && (sentence[i+j]=='\0' || sentence[i+j]==' ')){ //also checks if its the end of the word, deleted delete", first 6 letters match, but last letter is left out, so this checks it
            i+=j; //skips over the word
        }
        final_str[k++] = sentence[i++];
    }
    puts(final_str);
    return 0;
}