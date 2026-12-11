package Patterns.ChainOfResponsibility;

public class BasicSupport extends SupportHandler{

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getSeverity() == 1;
    }

    @Override
    protected void process(Ticket ticket) {
        System.out.println("✅ [Базовая поддержка] Решили проблему: " + ticket.getDescription());
    }
}
