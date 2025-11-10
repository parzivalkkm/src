// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DalvikThrowAnalysis.java

package soot.dexpler;

import soot.*;
import soot.baf.*;
import soot.jimple.*;
import soot.toolkits.exceptions.ThrowableSet;
import soot.toolkits.exceptions.UnitThrowAnalysis;

public class DalvikThrowAnalysis extends UnitThrowAnalysis
{

    public DalvikThrowAnalysis(soot.Singletons.Global g)
    {
    }

    public static DalvikThrowAnalysis v()
    {
        return G.v().soot_dexpler_DalvikThrowAnalysis();
    }

    protected DalvikThrowAnalysis(boolean isInterproc)
    {
        super(isInterproc);
    }

    public DalvikThrowAnalysis(soot.Singletons.Global g, boolean isInterproc)
    {
        super(isInterproc);
    }

    public static DalvikThrowAnalysis interproc()
    {
        return G.v().interproceduralDalvikThrowAnalysis();
    }

    protected ThrowableSet defaultResult()
    {
        return mgr.EMPTY;
    }

    protected soot.toolkits.exceptions.UnitThrowAnalysis.UnitSwitch unitSwitch(SootMethod sm)
    {
        return new soot.toolkits.exceptions.UnitThrowAnalysis.UnitSwitch(sm) {

            public void caseReturnInst(ReturnInst returninst)
            {
            }

            public void caseReturnVoidInst(ReturnVoidInst returnvoidinst)
            {
            }

            public void caseEnterMonitorInst(EnterMonitorInst i)
            {
                result = result.add(UnitSwitch.NULL_POINTER_EXCEPTION);
                result = result.add(UnitSwitch.ILLEGAL_MONITOR_STATE_EXCEPTION);
            }

            public void caseEnterMonitorStmt(EnterMonitorStmt s)
            {
                result = result.add(UnitSwitch.NULL_POINTER_EXCEPTION);
                result = result.add(UnitSwitch.ILLEGAL_MONITOR_STATE_EXCEPTION);
                result = result.add(mightThrow(s.getOp()));
            }

            public void caseAssignStmt(AssignStmt s)
            {
                result = result.add(mightThrow(s.getLeftOp()));
                result = result.add(mightThrow(s.getRightOp()));
            }

            final DalvikThrowAnalysis this$0;

            
            {
                this.this$0 = DalvikThrowAnalysis.this;
                super(DalvikThrowAnalysis.this, sm);
            }
        }
;
    }

    protected soot.toolkits.exceptions.UnitThrowAnalysis.ValueSwitch valueSwitch()
    {
        return new soot.toolkits.exceptions.UnitThrowAnalysis.ValueSwitch() {

            public void caseStringConstant(StringConstant stringconstant)
            {
            }

            public void caseClassConstant(ClassConstant classconstant)
            {
            }

            public void caseCastExpr(CastExpr expr)
            {
                if(expr.getCastType() instanceof PrimType)
                    return;
                Type fromType = expr.getOp().getType();
                Type toType = expr.getCastType();
                result = result.add(ValueSwitch.RESOLVE_CLASS_ERRORS);
                if(toType instanceof RefLikeType)
                {
                    FastHierarchy h = Scene.v().getOrMakeFastHierarchy();
                    if(fromType == null || (fromType instanceof UnknownType) || !(fromType instanceof NullType) && !h.canStoreType(fromType, toType))
                        result = result.add(ValueSwitch.CLASS_CAST_EXCEPTION);
                }
                result = result.add(mightThrow(expr.getOp()));
            }

            final DalvikThrowAnalysis this$0;

            
            {
                this.this$0 = DalvikThrowAnalysis.this;
                super(DalvikThrowAnalysis.this);
            }
        }
;
    }

    public static DalvikThrowAnalysis interproceduralAnalysis = null;











}
