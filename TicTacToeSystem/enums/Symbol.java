package enums;

public enum Symbol {
    SYMBOLX('X'),
    SYMBOLO('O'),
    EMPTY(' ');

    char val;

    Symbol(char val){
        this.val = val;
    }

    public char getVal(){
        return val;
    }
}