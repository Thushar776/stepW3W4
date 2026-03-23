import java.util.*;

public class ClientRiskRanking {

    static class Client {
        String name;
        int riskScore;
        double accountBalance;

        public Client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }

        public String toString() {
            return name + ":" + riskScore + "($" + accountBalance + ")";
        }
    }

    // Bubble Sort ascending by riskScore
    public static void bubbleSortRisk(Client[] clients) {
        int swaps = 0;
        int n = clients.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                    swapped = true;
                    System.out.println("Swap: " + clients[j] + " ↔ " + clients[j + 1]);
                }
            }
            if (!swapped) break;
        }
        System.out.println("BubbleSort ascending: " + Arrays.toString(clients) + " // Swaps: " + swaps);
    }

    // Insertion Sort descending by riskScore, then accountBalance ascending
    public static void insertionSortRisk(Client[] clients) {
        for (int i = 1; i < clients.length; i++) {
            Client key = clients[i];
            int j = i - 1;
            while (j >= 0) {
                boolean shift = false;
                if (clients[j].riskScore < key.riskScore) shift = true;
                else if (clients[j].riskScore == key.riskScore && clients[j].accountBalance > key.accountBalance)
                    shift = true;

                if (shift) {
                    clients[j + 1] = clients[j];
                    j--;
                } else break;
            }
            clients[j + 1] = key;
        }
        System.out.println("InsertionSort descending: " + Arrays.toString(clients));
    }

    // Print top N highest risk clients
    public static void topRiskClients(Client[] clients, int topN) {
        System.out.print("Top " + topN + " risks: ");
        for (int i = 0; i < Math.min(topN, clients.length); i++) {
            System.out.print(clients[i].name + "(" + clients[i].riskScore + ")");
            if (i != topN - 1 && i != clients.length - 1) System.out.print(", ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Client[] clients = new Client[]{
                new Client("clientC", 80, 1500.0),
                new Client("clientA", 20, 5000.0),
                new Client("clientB", 50, 3000.0)
        };

        // Bubble Sort demo ascending
        bubbleSortRisk(Arrays.copyOf(clients, clients.length));

        // Insertion Sort descending
        Client[] descClients = Arrays.copyOf(clients, clients.length);
        insertionSortRisk(descClients);

        // Top 10 risks (or fewer if array smaller)
        topRiskClients(descClients, 10);
    }
}