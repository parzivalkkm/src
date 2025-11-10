// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunnerBuilder.java

package org.junit.runners.model;

import java.util.*;
import org.junit.internal.runners.ErrorReportingRunner;
import org.junit.runner.Runner;

// Referenced classes of package org.junit.runners.model:
//            InitializationError

public abstract class RunnerBuilder
{

    public RunnerBuilder()
    {
    }

    public abstract Runner runnerForClass(Class class1)
        throws Throwable;

    public Runner safeRunnerForClass(Class testClass)
    {
        try
        {
            return runnerForClass(testClass);
        }
        catch(Throwable e)
        {
            return new ErrorReportingRunner(testClass, e);
        }
    }

    Class addParent(Class parent)
        throws InitializationError
    {
        if(!parents.add(parent))
            throw new InitializationError(String.format("class '%s' (possibly indirectly) contains itself as a SuiteClass", new Object[] {
                parent.getName()
            }));
        else
            return parent;
    }

    void removeParent(Class klass)
    {
        parents.remove(klass);
    }

    public List runners(Class parent, Class children[])
        throws InitializationError
    {
        addParent(parent);
        List list = runners(children);
        removeParent(parent);
        return list;
        Exception exception;
        exception;
        removeParent(parent);
        throw exception;
    }

    public List runners(Class parent, List children)
        throws InitializationError
    {
        return runners(parent, (Class[])children.toArray(new Class[0]));
    }

    private List runners(Class children[])
    {
        ArrayList runners = new ArrayList();
        Class arr$[] = children;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Class each = arr$[i$];
            Runner childRunner = safeRunnerForClass(each);
            if(childRunner != null)
                runners.add(childRunner);
        }

        return runners;
    }

    private final Set parents = new HashSet();
}
