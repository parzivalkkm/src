// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Double_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser, Literal, Expr

public class CONSTANT_Double_Info extends CONSTANT_Info
{

    public CONSTANT_Double_Info(BytecodeParser parser)
    {
        super(parser);
        value = p.readDouble();
    }

    public String toString()
    {
        return (new StringBuilder()).append("DoubleInfo: ").append(Double.toString(value)).toString();
    }

    public Expr expr()
    {
        return Literal.buildDoubleLiteral(value);
    }

    public double value;
}
