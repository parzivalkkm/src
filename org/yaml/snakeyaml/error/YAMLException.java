// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   YAMLException.java

package org.yaml.snakeyaml.error;


public class YAMLException extends RuntimeException
{

    public YAMLException(String message)
    {
        super(message);
    }

    public YAMLException(Throwable cause)
    {
        super(cause);
    }

    public YAMLException(String message, Throwable cause)
    {
        super(message, cause);
    }

    private static final long serialVersionUID = 0xbe3e0c5a83bdd2deL;
}
