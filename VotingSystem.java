import javax.swing.JOptionPane;

public class VotingSystem {

    static String[] candidates = {"Alice", "Bob", "Charlie"};
    static int[] votes = {0, 0, 0};

    public static void main(String[] args) {
        int choice;

        do {
            String menu =
                    "=== Online Voting System ===\n" +
                    "1. View Candidates\n" +
                    "2. Cast Vote\n" +
                    "3. View Vote Count\n" +
                    "4. Show Winner\n" +
                    "5. Exit\n\n" +
                    "Enter your choice:";

            choice = Integer.parseInt(
                    JOptionPane.showInputDialog(menu)
            );

            switch (choice) {
                case 1:
                    viewCandidates();
                    break;
                case 2:
                    castVote();
                    break;
                case 3:
                    viewVoteCount();
                    break;
                case 4:
                    showWinner();
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null,
                            "Thank you for using the Voting System!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                            "Invalid choice!");
            }

        } while (choice != 5);

        System.exit(0);
    }

    static void viewCandidates() {
        String msg = "Candidates List:\n";
        for (int i = 0; i < candidates.length; i++) {
            msg += (i + 1) + ". " + candidates[i] + "\n";
        }
        JOptionPane.showMessageDialog(null, msg);
    }

    static void castVote() {
        viewCandidates();
        int vote = Integer.parseInt(
                JOptionPane.showInputDialog("Enter candidate number to vote:")
        );

        if (vote >= 1 && vote <= candidates.length) {
            votes[vote - 1]++;
            JOptionPane.showMessageDialog(null,
                    "Vote cast successfully!");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Invalid candidate number!");
        }
    }

    static void viewVoteCount() {
        String msg = "Vote Count:\n";
        for (int i = 0; i < candidates.length; i++) {
            msg += candidates[i] + " : " + votes[i] + " votes\n";
        }
        JOptionPane.showMessageDialog(null, msg);
    }

    static void showWinner() {
        int maxVotes = votes[0];
        int winnerIndex = 0;

        for (int i = 1; i < votes.length; i++) {
            if (votes[i] > maxVotes) {
                maxVotes = votes[i];
                winnerIndex = i;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Winner is: " + candidates[winnerIndex]);
    }
}
