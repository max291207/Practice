#include<stdio.h>
struct phone{
    char brand[20];
    struct processor{
        char brand[20];
        int cores;
    }cpu;
};
int main(){
    struct phone ph[2], *ptr;
    ptr = ph;
    for(int i=0; i<2; i++){
    printf("Enter phone brand | processor brand | cores\n");
    scanf(" %19[^\n] %19[^\n] %d", (ptr+i)->brand, (ptr+i)->cpu.brand, &(ptr+i)->cpu.cores);
    }
    for(int i = 0; i<2; i++){
    printf("phone brand: %s | processor brand: %s | %d cores \n", (ptr+i)->brand, (ptr+i)->cpu.brand, (ptr+i)->cpu.cores);
    }
}   