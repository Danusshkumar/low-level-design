package models;


public class Snake {
    private Position mouth;
    private Position tail;

    public Snake(Position mouth, Position tail){
        this.mouth = mouth;
        this.tail = tail;
    }

    public Position getMouth(){
        return mouth;
    }

    public Position getTail(){
        return tail;
    }
}