// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Long_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser, Literal, Expr

public class CONSTANT_Long_Info extends CONSTANT_Info
{

    public CONSTANT_Long_Info(BytecodeParser parser)
    {
        super(parser);
        value = p.readLong();
    }

    public String toString()
    {
        return (new StringBuilder()).append("LongInfo: ").append(Long.toString(value)).toString();
    }

    public Expr expr()
    {
        return Literal.buildLongLiteral(value);
    }

    public long value;
}
