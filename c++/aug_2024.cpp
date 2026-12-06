#include <iostream>
using namespace std;
//void fullname (string name){
//    cout <<"Your full name is " << name ;
//}
int main(){
    /*float result = 5%2;
    cout << result<< endl;
    int a=10;
    cout << a++;
    

    int day;
    cout << "Enter the day of the week.(NUMBERS ONLY)\nExample 1 for Sunday, 2 for Monday etc.\nUser:";
    cin >> day;
    switch (day)
    {
        case 1:
            cout << "it is Sunday";
            break;
        case 2:
            cout << "it is Monday";
            break;
        case 3:
            cout << "it is Tueday";
            break;
        case 4:
            cout << "it is Wednesday";
            break;
        case 5:
            cout << "it is Thursday";
            break;
        case 6:
            cout << "it is Friday";
            break;
        case 7:
            cout << "it is Satday";
            
        default:
            cout << "invalid input";
            break;
    }
    string name1;
    cout << "\nEnter your full name \n User:";
    
    getline(cin ,name1);
    fullname(name1);

    int array[5];
    int j=0;
    for(int i=0; i<5;i++){
        j+=i*i;
        array[i]=j;
        cout << array[i]<<endl;
    }
    
   int score[5]={20,30,50,40,10};
   int sum=0;
   int max= 0;
   int min =0;
   for(int i=0; i<5;i++){
    sum += score[i];
    if(max<score[i]){
        max=score[i];
    }
    if(max>score[i]){
        min=score[i];
    }

    cout << "the Total value is "<<sum<<"\nThe max is " << max <<"\nThe min is" <<min <<(i+5)<<i;
   }
   
    string cities[5];
    cout << "enter name of cities\n";
    for(int i=0;i<5;i++){
        cout << "Enter name of city " <<(i+1)<<"\nuser:";
        getline(cin,cities[i]);
    }
    for(int a=0;a<5;a++){
    for(int j=0;j<4;j++){
        string temp;
        if(cities[j]>cities[j+1]){
            temp=cities[j];
            cities[j]=cities[j+1];
            cities[j+1]=temp;
        }
        else{continue;}}
    }
    cout <<"ascending order\n";
    for(int k=0;k<5;k++){
        cout<<k<<". "<<cities[k]<<endl;
    }
   cout <<"helloe \t\t\t hee\n";
   cout<<"rfh \t\t\t heed";
   */
  for(int i=0;i<8;i++){
    for(int j=0;j<i;j++){
        cout << "*";
    }
    cout << endl;  
}
}