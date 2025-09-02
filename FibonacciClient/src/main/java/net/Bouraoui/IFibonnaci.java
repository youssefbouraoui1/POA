package net.Bouraoui;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IFibonnaci extends Remote {
    public int fibonnaci(int rang) throws RemoteException;
}
