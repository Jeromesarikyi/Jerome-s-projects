#include <iostream>
#include <string>
using namespace std;

int main(){
    // variable
    int age = 20;
    double price = 0.99;
    char grade = 'A';
    string name = "chris";
    bool isStudent = true;
    
    //constants
    const double Pi =3.14159265358979323846;
    const int maxscore = 100;

    //output
    cout << "********************************************************************************************************\n";
    cout << "this it a demo\n";
    cout << age <<endl << price <<endl << grade <<endl <<name << isStudent <<endl <<Pi <<endl << maxscore <<endl;
    cout << "*********************************************************************************************************\n";

    //input
    int userage;
    cout << "******************************\n";
    cout << " Enter your age   \n";
    cin >> userage;
    cout << "You entered : " << userage <<endl;

    //if statement
    cout << "\nif statement\n";
    if (userage >= 18){
        cout << "You are old\n";
    }
    else if (userage >=13){ 
        cout << "you are teen\n";
    }
    else{  
        cout << "go to the island\n";
    }

    //loop
        //
        //for
        cout << "for loop\n";
        for ( int i = 1; i<=5; i++/*+1 each runn*/){
            cout << i <<"\n";
        }

        //while
        cout << "while loop\n";
        int count = 3;
        while (count > 0 ){
            cout << count << "\n";
            count--;//-1each run
        }

        //do-while
        cout << "Do-while\n";
        int num1;
        do{
            cout << "enter a positive number:  ";
            cin >> num1;
        }while (num1 = 0);
        cout << "\n You entered: " << num1;

    //array
    cout << "\n ARRAY \n";
    int scores[5] ={88, 87, 97, 78, 81};
        // print one member of the string
        cout << "first  score" << scores[0];
        cout << "\nfifth score" << scores[4];
        //print all
        cout << "\nprint all scores\n";
        for (int i = 0; i < 5; i++){
            cout << scores[i] <<" \n";
        }
    //string as array
    string word1 = "Aura"; 
    cout << "\n word: " << word1 ;
    cout << "\nfirst letter : " << word1[0];
    cout << "\nlength : " << word1.length();

    return 0;
    
}
