#include<iostream>
using namespace std;


int main(){

// Define pi for precision
const double Pi =3.14159265358979323846;
double radius, area, circumference;

cout << "=========================================\n";
cout << "enter the radius of the cirle\n";
cin >> radius ;
area = Pi * (radius * radius );
cout << "the area of the cirle is ";
cout << area ;
circumference = 2 * Pi * radius;
cout << "\n the circumference of the cirle is ";
cout << circumference ;

return 0;

}