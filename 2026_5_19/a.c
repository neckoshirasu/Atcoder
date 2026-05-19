#include <stdio.h>
#include <string.h>
#include <math.h>


int main(void) {

    printf("Hello World\n");

    //正数入力
    int x;
    scanf("%d", &x);
    //整数出力
    printf("%d\n", x);

    int a, b;
    scanf("%d %d", &a, &b);

    char s[100];
    scanf("%s", s);
    
    int n = 100;
    int a[n];
    for(int i = 0; i < n; i++) {
        scanf("%d", &a[i]);
    }

    for(int i = 0; i < n; i++) {
        printf("%d ", a[i]);
    }
    printf("\n");

    for(int i = 0; i < 10; i++) {
        printf("%d\n", i);
    }

    int i = 0;

    while(i < 10) {
        printf("%d\n", i);
        i++;
    }

    if(x > 0) {
        printf("positive\n");
    }
    else if(x == 0) {
        printf("zero\n");
    }
    else {
        printf("negative\n");
    }


    char s[] = "hello";

    printf("%lu\n", strlen(s));
    
    if(strcmp(s1, s2) == 0) {
        printf("same\n");
    }

    double x = pow(2, 3);
    

    return 0;
}