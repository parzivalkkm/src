// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealConstant.java

package soot.jimple;


// Referenced classes of package soot.jimple:
//            NumericConstant, IntConstant

public abstract class RealConstant extends NumericConstant
{

    public RealConstant()
    {
    }

    public abstract IntConstant cmpl(RealConstant realconstant);

    public abstract IntConstant cmpg(RealConstant realconstant);

    private static final long serialVersionUID = 0xb1f1c1f9ed0c4347L;
}
