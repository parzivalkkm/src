// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringConstant.java

package soot.jimple;

import soot.RefType;
import soot.Type;
import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.StringTools;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Constant, ConstantSwitch

public class StringConstant extends Constant
{

    protected StringConstant(String s)
    {
        if(s == null)
        {
            throw new IllegalArgumentException("String constant cannot be null");
        } else
        {
            value = s;
            return;
        }
    }

    public static StringConstant v(String value)
    {
        if(value.isEmpty())
            return EMPTY_STRING;
        else
            return new StringConstant(value);
    }

    public boolean equals(Object c)
    {
        return (c instanceof StringConstant) && ((StringConstant)c).value.equals(value);
    }

    public int hashCode()
    {
        return value.hashCode();
    }

    public String toString()
    {
        return StringTools.getQuotedStringOf(value);
    }

    public Type getType()
    {
        if(Options.v().src_prec() == 7)
            return RefType.v("System.String");
        else
            return RefType.v("java.lang.String");
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseStringConstant(this);
    }

    public final String value;
    public static final StringConstant EMPTY_STRING = new StringConstant("");

}
