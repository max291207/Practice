#include<stdio.h>
#include<string.h>

void bag_it(int rows, int column, char sentence[], char bag[rows][column]){
    int i = 0, j = 0, k = 0;
    while (sentence[i]!='\0'){
        if(sentence[i]!=' '){
            bag[j][k++] = sentence[i];
        }
        else if(sentence[i]==' ' && sentence[i+1]!=' '){
            bag[j++][k] = '\0';
            k=0;
        }
        i++;
    }
    bag[j][k]='\0';
    for (j++; j<rows; j++){
        bag[j][0]='\0';
    }
}

void display_bag(int rows, int columns, char bag[rows][columns]){
    for(int i = 0; i<rows; i++){
        for(int j = 0; j<columns; j++){
            if(bag[i][j]!='\0')
                printf("%c", bag[i][j]);
            else{
                printf(" ");
                break;
            }
        }
    }    
}


int main(){
    char sentence[100], bag[10][20]; 
    char word[20];

    //getting input
    printf("enter sentence : ");
    fgets(sentence, 100, stdin);
    printf("enter word : ");
    fgets(word, 20, stdin);

    //finding length 
    int len = strlen(word);
    int size = strlen(sentence);
    len-=1;
    size-=1;
    sentence[size]='\0'; //to remove that \n 

    //displaying bag
    bag_it(10, 20, sentence, bag);  
    display_bag(10, 20, bag); printf("\n");
    int j;
    for(int i = 0; i<10; i++){
        int match = 1;
        for(j = 0; j<len; j++){
            if (bag[i][j]!=word[j]){
                match = 0;
                break;
            }
        }
        if(match){
            if(bag[i][j]!='\0')
            match=0;
            else
            match=1;
        }
        if (match==0){
            for (int k = 0; bag[i][k]!='\0'; k++){
                printf("%c", bag[i][k]);
            }
        }
        printf(" ");
    }
    return 0;
}

