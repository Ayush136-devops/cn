#include <iostream>
using namespace std;


// Calculate parity
int calculateParity(int h[], int n, int p) {
    int parity = 0;


    for (int i = p; i <= n; i += 2 * p) {
        for (int j = i; j < i + p && j <= n; j++) {
            parity = parity ^ h[j];
        }
    }


    return parity;
}


int main() {
    int m, r = 0;


    cout << "Enter number of data bits (7 or 8): ";
    cin >> m;


    // Calculate number of parity bits
    while ((1 << r) < m + r + 1) {
        r++;
    }


    int n = m + r;
    int h[100] = {0};


    // SENDER SIDE


    cout << "Enter data bits: ";


    // Insert data bits at non-parity positions
    for (int i = n; i >= 1; i--) {
        if ((i & (i - 1)) != 0) {
            cin >> h[i];
        }
    }


    // Calculate and insert parity bits
    for (int p = 1; p <= n; p *= 2) {
        h[p] = calculateParity(h, n, p);
    }


    cout << "\nTransmitted Hamming Code: ";


    for (int i = n; i >= 1; i--) {
        cout << h[i] << " ";
    }


    // RECEIVER SIDE


    cout << "\n\nEnter received message: ";


    for (int i = n; i >= 1; i--) {
        cin >> h[i];
    }


    int error = 0;


    // Detect error
    for (int p = 1; p <= n; p *= 2) {
        if (calculateParity(h, n, p) != 0) {
            error += p;
        }
    }


    // Correct error
    if (error == 0) {
        cout << "\nNo error detected.";
    } else if (error <= n) {
        cout << "\nError detected at position: " << error;


        h[error] = h[error] ^ 1;


        cout << "\nCorrected message: ";


        for (int i = n; i >= 1; i--) {
            cout << h[i] << " ";
        }
    } else {
        cout << "\nError cannot be corrected.";
        return 0;
    }


    // Extract original data
    cout << "\nOriginal data: ";


    for (int i = n; i >= 1; i--) {
        if ((i & (i - 1)) != 0) {
            cout << h[i] << " ";
        }
    }


    cout << endl;


    return 0;
}
