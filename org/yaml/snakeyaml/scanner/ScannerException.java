// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScannerException.java

package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;

public class ScannerException extends MarkedYAMLException
{

    public ScannerException(String context, Mark contextMark, String problem, Mark problemMark, String note)
    {
        super(context, contextMark, problem, problemMark, note);
    }

    public ScannerException(String context, Mark contextMark, String problem, Mark problemMark)
    {
        this(context, contextMark, problem, problemMark, null);
    }

    private static final long serialVersionUID = 0x425e1e513e4cbc02L;
}
