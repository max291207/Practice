#include<stdio.h>
#include<math.h>

int main()
{
    int degree, terms;
    printf("Enter angle in degrees and number of terms : ");
    scanf("%d %d", &degree, &terms);
    float sine = 0.0;
    double radian = degree*(3.14159265359/180);
    printf("radians = %lf\n", radian);

    for (int i = 0; i<terms; i++)
    {
        double factorial = 1;
        for (int j = 1; j<= 2*i+1; j++)
        {
            factorial *= j;
        }
        sine += pow(radian, 2*i+1)*pow(-1, i)/factorial;
    }
    printf("The value of sin(%d) upto %d terms = %f", degree, terms, sine);
    return 0;
}