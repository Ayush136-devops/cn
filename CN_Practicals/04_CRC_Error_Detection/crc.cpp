#include <iostream>
using namespace std;


// Perform XOR division
void divide(int data[], int gen[], int n, int k) {


    for (int i = 0; i <= n - k; i++) {


        if (data[i] == 1) {


            for (int j = 0; j < k; j++) {
                data[i + j] = data[i + j] ^ gen[j];
            }
        }
    }
}


int main() {
    int n, k;
    int data[100], gen[100];


    cout << "Enter length of data word: ";
    cin >> n;


    cout << "Enter data bits: ";
    for (int i = 0; i < n; i++) {
        cin >> data[i];
    }


    cout << "Enter length of generator: ";
    cin >> k;


    cout << "Enter generator bits: ";
    for (int i = 0; i < k; i++) {
        cin >> gen[i];
    }


    int total = n + k - 1;
    int temp[200] = {0};


    // SENDER SIDE


    // Copy data bits and append zeros
    for (int i = 0; i < n; i++) {
        temp[i] = data[i];
    }


    // Perform division
    divide(temp, gen, total, k);


    // Display CRC remainder
    cout << "\nCRC Remainder: ";


    for (int i = n; i < total; i++) {
        cout << temp[i] << " ";
    }


    // Display transmitted codeword
    cout << "\nTransmitted Message: ";


    for (int i = 0; i < n; i++) {
        cout << data[i] << " ";
    }


    for (int i = n; i < total; i++) {
        cout << temp[i] << " ";
    }


    // RECEIVER SIDE


    int received[200];


    cout << "\n\nEnter received message: ";


    for (int i = 0; i < total; i++) {
        cin >> received[i];
    }


    // Perform division again
    divide(received, gen, total, k);


    // Check remainder
    int error = 0;


    cout << "\nReceiver Remainder: ";


    for (int i = n; i < total; i++) {
        cout << received[i] << " ";


        if (received[i] != 0) {
            error = 1;
        }
    }


    if (error == 0) {
        cout << "\nNo error detected.";
    } else {
        cout << "\nError detected.";
    }


    cout << endl;


    return 0;
}
