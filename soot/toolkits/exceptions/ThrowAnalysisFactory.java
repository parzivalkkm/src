// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowAnalysisFactory.java

package soot.toolkits.exceptions;

import soot.dexpler.DalvikThrowAnalysis;
import soot.options.Options;

// Referenced classes of package soot.toolkits.exceptions:
//            PedanticThrowAnalysis, UnitThrowAnalysis, ThrowAnalysis

public class ThrowAnalysisFactory
{

    public static ThrowAnalysis checkInitThrowAnalysis()
    {
        Options opts = Options.v();
        switch(opts.check_init_throw_analysis())
        {
        case 1: // '\001'
            if(!opts.android_jars().isEmpty() || !opts.force_android_jar().isEmpty())
                return DalvikThrowAnalysis.v();
            else
                return PedanticThrowAnalysis.v();

        case 2: // '\002'
            return PedanticThrowAnalysis.v();

        case 3: // '\003'
            return UnitThrowAnalysis.v();

        case 4: // '\004'
            return DalvikThrowAnalysis.v();
        }
        if(!$assertionsDisabled)
            throw new AssertionError();
        else
            return PedanticThrowAnalysis.v();
    }

    private ThrowAnalysisFactory()
    {
    }

    static final boolean $assertionsDisabled = !soot/toolkits/exceptions/ThrowAnalysisFactory.desiredAssertionStatus();

}
