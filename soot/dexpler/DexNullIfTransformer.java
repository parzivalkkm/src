// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexNullIfTransformer.java

package soot.dexpler;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.*;

public class DexNullIfTransformer extends BodyTransformer
{

    public DexNullIfTransformer()
    {
    }

    public static DexNullIfTransformer v()
    {
        return new DexNullIfTransformer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        NullConstant nullC = NullConstant.v();
        Iterator unitIt = b.getUnits().snapshotIterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit u = (Unit)unitIt.next();
            if(u instanceof IfStmt)
            {
                IfStmt ifStmt = (IfStmt)u;
                Value o = ifStmt.getCondition();
                if(o instanceof BinopExpr)
                {
                    BinopExpr bop = (BinopExpr)o;
                    Value l = bop.getOp1();
                    Value r = bop.getOp2();
                    if(isNull(l) && isNull(r) && ((l instanceof NullConstant) || (r instanceof NullConstant)))
                    {
                        bop.setOp1(nullC);
                        bop.setOp2(nullC);
                        hasModifiedBody = true;
                    }
                }
            }
        } while(true);
    }

    private boolean isNull(Value l)
    {
        return (l instanceof NullConstant) || (l instanceof IntConstant) && ((IntConstant)l).value == 0;
    }

    public boolean hasModifiedBody()
    {
        return hasModifiedBody;
    }

    private boolean hasModifiedBody;
}
