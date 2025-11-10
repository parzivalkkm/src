// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Float_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser, Literal, Expr

public class CONSTANT_Float_Info extends CONSTANT_Info
{

    public CONSTANT_Float_Info(BytecodeParser parser)
    {
        super(parser);
        value = p.readFloat();
    }

    public String toString()
    {
        return (new StringBuilder()).append("FloatInfo: ").append(Float.toString(value)).toString();
    }

    public Expr expr()
    {
        return Literal.buildFloatLiteral(value);
    }

    public float value;
}
