package models;

import enums.Symbol;

public class Board {
    private Cell[][] cells;

    public Board(int size){
        cells = new Cell[size][size];
        for(int i = 0;i<size;i++){
            for(int j = 0;j<size;j++){
                cells[i][j] = new Cell(Symbol.EMPTY);
            }
        }
    }

    public boolean fillCell(Symbol symbol, int row, int col){
        if(cells[row][col].getSymbol() != Symbol.EMPTY){
            System.out.println("Invalid move");
            return false;
        }
        cells[row][col].setSymbol(symbol);
        return true;
    }

    public boolean isFilled(){
        for(Cell[] row : cells){
            for(Cell cell : row){
                if(cell.getSymbol() == Symbol.EMPTY)    return false;
            }
        }
        return true;
    }

    public Cell getCell(int row, int col){
        return cells[row][col];
    }

    public int getSize(){
        return this.cells.length;
    }

    public void printBoard(){
        for(Cell[] row : cells){
            for(Cell cell : row){
                System.out.print(cell.getSymbol() + " ");
            }
            System.out.println();
        }
    }
}