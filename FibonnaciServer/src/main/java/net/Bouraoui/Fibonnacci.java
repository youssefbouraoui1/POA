package net.Bouraoui;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Fibonnacci extends UnicastRemoteObject implements IFibonnaci {

    private int n;

    public Fibonnacci() throws RemoteException {
        super();

    }
    @Override

    public int fibonnaci(int n) throws RemoteException {
        if (n==0){
            return 0;
        }
        else if (n==1){
            return 1;
        }
        else{
            return fibonnaci(n-1) + fibonnaci(n-2);
        }
    }

    public static void main(String[] args) {
        //System.setSecurityManager(new SecurityManager());
        System.setProperty("java.security.policy","file./security.policy");

        try {
            //le port par défaut c'est 1099
            java.rmi.registry.LocateRegistry.createRegistry(2000);
            Fibonnacci fib = new Fibonnacci();

            //the object hello is stored as ABC
            //To Recover the object hello you should use this pah in the client side
            //si on a utilisé le port par défaut on a pas besoin de spécifier après loclahost
            Naming.rebind("rmi://localhost:2000/fib", fib);
            System.out.println(" HelloServer bound in registry at the url ");
            System.out.println("Server is ready.");
        } catch (Exception e) {
            System.out.println("Server failed.\n" + e);
        }
    }



}
