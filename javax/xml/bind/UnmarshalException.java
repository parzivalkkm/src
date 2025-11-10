// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmarshalException.java

package javax.xml.bind;


// Referenced classes of package javax.xml.bind:
//            JAXBException

public class UnmarshalException extends JAXBException
{

    public UnmarshalException(String message)
    {
        this(message, null, null);
    }

    public UnmarshalException(String message, String errorCode)
    {
        this(message, errorCode, null);
    }

    public UnmarshalException(Throwable exception)
    {
        this(null, null, exception);
    }

    public UnmarshalException(String message, Throwable exception)
    {
        this(message, null, exception);
    }

    public UnmarshalException(String message, String errorCode, Throwable exception)
    {
        super(message, errorCode, exception);
    }
}
