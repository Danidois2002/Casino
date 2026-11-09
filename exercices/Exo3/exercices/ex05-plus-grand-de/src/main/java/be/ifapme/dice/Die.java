package be.ifapme.dice;

/**
 * interface = a CONTRACT: "anything that is a Die can roll()".
 * It only says WHAT can be done, not HOW: there is no code here.
 * A class that "implements Die" must write roll().
 */
public interface Die {

    /** Returns the value shown by the die. */
    int roll();
}
