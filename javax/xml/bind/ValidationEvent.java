// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationEvent.java

package javax.xml.bind;


// Referenced classes of package javax.xml.bind:
//            ValidationEventLocator

public interface ValidationEvent
{

    public abstract int getSeverity();

    public abstract String getMessage();

    public abstract Throwable getLinkedException();

    public abstract ValidationEventLocator getLocator();

    public static final int WARNING = 0;
    public static final int ERROR = 1;
    public static final int FATAL_ERROR = 2;
}
