#include <iostream>
#include <cstdlib>
using namespace std;


int main(){
    int num1;
    int num2;
    int num3;
    int num4;

    
    cout << "===============================================\n";
    cout << "enter the numbers\n ";
    cin >> num1;
    cin >> num2;
    cin >> num3;
    cin >> num4;
    cout << "===============================================\n";
    cout << "\n";
    system("cls"); // clears the screen
    cout << "===============================================\n";
    if (num1>num2 && num1>num3 && num1>num4){
        cout << num1;
        cout << "  is the maximum number\n";
    }
    else if (num2>num1 && num2>num3 && num2>num4){
        cout << num2;
        cout << "  is the maximum number\n";
    }
    else if (num3>num2 && num3>num1 && num3>num4){
        cout << num3;
        cout << "  is the maximum number\n";
    }
    else if (num4>num1 && num4>num3 && num4>num2){
        cout << num4;
        cout << "is the maximum number\n";
    }
    else{
        cout << num4;
        cout << "  is the number same\n";
    }
    if (num1<num2 && num1<num3 && num1<num4){
        cout << num1;
        cout << "  is the minimum number\n";
    }
    else if (num2<num1 && num2<num3 && num2<num4){
        cout << num2;
        cout << "  is the minimum number\n";
    }
    else if (num3<num1 && num3<num1 && num3<num4){
        cout << num3;
        cout << " is the minimum number\n";
    }
    else if (num4<num1 && num4<num3 && num4<num2){
        cout << num4;
        cout << "is the minimum number\n";
    }
    else{
        cout << num4;
        cout << "  are the same\n";
    }
cout << "\n===============================================";
    
return 0;
}