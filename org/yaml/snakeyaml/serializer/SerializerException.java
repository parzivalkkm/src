// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializerException.java

package org.yaml.snakeyaml.serializer;

import org.yaml.snakeyaml.error.YAMLException;

public class SerializerException extends YAMLException
{

    public SerializerException(String message)
    {
        super(message);
    }

    private static final long serialVersionUID = 0x2489027e080c1eb1L;
}
