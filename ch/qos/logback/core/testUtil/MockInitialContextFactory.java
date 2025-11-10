// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MockInitialContextFactory.java

package ch.qos.logback.core.testUtil;

import java.io.PrintStream;
import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.NamingException;
import javax.naming.spi.InitialContextFactory;

// Referenced classes of package ch.qos.logback.core.testUtil:
//            MockInitialContext

public class MockInitialContextFactory
    implements InitialContextFactory
{

    public MockInitialContextFactory()
    {
    }

    public static void initialize()
    {
        try
        {
            mic = new MockInitialContext();
        }
        catch(NamingException e)
        {
            e.printStackTrace();
        }
    }

    public Context getInitialContext(Hashtable environment)
        throws NamingException
    {
        return mic;
    }

    public static MockInitialContext getContext()
    {
        return mic;
    }

    static MockInitialContext mic;

    static 
    {
        System.out.println("MockInitialContextFactory static called");
        initialize();
    }
}
