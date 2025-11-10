// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_InterfaceMethodref_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser

public class CONSTANT_InterfaceMethodref_Info extends CONSTANT_Info
{

    public CONSTANT_InterfaceMethodref_Info(BytecodeParser parser)
    {
        super(parser);
        class_index = p.u2();
        name_and_type_index = p.u2();
    }

    public String toString()
    {
        return (new StringBuilder()).append("InterfaceMethodRefInfo: ").append(p.constantPool[class_index]).append(" ").append(p.constantPool[name_and_type_index]).toString();
    }

    public int class_index;
    public int name_and_type_index;
}
