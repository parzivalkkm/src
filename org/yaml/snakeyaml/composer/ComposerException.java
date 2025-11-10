// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComposerException.java

package org.yaml.snakeyaml.composer;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;

public class ComposerException extends MarkedYAMLException
{

    protected ComposerException(String context, Mark contextMark, String problem, Mark problemMark)
    {
        super(context, contextMark, problem, problemMark);
    }

    private static final long serialVersionUID = 0x1dc93dca656d7b4fL;
}
