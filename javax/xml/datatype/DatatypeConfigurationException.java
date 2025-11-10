// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.datatype;

import java.io.*;
import java.lang.reflect.Method;

public class DatatypeConfigurationException extends Exception
{

    public DatatypeConfigurationException()
    {
        isJDK14OrAbove = false;
    }

    public DatatypeConfigurationException(String s)
    {
        super(s);
        isJDK14OrAbove = false;
    }

    public DatatypeConfigurationException(String s, Throwable throwable)
    {
        super(s);
        isJDK14OrAbove = false;
        initCauseByReflection(throwable);
    }

    public DatatypeConfigurationException(Throwable throwable)
    {
        super(throwable != null ? throwable.toString() : null);
        isJDK14OrAbove = false;
        initCauseByReflection(throwable);
    }

    public void printStackTrace()
    {
        if(!isJDK14OrAbove && causeOnJDK13OrBelow != null)
            printStackTrace0(new PrintWriter(System.err, true));
        else
            super.printStackTrace();
    }

    public void printStackTrace(PrintStream printstream)
    {
        if(!isJDK14OrAbove && causeOnJDK13OrBelow != null)
            printStackTrace0(new PrintWriter(printstream));
        else
            super.printStackTrace(printstream);
    }

    public void printStackTrace(PrintWriter printwriter)
    {
        if(!isJDK14OrAbove && causeOnJDK13OrBelow != null)
            printStackTrace0(printwriter);
        else
            super.printStackTrace(printwriter);
    }

    private void printStackTrace0(PrintWriter printwriter)
    {
        causeOnJDK13OrBelow.printStackTrace(printwriter);
        printwriter.println("------------------------------------------");
        super.printStackTrace(printwriter);
    }

    private void initCauseByReflection(Throwable throwable)
    {
        causeOnJDK13OrBelow = throwable;
        try
        {
            Method method = getClass().getMethod("initCause", new Class[] {
                java.lang.Throwable.class
            });
            method.invoke(this, new Object[] {
                throwable
            });
            isJDK14OrAbove = true;
        }
        catch(Exception exception) { }
    }

    private void readObject(ObjectInputStream objectinputstream)
        throws IOException, ClassNotFoundException
    {
        objectinputstream.defaultReadObject();
        try
        {
            Method method = getClass().getMethod("getCause", new Class[0]);
            Throwable throwable = (Throwable)method.invoke(this, new Object[0]);
            if(causeOnJDK13OrBelow == null)
                causeOnJDK13OrBelow = throwable;
            else
            if(throwable == null)
            {
                Method method1 = getClass().getMethod("initCause", new Class[] {
                    java.lang.Throwable.class
                });
                method1.invoke(this, new Object[] {
                    causeOnJDK13OrBelow
                });
            }
            isJDK14OrAbove = true;
        }
        catch(Exception exception) { }
    }

    private static final long serialVersionUID = 0xe86a9d1d935c04baL;
    private Throwable causeOnJDK13OrBelow;
    private transient boolean isJDK14OrAbove;
}
