public class Problem2 {
    public static void main(String[] args) {
        int suit = (int) (Math.random() * 4) + 1;
        String suitName = "";
        int rank = (int) (Math.random() * 13) + 2;
        String rankName = ""    ;

        switch (suit) {
            case 1:
                suitName = "clubs";
                break;
            case 2:
                suitName = "diamonds";
                break;
            case 3:
                suitName = "hearts";
                break;
            case 4:
                suitName = "spades";
                break;
            default: break;
        }

        switch (rank) {
            case 2:
                rankName = "two";
                break;
            case 3:
                rankName = "three";
                break;

            case 4:
                rankName = "four";
                break;
            case 5:
                rankName = "five";
                break;
            case 6:
                rankName = "six";
                break;
            case 7:
                rankName = "seven";
                break;
            case 8:
                rankName = "eight";
                break;
            case 9:
                rankName = "nine";
                break;
            case 10:
                rankName = "ten";
                break;
            case 11:
                rankName = "Jack";
                break;
            case 12:
                rankName = "Queen";
                break;
            case 13:
                rankName = "King";
                break;
            case 14:
                rankName = "Ace";
                break;
        }

        System.out.println(rankName + " of " + suitName);
    }
}
