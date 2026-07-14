package ru.prokofiev.javacore;

import java.util.Stack;

public class MyStringBuilder {

    private StringBuilder builder;
    private Stack<Snapshot> history;

    public MyStringBuilder() {
        builder = new StringBuilder();
        history = new Stack<>();
    }

    public MyStringBuilder append(String text) {
        saveSnapshot();
        builder.append(text);
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        saveSnapshot();
        builder.delete(start, end);
        return this;
    }

    public void undo() {
        if (!history.isEmpty()) {
            Snapshot snapshot = history.pop();
            builder = new StringBuilder(snapshot.getState());
        }
    }

    private void saveSnapshot() {
        history.push(new Snapshot(builder.toString()));
    }

    @Override
    public String toString() {
        return builder.toString();
    }
}