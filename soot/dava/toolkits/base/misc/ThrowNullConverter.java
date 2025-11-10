// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowNullConverter.java

package soot.dava.toolkits.base.misc;

import java.util.ArrayList;
import java.util.Iterator;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.javaRep.DNewInvokeExpr;
import soot.jimple.ThrowStmt;

public class ThrowNullConverter
{

    public ThrowNullConverter(soot.Singletons.Global g)
    {
    }

    public static ThrowNullConverter v()
    {
        return G.v().soot_dava_toolkits_base_misc_ThrowNullConverter();
    }

    public void convert(DavaBody body)
    {
        Iterator it = body.getUnits().iterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(u instanceof ThrowStmt)
            {
                ValueBox opBox = ((ThrowStmt)u).getOpBox();
                Value op = opBox.getValue();
                if(op.getType() instanceof NullType)
                    opBox.setValue(new DNewInvokeExpr(npeRef, null, new ArrayList()));
            }
        } while(true);
    }

    private final RefType npeRef = RefType.v(Scene.v().loadClassAndSupport("java.lang.NullPointerException"));
}
