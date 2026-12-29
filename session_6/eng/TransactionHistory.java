package session_6.eng;

import java.util.Stack;

/**
 * Stores successful transactions so the most recent one can be undone.
 */
public class TransactionHistory {
    private final Stack<Integer> undoStack = new Stack<>();

    public void addTransaction(int amount) {
        undoStack.push(amount);
    }

    public int undoLastTransaction() {
        if (undoStack.empty()) {
            throw new IllegalStateException("There is no transaction to undo.");
        }
        return undoStack.pop();
    }

    public boolean hasTransactions() {
        return !undoStack.empty();
    }
}
