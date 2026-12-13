package io.gonzastd.noclick.noclick.screens.options;

public enum MenuOption {
    NEW_GAME("NEW GAME"),
    CONTINUE_LAST_LEVEL("CONTINUE"),
    OPTIONS("OPTIONS"),
    GLOSSARY("GLOSSARY"),
    CREDITS("CREDITS"),
    EXIT_GAME("EXIT");

    private final String label;

    MenuOption(String label) {
        this.label = label;
    }

    public String getLabel() {
        return this.label;
    }
}
