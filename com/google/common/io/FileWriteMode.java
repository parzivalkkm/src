// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileWriteMode.java

package com.google.common.io;


public final class FileWriteMode extends Enum
{

    public static FileWriteMode[] values()
    {
        return (FileWriteMode[])$VALUES.clone();
    }

    public static FileWriteMode valueOf(String name)
    {
        return (FileWriteMode)Enum.valueOf(com/google/common/io/FileWriteMode, name);
    }

    private FileWriteMode(String s, int i)
    {
        super(s, i);
    }

    public static final FileWriteMode APPEND;
    private static final FileWriteMode $VALUES[];

    static 
    {
        APPEND = new FileWriteMode("APPEND", 0);
        $VALUES = (new FileWriteMode[] {
            APPEND
        });
    }
}
