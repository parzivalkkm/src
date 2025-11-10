// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_MethodHandle_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser

public class CONSTANT_MethodHandle_Info extends CONSTANT_Info
{

    public CONSTANT_MethodHandle_Info(BytecodeParser parser)
    {
        super(parser);
        reference_kind = p.u1();
        reference_index = p.u2();
    }

    public String toString()
    {
        return (new StringBuilder()).append("MethodHandleInfo: ").append(reference_kind).append(" ").append(reference_index).toString();
    }

    public int reference_kind;
    public int reference_index;
}
