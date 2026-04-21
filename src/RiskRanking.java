import java.util.*;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return name + "(" + riskScore + ")";
    }
}

public class RiskRanking {
    public static void bubbleSortAsc(Client[] clients) {
        int n = clients.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Bubble Sort Swaps: " + swaps);
    }

    public static void insertionSortDesc(Client[] clients) {
        for (int i = 1; i < clients.length; i++) {
            Client key = clients[i];
            int j = i - 1;
            // Sort by Risk Descending, then Balance
            while (j >= 0 && (clients[j].riskScore < key.riskScore || 
                  (clients[j].riskScore == key.riskScore && clients[j].accountBalance < key.accountBalance))) {
                clients[j + 1] = clients[j];
                j--;
            }
            clients[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Client[] clients = {
            new Client("C", 80, 1000), 
            new Client("A", 20, 5000), 
            new Client("B", 50, 2000)
        };

        bubbleSortAsc(clients);
        System.out.println("Ascending: " + Arrays.toString(clients));
        
        insertionSortDesc(clients);
        System.out.println("Descending: " + Arrays.toString(clients));
    }
}