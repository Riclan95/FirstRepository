package Patterns.ChainOfResponsibility;

public class Main {

    public static void main(String[] args) {
        Ticket ticket1 = new Ticket(1, "Мелкая проблема");
        Ticket ticket2 = new Ticket(2, "Средняя проблема");
        Ticket ticket3 = new Ticket(3, "Большая проблема");
        Ticket ticket4 = new Ticket(999, "Нерешаемая проблема");

        SupportHandler basic = new BasicSupport();
        SupportHandler advanced = new AdvancedSupport();
        SupportHandler manager = new ManagerSupport();

        basic.setNextHandler(advanced).setNextHandler(manager);

        basic.handleTicket(ticket1);
        basic.handleTicket(ticket2);
        basic.handleTicket(ticket3);
        basic.handleTicket(ticket4);
    }
}
