package org.example;

import akka.actor.typed.ActorRef;
import akka.actor.typed.Behavior;
import akka.actor.typed.javadsl.AbstractBehavior;
import akka.actor.typed.javadsl.ActorContext;
import akka.actor.typed.javadsl.Behaviors;
import akka.actor.typed.javadsl.Receive;

public class FirstSimpleBehavior extends AbstractBehavior<String> {

    private FirstSimpleBehavior(ActorContext<String> context) {
        super(context);
    }

    public static Behavior<String> create(){
        return Behaviors.setup(FirstSimpleBehavior::new);
    }

    @Override
    public Receive createReceive() {
        return newReceiveBuilder()
                .onMessageEquals("Hello", () -> {
                    System.out.println("Hello World!");
                    return this;
        }).onMessageEquals("Child", () -> {
                    ActorRef<String> child = getContext().spawn(FirstSimpleBehavior.create(), "Child");
                    child.tell("Hello Im Child");
                    return this;
                })
                .onMessageEquals("Path", () -> {
                    System.out.println("Path is!");
                    return this;
                })
                .onAnyMessage(message -> {
            System.out.println("I received the message: " + message);
            return this;
        }).build();
    }
}
