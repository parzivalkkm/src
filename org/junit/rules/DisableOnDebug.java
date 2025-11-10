// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DisableOnDebug.java

package org.junit.rules;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule

public class DisableOnDebug
    implements TestRule
{

    public DisableOnDebug(TestRule rule)
    {
        this(rule, ManagementFactory.getRuntimeMXBean().getInputArguments());
    }

    DisableOnDebug(TestRule rule, List inputArguments)
    {
        this.rule = rule;
        debugging = isDebugging(inputArguments);
    }

    public Statement apply(Statement base, Description description)
    {
        if(debugging)
            return base;
        else
            return rule.apply(base, description);
    }

    private static boolean isDebugging(List arguments)
    {
        for(Iterator i$ = arguments.iterator(); i$.hasNext();)
        {
            String argument = (String)i$.next();
            if("-Xdebug".equals(argument))
                return true;
            if(argument.startsWith("-agentlib:jdwp"))
                return true;
        }

        return false;
    }

    public boolean isDebugging()
    {
        return debugging;
    }

    private final TestRule rule;
    private final boolean debugging;
}
