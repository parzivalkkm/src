// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   action_production.java

package java_cup;


// Referenced classes of package java_cup:
//            production, internal_error, non_terminal, production_part

public class action_production extends production
{

    public action_production(production base, non_terminal lhs_sym, production_part rhs_parts[], int rhs_len, String action_str, int indexOfIntermediateResult)
        throws internal_error
    {
        super(lhs_sym, rhs_parts, rhs_len, action_str);
        _base_production = base;
        this.indexOfIntermediateResult = indexOfIntermediateResult;
    }

    public int getIndexOfIntermediateResult()
    {
        return indexOfIntermediateResult;
    }

    public production base_production()
    {
        return _base_production;
    }

    private int indexOfIntermediateResult;
    protected production _base_production;
}
