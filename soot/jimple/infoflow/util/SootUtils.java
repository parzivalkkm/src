// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootUtils.java

package soot.jimple.infoflow.util;

import java.util.*;
import soot.*;
import soot.jimple.InvokeExpr;

public class SootUtils
{

    public SootUtils()
    {
    }

    public static List getUseAndDefValues(Unit u)
    {
        List valueList = new ArrayList();
        for(Iterator iterator = u.getUseAndDefBoxes().iterator(); iterator.hasNext();)
        {
            ValueBox vb = (ValueBox)iterator.next();
            Value val = vb.getValue();
            if(val instanceof InvokeExpr)
            {
                InvokeExpr iexpr = (InvokeExpr)val;
                Iterator iterator1 = iexpr.getUseBoxes().iterator();
                while(iterator1.hasNext()) 
                {
                    ValueBox invBox = (ValueBox)iterator1.next();
                    valueList.add(invBox.getValue());
                }
            } else
            {
                valueList.add(val);
            }
        }

        return valueList;
    }
}
