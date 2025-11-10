// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarshalException.java

package javax.xml.bind;


// Referenced classes of package javax.xml.bind:
//            JAXBException

public class MarshalException extends JAXBException
{

    public MarshalException(String message)
    {
        this(message, null, null);
    }

    public MarshalException(String message, String errorCode)
    {
        this(message, errorCode, null);
    }

    public MarshalException(Throwable exception)
    {
        this(null, null, exception);
    }

    public MarshalException(String message, Throwable exception)
    {
        this(message, null, exception);
    }

    public MarshalException(String message, String errorCode, Throwable exception)
    {
        super(message, errorCode, exception);
    }
}
