// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform;


// Referenced classes of package javax.xml.transform:
//            TransformerException, SourceLocator

public class TransformerConfigurationException extends TransformerException
{

    public TransformerConfigurationException()
    {
        super("Configuration Error");
    }

    public TransformerConfigurationException(String s)
    {
        super(s);
    }

    public TransformerConfigurationException(Throwable throwable)
    {
        super(throwable);
    }

    public TransformerConfigurationException(String s, Throwable throwable)
    {
        super(s, throwable);
    }

    public TransformerConfigurationException(String s, SourceLocator sourcelocator)
    {
        super(s, sourcelocator);
    }

    public TransformerConfigurationException(String s, SourceLocator sourcelocator, Throwable throwable)
    {
        super(s, sourcelocator, throwable);
    }
}
