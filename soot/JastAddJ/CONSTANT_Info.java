// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            BytecodeParser, Expr

public class CONSTANT_Info
{

    public CONSTANT_Info(BytecodeParser parser)
    {
        p = parser;
    }

    public Expr expr()
    {
        throw new Error((new StringBuilder()).append("CONSTANT_info.expr() should not be computed for ").append(getClass().getName()).toString());
    }

    public Expr exprAsBoolean()
    {
        return expr();
    }

    protected BytecodeParser p;
}
