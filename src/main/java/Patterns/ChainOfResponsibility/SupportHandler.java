package Patterns.ChainOfResponsibility;

public abstract class SupportHandler {
    private SupportHandler nextHandler;

    public SupportHandler setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public void handleTicket(Ticket ticket) {
        if (canHandle(ticket)) {
            process(ticket);
        } else if (nextHandler != null) {
            nextHandler.handleTicket(ticket);
        } else  {
            System.out.println("❌ Тикет '" + ticket.getDescription() + "' не смог решить никто в цепочке!");
        }
    }

    protected abstract boolean canHandle(Ticket ticket);
    protected abstract void process(Ticket ticket);
}
