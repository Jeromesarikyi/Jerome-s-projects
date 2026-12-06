#include <iostream>
#include <string>
using namespace std;
int main() {
    cout << "VOTING SYSTEM\n";
    
    int age;
    char citizen;
    string country;

    cout << "\nenter your age :";
    cin >> age;
    cout << "\nARE  YOU A CITIZEN OF GHANA(y/n) :";
    cin >> citizen;

    switch ((age > 18)|| citizen== 'y'){
        default:
        cout << "\nYou're eligible to vote";
        break;
    }
    switch ((age < 18)|| citizen== 'n'){
        default:
        cout << "\nYou're not eligible to vote";
        break;
    }
    switch ((age > 18)|| citizen== 'n'){
        default:
        cout << "\nYou're not eligible to vote";
        break;
    }
return 0;
}