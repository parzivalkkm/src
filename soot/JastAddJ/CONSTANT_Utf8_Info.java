// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Utf8_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser, Literal, Expr

public class CONSTANT_Utf8_Info extends CONSTANT_Info
{

    public CONSTANT_Utf8_Info(BytecodeParser parser)
    {
        super(parser);
        string = p.readUTF();
    }

    public String toString()
    {
        return (new StringBuilder()).append("Utf8Info: ").append(string).toString();
    }

    public Expr expr()
    {
        return Literal.buildStringLiteral(string);
    }

    public String string()
    {
        return string;
    }

    public String string;
}
