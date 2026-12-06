#include <iostream>
#include <string>
#include <vector>
#include <cstdlib>
#include <algorithm>
using namespace std;

int main() {


    vector<string> questions = {
        "What is the capital of Ghana?",
        "What is the capital of USA?",
        "What is the capital of France?",
        "What language is used to style web pages?",
        "What does CPU stand for?",
        "What is 10 + 15?",
        "What is the capital of Japan?",
        "What language runs inside a web browser?",
        "What is the capital of China?"
    };

    vector<string> answers = {
        "accra",
        "new york",
        "paris",
        "css",
        "central processing unit",
        "25",
        "tokyo",
        "javascript",
        "japan"
    };

    int live = 1;
    int score = 0;
    string playerInput;

    cout << "==============================\n";
    cout << "      KANGAROO GAME        \n";
    cout << "==============================\n";
    cout << "Answer the questions correctly!\n";
    cout << "One wrong answer = Game Over.\n";
    cout << endl;

    while (live > 0) {

        int index = rand() % questions.size();
        string currentQuestion = questions[index];
        string correctAnswer   = answers[index];

        cout << "Question: " << currentQuestion << endl;
        cout << "Your answer: ";
        getline(cin, playerInput);

        // Make player input lowercase
        transform(playerInput.begin(), playerInput.end(), playerInput.begin(), ::tolower);

        if (playerInput == correctAnswer) {
            score = score + 1;
            cout << "Correct! Score: " << score << endl;
        } else {
            live = live - 1;
            cout << "Wrong! The answer was: " << correctAnswer << endl;
            cout << "GAME OVER. Final Score: " << score << endl;
        }

        cout << endl;
    }


    return 0;
}
