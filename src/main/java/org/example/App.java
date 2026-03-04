package org.example;

import akka.actor.typed.ActorSystem;

/**
 * Hello world!
 *
 */
public class App 
{
 /*   public static void main( String[] args )
    {
        ActorSystem<String> actorSystem = ActorSystem.create( FirstSimpleBehavior.create(),"FirstActor");
        actorSystem.tell("Hello");
        actorSystem.tell("Path");
        actorSystem.tell("Child");
        actorSystem.tell("This is a second message");

    }*/

    public static void main( String[] args )
    {
        ActorSystem<ManagerBehavior.Command> actorSystem = ActorSystem.create( ManagerBehavior.create(),"BigPrimes");
        actorSystem.tell(new ManagerBehavior.InstructionCommand("start"));

    }
}
