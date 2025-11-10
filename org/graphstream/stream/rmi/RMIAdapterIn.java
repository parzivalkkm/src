// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RMIAdapterIn.java

package org.graphstream.stream.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RMIAdapterIn
    extends Remote
{

    public abstract void edgeAttributeAdded(String s, long l, String s1, String s2, Object obj)
        throws RemoteException;

    public abstract void edgeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
        throws RemoteException;

    public abstract void edgeAttributeRemoved(String s, long l, String s1, String s2)
        throws RemoteException;

    public abstract void graphAttributeAdded(String s, long l, String s1, Object obj)
        throws RemoteException;

    public abstract void graphAttributeChanged(String s, long l, String s1, Object obj, Object obj1)
        throws RemoteException;

    public abstract void graphAttributeRemoved(String s, long l, String s1)
        throws RemoteException;

    public abstract void nodeAttributeAdded(String s, long l, String s1, String s2, Object obj)
        throws RemoteException;

    public abstract void nodeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
        throws RemoteException;

    public abstract void nodeAttributeRemoved(String s, long l, String s1, String s2)
        throws RemoteException;

    public abstract void edgeAdded(String s, long l, String s1, String s2, String s3, boolean flag)
        throws RemoteException;

    public abstract void edgeRemoved(String s, long l, String s1)
        throws RemoteException;

    public abstract void graphCleared(String s, long l)
        throws RemoteException;

    public abstract void nodeAdded(String s, long l, String s1)
        throws RemoteException;

    public abstract void nodeRemoved(String s, long l, String s1)
        throws RemoteException;

    public abstract void stepBegins(String s, long l, double d)
        throws RemoteException;
}
