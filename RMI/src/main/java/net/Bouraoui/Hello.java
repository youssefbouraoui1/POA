package net.Bouraoui;

import java.rmi.*;
import java.rmi.server.*;

public class Hello extends UnicastRemoteObject implements IHello {
	private String message;

	public Hello() throws RemoteException {
		super();
	}

	public String say() throws RemoteException {
		return "Hello World";
	}

	public static void main(String[] args) {
		//System.setSecurityManager(new SecurityManager());
		System.setProperty("java.security.policy","file./security.policy");

		try {
			//le port par défaut c'est 1099
			java.rmi.registry.LocateRegistry.createRegistry(2000);
			Hello Hello = new Hello();
			//the object hello is stored as ABC
			//To Recover the object hello you should use this pah in the client side
			//si on a utilisé le port par défaut on a pas besoin de spécifier après loclahost
			Naming.rebind("rmi://localhost:2000/ABC", Hello);
		      System.out.println(" HelloServer bound in registry at the url "); 
			System.out.println("Server is ready.");
		} catch (Exception e) {
			System.out.println("Server failed.\n" + e);
		}
	}
}