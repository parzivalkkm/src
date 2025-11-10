// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RMIAdapterOut.java

package org.graphstream.stream.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RMIAdapterOut
    extends Remote
{

    public abstract void register(String s)
        throws RemoteException;

    public abstract void unregister(String s)
        throws RemoteException;
}
