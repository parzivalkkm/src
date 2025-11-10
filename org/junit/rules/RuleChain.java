// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuleChain.java

package org.junit.rules;

import java.util.*;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule

public class RuleChain
    implements TestRule
{

    public static RuleChain emptyRuleChain()
    {
        return EMPTY_CHAIN;
    }

    public static RuleChain outerRule(TestRule outerRule)
    {
        return emptyRuleChain().around(outerRule);
    }

    private RuleChain(List rules)
    {
        rulesStartingWithInnerMost = rules;
    }

    public RuleChain around(TestRule enclosedRule)
    {
        List rulesOfNewChain = new ArrayList();
        rulesOfNewChain.add(enclosedRule);
        rulesOfNewChain.addAll(rulesStartingWithInnerMost);
        return new RuleChain(rulesOfNewChain);
    }

    public Statement apply(Statement base, Description description)
    {
        for(Iterator i$ = rulesStartingWithInnerMost.iterator(); i$.hasNext();)
        {
            TestRule each = (TestRule)i$.next();
            base = each.apply(base, description);
        }

        return base;
    }

    private static final RuleChain EMPTY_CHAIN = new RuleChain(Collections.emptyList());
    private List rulesStartingWithInnerMost;

}
