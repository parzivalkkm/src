// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

// Referenced classes of package javax.xml.transform:
//            SourceLocator

public class TransformerException extends Exception
{

    public SourceLocator getLocator()
    {
        return locator;
    }

    public void setLocator(SourceLocator sourcelocator)
    {
        locator = sourcelocator;
    }

    public Throwable getException()
    {
        return containedException;
    }

    public Throwable getCause()
    {
        return containedException != this ? containedException : null;
    }

    public synchronized Throwable initCause(Throwable throwable)
    {
        if(containedException != null)
            throw new IllegalStateException("Can't overwrite cause");
        if(throwable == this)
        {
            throw new IllegalArgumentException("Self-causation not permitted");
        } else
        {
            containedException = throwable;
            return this;
        }
    }

    public TransformerException(String s)
    {
        super(s);
        containedException = null;
        locator = null;
    }

    public TransformerException(Throwable throwable)
    {
        super(throwable.toString());
        containedException = throwable;
        locator = null;
    }

    public TransformerException(String s, Throwable throwable)
    {
        super(s != null && s.length() != 0 ? s : throwable.toString());
        containedException = throwable;
        locator = null;
    }

    public TransformerException(String s, SourceLocator sourcelocator)
    {
        super(s);
        containedException = null;
        locator = sourcelocator;
    }

    public TransformerException(String s, SourceLocator sourcelocator, Throwable throwable)
    {
        super(s);
        containedException = throwable;
        locator = sourcelocator;
    }

    public String getMessageAndLocation()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = super.getMessage();
        if(null != s)
            stringbuffer.append(s);
        if(null != locator)
        {
            String s1 = locator.getSystemId();
            int i = locator.getLineNumber();
            int j = locator.getColumnNumber();
            if(null != s1)
            {
                stringbuffer.append("; SystemID: ");
                stringbuffer.append(s1);
            }
            if(0 != i)
            {
                stringbuffer.append("; Line#: ");
                stringbuffer.append(i);
            }
            if(0 != j)
            {
                stringbuffer.append("; Column#: ");
                stringbuffer.append(j);
            }
        }
        return stringbuffer.toString();
    }

    public String getLocationAsString()
    {
        if(null != locator)
        {
            StringBuffer stringbuffer = new StringBuffer();
            String s = locator.getSystemId();
            int i = locator.getLineNumber();
            int j = locator.getColumnNumber();
            if(null != s)
            {
                stringbuffer.append("; SystemID: ");
                stringbuffer.append(s);
            }
            if(0 != i)
            {
                stringbuffer.append("; Line#: ");
                stringbuffer.append(i);
            }
            if(0 != j)
            {
                stringbuffer.append("; Column#: ");
                stringbuffer.append(j);
            }
            return stringbuffer.toString();
        } else
        {
            return null;
        }
    }

    public void printStackTrace()
    {
        printStackTrace(new PrintWriter(System.err, true));
    }

    public void printStackTrace(PrintStream printstream)
    {
        printStackTrace(new PrintWriter(printstream));
    }

    public void printStackTrace(PrintWriter printwriter)
    {
        if(printwriter == null)
            printwriter = new PrintWriter(System.err, true);
        try
        {
            String s = getLocationAsString();
            if(null != s)
                printwriter.println(s);
            super.printStackTrace(printwriter);
        }
        catch(Throwable throwable) { }
        boolean flag = false;
        try
        {
            (java.lang.Throwable.class).getMethod("getCause", (Class[])null);
            flag = true;
        }
        catch(NoSuchMethodException nosuchmethodexception) { }
        if(!flag)
        {
            Throwable throwable1 = getException();
            for(int i = 0; i < 10 && null != throwable1; i++)
            {
                printwriter.println("---------");
                try
                {
                    if(throwable1 instanceof TransformerException)
                    {
                        String s1 = ((TransformerException)throwable1).getLocationAsString();
                        if(null != s1)
                            printwriter.println(s1);
                    }
                    throwable1.printStackTrace(printwriter);
                }
                catch(Throwable throwable2)
                {
                    printwriter.println("Could not print stack trace...");
                }
                try
                {
                    Method method = throwable1.getClass().getMethod("getException", (Class[])null);
                    if(null != method)
                    {
                        Throwable throwable3 = throwable1;
                        throwable1 = (Throwable)method.invoke(throwable1, (Object[])null);
                        if(throwable3 == throwable1)
                            break;
                    } else
                    {
                        throwable1 = null;
                    }
                }
                catch(InvocationTargetException invocationtargetexception)
                {
                    throwable1 = null;
                }
                catch(IllegalAccessException illegalaccessexception)
                {
                    throwable1 = null;
                }
                catch(NoSuchMethodException nosuchmethodexception1)
                {
                    throwable1 = null;
                }
            }

        }
        printwriter.flush();
    }

    private static final long serialVersionUID = 0xd8abbd092ffb30cL;
    SourceLocator locator;
    Throwable containedException;
}
