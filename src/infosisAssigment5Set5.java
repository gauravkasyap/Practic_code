//********************************Aggregation - Assignment 2*********************************
class Author{
    private String name;
    private String emailid;
    private char gender;
    public Author(String name,String emailid,char gender){
        this.name= name;
        this.emailid= emailid;
        this.gender= gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }
}

class Book{
    private String name;
    private Author author;
    private double price;
    private int quantity;
    public Book(String name, Author author,double price,int quantity){
        this.name=name;
        this.author=author;
        this.price=price;
        this.quantity=quantity;
    }
    public void displayAuthorDetails(){
        System.out.println("Displaying author details");
        System.out.println("Author name: "+author.getName());
        System.out.println("Author email: "+author.getEmailid());
        System.out.println("Author gender: "+author.getGender());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

//*****************************Aggregation - Assignment 3*********************************

class Room{
   private int roomNo;
   private int capacity;
   private static int roomCounter;
   static {
       roomCounter=0;
   }

   public Room(){
   this.roomNo=500+roomCounter++;
   this.capacity=4;
   }
    public int getRoomNo() {
        return roomNo;
    }
    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public static int getRoomCounter() {
        return roomCounter;
    }

    public static void setRoomCounter(int roomCounter) {
        Room.roomCounter = roomCounter;
    }
    public String toString(){
        return "Room\nroomNo: "+this.roomNo+"\ncapacity: "+this.capacity;
    }
}

class Member{
    private int memberId;
    private String name;
    private Room room;
    public Member(int memberId,String name){
        this.memberId=memberId;
        this.name=name;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public String toString(){
        return "Member\nmemberId: "+this.memberId+"\nname: "+this.name;
    }
}

class Admin{
    public void assignRoom(Room[] rooms, Member member){
        for (Room room : rooms) {
            if (room.getCapacity() > 0) {
                member.setRoom(room);
                room.setCapacity(room.getCapacity() - 1);
                System.out.println("Assigned Room " + room.getRoomNo() + " to Member " + member.getName());
                return;
            }
        }
        System.out.println("No room available for Member " + member.getName());
    }
}

public class infosisAssigment5Set5 {
    public static void main(String[] args) {
        //********************************Aggregation - Assignment 2*********************************

//        Author author = new Author("Joshua Bloch","joshua@email.com",'M');
//        Book book = new Book("Effective java", author,45,15);
//        book.displayAuthorDetails();

        //*****************************Aggregation - Assignment 3*********************************
        Room room1 = new Room();
        Room room2 = new Room();
        Room room3 = new Room();
        Room room4 = new Room();
        Room room5 = new Room();

        Room[] totalRooms = { room1, room2, room3, room4, room5 };

        Admin admin = new Admin();

        Member member1 = new Member(101, "Serena");
        Member member2 = new Member(102, "Martha");
        Member member3 = new Member(103, "Nia");
        Member member4 = new Member(104, "Maria");
        Member member5 = new Member(105, "Eva");

        Member[] members = { member1, member2, member3, member4, member5 };

        for (Member member : members) {
            admin.assignRoom(totalRooms, member);
            if(member.getRoom()!=null) {
                System.out.println("Hi "+member.getName()+"! Your room number is "+member.getRoom().getRoomNo());
            }
            else {
                System.out.println("Hi "+member.getName()+"! No room available");
            }
        }
    }
}
