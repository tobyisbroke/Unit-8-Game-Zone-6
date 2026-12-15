import java.util.Scanner;

public class DoesItHaveLegs
{
    private static class Node
    {
        String text;
        Node yes;
        Node no;

        Node(String text)
        {
            this.text = text;
        }

        Node(String text, Node yes, Node no)
        {
            this.text = text;
            this.yes = yes;
            this.no = no;
        }

        boolean isAnimal()
        {
            return yes == null && no == null;
        }
    }

    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args)
    {
        Node root = new Node(
            "Does the animal you are thinking of have legs?",
            new Node("Dog"),
            new Node("Snake"));

        boolean playAgain = true;
        while (playAgain)
        {
            playRound(root);
            playAgain = askYesNo("Do you want to play again?");
            System.out.println();
        }

        System.out.println("Thanks for playing!");
        input.close();
    }

    public static void playRound(Node root)
    {
        Node parent = null;
        boolean lastAnswerWasYes = false;
        Node current = root;

        while (!current.isAnimal())
        {
            boolean answer = askYesNo(current.text);
            parent = current;
            lastAnswerWasYes = answer;
            if (answer)
            {
                current = current.yes;
            }
            else
            {
                current = current.no;
            }
        }

        boolean correct = askYesNo("Is it " + withArticle(current.text) + "?");
        if (correct)
        {
            System.out.println("Yay! I win.");
        }
        else
        {
            System.out.println("I give up.");
            String newAnimal = askText("What was your animal?");
            String question = askText("Type a question for which the answer is Yes for "
                + current.text + " but No for " + newAnimal + ".");

            Node newQuestion = new Node(question, current, new Node(newAnimal));

            if (lastAnswerWasYes)
            {
                parent.yes = newQuestion;
            }
            else
            {
                parent.no = newQuestion;
            }
        }
    }

    public static boolean askYesNo(String prompt)
    {
        while (true)
        {
            System.out.print(prompt + " (yes/no) ");
            String answer = input.nextLine().trim().toLowerCase();
            if (answer.equals("yes") || answer.equals("y"))
            {
                return true;
            }
            if (answer.equals("no") || answer.equals("n"))
            {
                return false;
            }
            System.out.println("Please answer yes or no.");
        }
    }

    public static String askText(String prompt)
    {
        String text = "";
        while (text.isEmpty())
        {
            System.out.print(prompt + " ");
            text = input.nextLine().trim();
        }
        return text;
    }

    public static String withArticle(String animal)
    {
        char first = Character.toLowerCase(animal.charAt(0));
        if (first == 'a' || first == 'e' || first == 'i' || first == 'o' || first == 'u')
        {
            return "an " + animal;
        }
        return "a " + animal;
    }
}