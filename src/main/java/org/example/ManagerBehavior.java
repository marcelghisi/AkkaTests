package org.example;

import akka.actor.typed.ActorRef;
import akka.actor.typed.Behavior;
import akka.actor.typed.javadsl.AbstractBehavior;
import akka.actor.typed.javadsl.ActorContext;
import akka.actor.typed.javadsl.Behaviors;
import akka.actor.typed.javadsl.Receive;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.SortedSet;
import java.util.TreeSet;

public class ManagerBehavior extends AbstractBehavior<ManagerBehavior.Command> {

    public interface Command extends Serializable {}
    public static class InstructionCommand implements Command{
        public static final long serialVersionUID = 1L;
        private String message;
        public InstructionCommand(String message) {
            this.message = message;
        }
        public String getMessage() {
            return message;
        }
    }

    public static class CommandResult implements Command{
        public static final long serialVersionUID = 1L;
        private BigInteger prime;
        public CommandResult(BigInteger prime) {
            this.prime = prime;
        }
        public BigInteger getPrime() {
            return prime;
        }
    }

    private ManagerBehavior(ActorContext<Command> context) {
        super(context);
    }

    public static Behavior<Command> create(){
        return Behaviors.setup(ManagerBehavior::new);
    }

    private SortedSet<BigInteger> primes = new TreeSet<>();

    @Override
    public Receive<Command> createReceive() {
        return newReceiveBuilder()
                .onMessage(InstructionCommand.class,command ->{
                    if (command.getMessage().equals("start")){
                        for (int i = 0; i < 10; i++) {
                            ActorRef<WorkerBehavior.Command> workerBehavior = getContext().spawn(WorkerBehavior.create(),"worker"+i);
                            workerBehavior.tell(new WorkerBehavior.Command("start",getContext().getSelf()));
                            workerBehavior.tell(new WorkerBehavior.Command("start",getContext().getSelf()));
                        }
                    }
                    return this;
                })
                .onMessage(CommandResult.class,command ->{
                    primes.add(command.getPrime());
                    System.out.println("I received " + primes.size() + " primes");
                    if (primes.size() == 10){
                        primes.forEach(System.out::println);
                    }
                    return this;
                })
                .build();
    }
}
