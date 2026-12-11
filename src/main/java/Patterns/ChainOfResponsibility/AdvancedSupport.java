package Patterns.ChainOfResponsibility;

public class AdvancedSupport extends SupportHandler{

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getSeverity() == 2;
    }

    @Override
    protected void process(Ticket ticket) {
        System.out.println("✅ [Продвинутая поддержка] Разобрались с багом: " + ticket.getDescription());
    }
}
