// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.parsers;


public class FactoryConfigurationError extends Error
{

    public FactoryConfigurationError()
    {
        exception = null;
    }

    public FactoryConfigurationError(String s)
    {
        super(s);
        exception = null;
    }

    public FactoryConfigurationError(Exception exception1)
    {
        super(exception1.toString());
        exception = exception1;
    }

    public FactoryConfigurationError(Exception exception1, String s)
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
