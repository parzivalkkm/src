// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform;


public class TransformerFactoryConfigurationError extends Error
{

    public TransformerFactoryConfigurationError()
    {
        exception = null;
    }

    public TransformerFactoryConfigurationError(String s)
    {
        super(s);
        exception = null;
    }

    public TransformerFactoryConfigurationError(Exception exception1)
    {
        super(exception1.toString());
        exception = exception1;
    }

    public TransformerFactoryConfigurationError(Exception exception1, String s)
    {
        super(s);
        exception = exception1;
    }

    public String getMessage()
    {
        String s = super.getMessage();
        if(s == null && exception != null)
            return exception.getMessage();
        else
            return s;
    }

    public Exception getException()
    {
        return exception;
    }

    private Exception exception;
}
