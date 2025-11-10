// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DebugItemType.java

package org.jf.dexlib2;


public final class DebugItemType
{

    private DebugItemType()
    {
    }

    public static final int START_LOCAL = 3;
    public static final int END_LOCAL = 5;
    public static final int RESTART_LOCAL = 6;
    public static final int PROLOGUE_END = 7;
    public static final int EPILOGUE_BEGIN = 8;
    public static final int SET_SOURCE_FILE = 9;
    public static final int LINE_NUMBER = 10;
    public static final int END_SEQUENCE = 0;
    public static final int ADVANCE_PC = 1;
    public static final int ADVANCE_LINE = 2;
    public static final int START_LOCAL_EXTENDED = 4;
}
