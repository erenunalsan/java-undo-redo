import java.util.Scanner;

public class redoundo
{
    private Node text;
    private Stack undoStack;
    private Stack redoStack;

    private static class Node
    {
        char data;
        Node next;

        Node(char data)
        {
            this.data = data;
            this.next = null;
        }
    }

    private static class Stack
    {
        private Action act;
        private static class Action
        {
            String type;
            char character;
            Action next;

            Action(String type, char character)
            {
                this.type = type;
                this.character = character;
                this.next = null;
            }
        }

        public void chr(Action action)
        {
            action.next = act;
            act = action;
        }

        public Action pop()
        {
            if (act == null)
            {
                return null;
            }
            Action action = act;
            act = act.next;
            return action;
        }

        public boolean isEmpty()
        {
            return act == null;
        }
    }

    public redoundo()
    {
        text = null;
        undoStack = new Stack();
        redoStack = new Stack();
    }

    public void typeCharacter(char c)
    {
        Node newnod = new Node(c);
        if (text == null) {
            text = newnod;
        }
        else
        {
            Node current = text;
            while (current.next != null)
            {
                current = current.next;
            }
            current.next = newnod;
        }
        undoStack.chr(new Stack.Action("TYPE", c));
        redoStack = new Stack();
    }

    public void delete()
    {
        if (text != null)
        {
            if (text.next == null)
            {
                undoStack.chr(new Stack.Action("DELETE", text.data));
                text = null;
            }
            else
            {
                Node current = text;
                while (current.next.next != null)
                {
                    current = current.next;
                }
                undoStack.chr(new Stack.Action("DELETE", current.next.data));
                current.next = null;
            }
            redoStack = new Stack();
        }
        else
        {
            System.out.println("Nothing to delete");
        }
    }

    public void undo()
    {
        if (!undoStack.isEmpty())
        {
            Stack.Action lastAction = undoStack.pop();
            if (lastAction.type.equals("TYPE"))
            {
                if (text != null)
                {
                    if (text.next == null)
                    {
                        redoStack.chr(new Stack.Action("TYPE", text.data));
                        text = null;
                    }
                    else
                    {
                        Node current = text;
                        while (current.next.next != null)
                        {
                            current = current.next;
                        }
                        redoStack.chr(new Stack.Action("TYPE", current.next.data));
                        current.next = null;
                    }
                }
            }
            else if (lastAction.type.equals("DELETE"))
            {
                Node newNode = new Node(lastAction.character);
                if (text == null)
                {
                    text = newNode;
                }
                else
                {
                    Node current = text;
                    while (current.next != null)
                    {
                        current = current.next;
                    }
                    current.next = newNode;
                }
                redoStack.chr(lastAction);
            }
        }
        else
        {
            System.out.println("Nothing to undo");
        }
    }

    public void redo()
    {
        if (!redoStack.isEmpty())
        {
            Stack.Action lastUndoneAction = redoStack.pop();
            if (lastUndoneAction.type.equals("TYPE"))
            {
                Node newNode = new Node(lastUndoneAction.character);
                if (text == null)
                {
                    text = newNode;
                }
                else
                {
                    Node current = text;
                    while (current.next != null)
                    {
                        current = current.next;
                    }
                    current.next = newNode;
                }
                undoStack.chr(lastUndoneAction);
            }
            else if (lastUndoneAction.type.equals("DELETE"))
            {
                if (text != null)
                {
                    if (text.next == null)
                    {
                        undoStack.chr(new Stack.Action("DELETE", text.data));
                        text = null;
                    }
                    else
                    {
                        Node current = text;
                        while (current.next.next != null)
                        {
                            current = current.next;
                        }
                        undoStack.chr(new Stack.Action("DELETE", current.next.data));
                        current.next = null;
                    }
                }
            }
        }
        else
        {
            System.out.println("Nothing to redo.");
        }
    }

    public void showText()
    {
        Node current = text;
        StringBuilder txt = new StringBuilder();
        while (current != null)
        {
            txt.append(current.data);
            current = current.next;
        }
        System.out.println(txt.toString());
    }

    public void command(String cmd)
    {
        if (cmd.startsWith("TYPE"))
        {
            char character = cmd.charAt(5);
            typeCharacter(character);
        }
        else if (cmd.equals("DELETE"))
        {
            delete();
        }
        else if (cmd.equals("UNDO"))
        {
            undo();
        }
        else if (cmd.equals("REDO"))
        {
            redo();
        }
        else if (cmd.equals("SHOW"))
        {
            showText();
        }
        else
        {
            System.out.println("Wrong command");
        }
    }

    public static void main(String[] args)
    {
        redoundo editor = new redoundo();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter command. (TYPE <karakter>, DELETE, UNDO, REDO, SHOW):");
        while (true)
        {
            String command = scanner.nextLine();
            if (command.equalsIgnoreCase("EXIT"))
            {
                break;
            }
            editor.command(command);
        }

        scanner.close();
    }
}


