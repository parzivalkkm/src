// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserException.java

package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;

public class ParserException extends MarkedYAMLException
{

    public ParserException(String context, Mark contextMark, String problem, Mark problemMark)
    {
        super(context, contextMark, problem, problemMark, null, null);
    }

    private static final long serialVersionUID = 0xdf65c61cfcf745aaL;
}
