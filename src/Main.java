import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ApiClient apiClient = new ApiClient();
        System.out.println("Inserisci il numero di domande da prendere:");
        int amount = sc.nextInt();

        System.out.println(apiClient.fetchQuestion(amount, "easy", "multiple"));
    }
}
