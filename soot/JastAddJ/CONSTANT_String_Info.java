// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_String_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, CONSTANT_Utf8_Info, BytecodeParser, Literal, 
//            Expr

public class CONSTANT_String_Info extends CONSTANT_Info
{

    public CONSTANT_String_Info(BytecodeParser parser)
    {
        super(parser);
        string_index = p.u2();
    }

    public Expr expr()
    {
        CONSTANT_Utf8_Info i = (CONSTANT_Utf8_Info)p.constantPool[string_index];
        return Literal.buildStringLiteral(i.string);
    }

    public String toString()
    {
        return (new StringBuilder()).append("StringInfo: ").append(p.constantPool[string_index]).toString();
    }

    public int string_index;
}
