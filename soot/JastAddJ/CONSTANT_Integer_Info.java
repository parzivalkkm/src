// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Integer_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser, Literal, Expr

public class CONSTANT_Integer_Info extends CONSTANT_Info
{

    public CONSTANT_Integer_Info(BytecodeParser parser)
    {
        super(parser);
        value = p.readInt();
    }

    public String toString()
    {
        return (new StringBuilder()).append("IntegerInfo: ").append(Integer.toString(value)).toString();
    }

    public Expr expr()
    {
        return Literal.buildIntegerLiteral(value);
    }

    public Expr exprAsBoolean()
    {
        return Literal.buildBooleanLiteral(value == 0);
    }

    public int value;
}
