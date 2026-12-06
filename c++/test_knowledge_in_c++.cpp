#include <iostream>
#include <string>
using namespace std;

void findMax (int arr[],int size){
    int max1= 0;
    for(int z = 0; z < size ; z++){
        
        if (max1 < arr[z]){
            max1 = arr[z];
        }
    }
    cout << max1 <<endl;
}

void calculateArea(double length ,double width){
    int sum;
    sum = length * width;
    cout << sum;
}

int main(){
     const float PI = 3.14159;
     cout << PI << endl;

     int x = 5 , y = 10;
     cout << (x > y ? "Greater":"Smaller")<<endl;

     int score = 70;
     string result = (score >= 70 ? "Pass":"Fail");
     cout << result<<endl;

     for (int i=2; i<21; i=i+2){
        cout << i <<" ";
     }
     cout << endl;

     int matris [3][4]={
        {1 ,2 ,3 ,4},
        {5 ,6 ,7 ,8},
        {9, 10 ,11, 12}
     };
     for(int j=0; j<3; j++){
        for(int g=0; g<4; g++){
            cout << matris [j][g] << " ";
        }
     cout <<endl;
    }
    cout << endl;
    cout << endl;
    cout << endl;

int k[7];
k[0]=6;
k[1]=7;
k[2]=5;
k[3]=4;
k[4]=2;
k[5]=k[3]*k[4];
k[6]=k[2]+k[3];
for(int p = 0; p < 7 ; p++){
    cout << k[p] <<" ";
}

cout << endl;
cout << endl;
int m =0;
while(m <= 10){
    cout << m <<" ";
    m++; 
    }
cout << endl;
cout << endl;

int score1[5]={85,90,78,92,88};
int sum = 0;
for(int s = 0; s < 5 ; s++){
    sum += score1[s];
    
}
cout << sum ;
cout << endl;
cout << endl;
int size;
size = sizeof(score1) / sizeof(score1[0]);


findMax( score1,size);

double length = 5;
double width = 3;
calculateArea(length , width);


return 0;
}