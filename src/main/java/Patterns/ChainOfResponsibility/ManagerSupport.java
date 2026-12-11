package Patterns.ChainOfResponsibility;

public class ManagerSupport extends SupportHandler{

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getSeverity() == 3;
    }

    @Override
    protected void process(Ticket ticket) {
        System.out.println("✅ [Менеджер/Архитектор] Тушим пожар: " + ticket.getDescription());
    }
}
