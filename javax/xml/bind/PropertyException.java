// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyException.java

package javax.xml.bind;


// Referenced classes of package javax.xml.bind:
//            JAXBException, Messages

public class PropertyException extends JAXBException
{

    public PropertyException(String message)
    {
        super(message);
    }

    public PropertyException(String message, String errorCode)
    {
        super(message, errorCode);
    }

    public PropertyException(Throwable exception)
    {
        super(exception);
    }

    public PropertyException(String message, Throwable exception)
    {
        super(message, exception);
    }

    public PropertyException(String message, String errorCode, Throwable exception)
    {
        super(message, errorCode, exception);
    }

    public PropertyException(String name, Object value)
    {
        super(Messages.format("PropertyException.NameValue", name, value.toString()));
    }
}
