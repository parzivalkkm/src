// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmitterException.java

package org.yaml.snakeyaml.emitter;

import org.yaml.snakeyaml.error.YAMLException;

public class EmitterException extends YAMLException
{

    public EmitterException(String msg)
    {
        super(msg);
    }

    private static final long serialVersionUID = 0x8d17482e7983babcL;
}
