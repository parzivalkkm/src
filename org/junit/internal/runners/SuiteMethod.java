// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SuiteMethod.java

package org.junit.internal.runners;

import java.lang.reflect.*;
import junit.framework.Test;

// Referenced classes of package org.junit.internal.runners:
//            JUnit38ClassRunner

public class SuiteMethod extends JUnit38ClassRunner
{

    public SuiteMethod(Class klass)
        throws Throwable
    {
        super(testFromSuiteMethod(klass));
    }

    public static Test testFromSuiteMethod(Class klass)
        throws Throwable
    {
        Method suiteMethod = null;
        Test suite = null;
        try
        {
            suiteMethod = klass.getMethod("suite", new Class[0]);
            if(!Modifier.isStatic(suiteMethod.getModifiers()))
                throw new Exception((new StringBuilder()).append(klass.getName()).append(".suite() must be static").toString());
            suite = (Test)suiteMethod.invoke(null, new Object[0]);
        }
        catch(InvocationTargetException e)
        {
            throw e.getCause();
        }
        return suite;
    }
}
