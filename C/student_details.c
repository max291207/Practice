#include<stdio.h>
struct student_details{
    char name[20];
    int roll;
    int marks[3];
};
int main(){
    struct student_details s[5];
    printf("name, roll, marks in 3\n");
    for (int i=0; i<3; i++){
        printf("student %d:\n", i+1);
        scanf("%s %d %d %d %d", s[i].name, &s[i].roll, &s[i].marks[0], &s[i].marks[1], &s[i].marks[2]);
    }
    for (int i=0; i<3; i++){
        printf("%s, roll number %d\n", s[i].name, s[i].roll);
        printf("total: %d, avg: %.2f\n", s[i].marks[0] + s[i].marks[1] + s[i].marks[2], (s[i].marks[0] + s[i].marks[1] + s[i].marks[2])/3.0);
    }
}