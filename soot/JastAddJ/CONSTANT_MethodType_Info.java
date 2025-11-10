// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_MethodType_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser

public class CONSTANT_MethodType_Info extends CONSTANT_Info
{

    public CONSTANT_MethodType_Info(BytecodeParser parser)
    {
        super(parser);
        descriptor_index = p.u2();
    }

    public String toString()
    {
        return (new StringBuilder()).append("MethodTypeInfo: ").append(descriptor_index).toString();
    }

    public int descriptor_index;
}
