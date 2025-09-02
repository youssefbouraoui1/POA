package net.Bouraoui;

import java.rmi.Naming;
import java.rmi.server.UnicastRemoteObject;

public class FibonnaciClient {
    public static void main(String[] args) {
        //System.setSecurityManager(new SecurityManager());
        System.setProperty("java.security.policy","file./security.policy");

        try {
            IFibonnaci fibonnaci = (IFibonnaci) Naming.lookup("rmi://127.0.0.1:2000/fib");
            System.out.println(fibonnaci.fibonnaci(5));
        } catch (Exception e) {
            System.out.println("FibonnaciClient exception: " + e);
        }
    }
}
