// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunRules.java

package org.junit.rules;

import java.util.Iterator;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule

public class RunRules extends Statement
{

    public RunRules(Statement base, Iterable rules, Description description)
    {
        statement = applyAll(base, rules, description);
    }

    public void evaluate()
        throws Throwable
    {
        statement.evaluate();
    }

    private static Statement applyAll(Statement result, Iterable rules, Description description)
    {
        for(Iterator i$ = rules.iterator(); i$.hasNext();)
        {
            TestRule each = (TestRule)i$.next();
            result = each.apply(result, description);
        }

        return result;
    }

    private final Statement statement;
}
