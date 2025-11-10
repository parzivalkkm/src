// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Proxy.scala

package scala;


public interface Proxy
{
    public static interface Typed
        extends Proxy
    {

        public abstract Object self();
    }


    public abstract Object self();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract String toString();
}
