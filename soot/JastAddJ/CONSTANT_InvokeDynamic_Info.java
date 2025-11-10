// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_InvokeDynamic_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser

public class CONSTANT_InvokeDynamic_Info extends CONSTANT_Info
{

    public CONSTANT_InvokeDynamic_Info(BytecodeParser parser)
    {
        super(parser);
        method_attr_index = p.u2();
        name_and_type_index = p.u2();
    }

    public String toString()
    {
        return (new StringBuilder()).append("InvokeDynamicInfo: ").append(method_attr_index).append(" ").append(name_and_type_index).toString();
    }

    public int method_attr_index;
    public int name_and_type_index;
}
