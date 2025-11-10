// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorException.java

package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;

public class ConstructorException extends MarkedYAMLException
{

    protected ConstructorException(String context, Mark contextMark, String problem, Mark problemMark, Throwable cause)
    {
        super(context, contextMark, problem, problemMark, cause);
    }

    protected ConstructorException(String context, Mark contextMark, String problem, Mark problemMark)
    {
        this(context, contextMark, problem, problemMark, null);
    }

    private static final long serialVersionUID = 0x85a6118b1be2139aL;
}
