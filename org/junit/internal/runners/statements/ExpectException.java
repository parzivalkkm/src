// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExpectException.java

package org.junit.internal.runners.statements;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.model.Statement;

public class ExpectException extends Statement
{

    public ExpectException(Statement next, Class expected)
    {
        this.next = next;
        this.expected = expected;
    }

    public void evaluate()
        throws Exception
    {
        boolean complete = false;
        try
        {
            next.evaluate();
            complete = true;
        }
        catch(AssumptionViolatedException e)
        {
            throw e;
        }
        catch(Throwable e)
        {
            if(!expected.isAssignableFrom(e.getClass()))
            {
                String message = (new StringBuilder()).append("Unexpected exception, expected<").append(expected.getName()).append("> but was<").append(e.getClass().getName()).append(">").toString();
                throw new Exception(message, e);
            }
        }
        if(complete)
            throw new AssertionError((new StringBuilder()).append("Expected exception: ").append(expected.getName()).toString());
        else
            return;
    }

    private final Statement next;
    private final Class expected;
}
