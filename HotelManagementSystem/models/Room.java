package models;

import java.util.UUID;

import enums.RoomStatus;
import enums.RoomType;

public class Room {
    private String roomId;
    private RoomType roomType;
    private RoomStatus roomStatus;
    private int roomPrice;
    private Guest currentGuest;

    public Room(RoomType roomType, int roomPrice){
        this.roomId = UUID.randomUUID().toString();
        this.roomType = roomType;
        this.roomStatus = RoomStatus.AVAILABLE;
        this.roomPrice = roomPrice;
    }

    public void setRoomStatus(RoomStatus roomStatus){
        this.roomStatus = roomStatus;
        if(roomStatus == RoomStatus.AVAILABLE)  currentGuest = null;
    }

    public RoomStatus getStatus(){
        return this.roomStatus;
    }

    public RoomType getRoomType(){
        return this.roomType;
    }

    public int getPrice(){
        return this.roomPrice;
    }

    public void setGuest(Guest guest){
        this.currentGuest = guest;
    }
}