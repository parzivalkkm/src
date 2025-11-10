// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitThrowAnalysis.java

package soot.toolkits.exceptions;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import soot.*;
import soot.baf.*;
import soot.grimp.GrimpValueSwitch;
import soot.grimp.NewInvokeExpr;
import soot.jimple.*;
import soot.options.Options;
import soot.shimple.PhiExpr;
import soot.shimple.ShimpleValueSwitch;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.exceptions:
//            AbstractThrowAnalysis, ThrowableSet

public class UnitThrowAnalysis extends AbstractThrowAnalysis
{
    protected class ValueSwitch
        implements GrimpValueSwitch, ShimpleValueSwitch
    {

        ThrowableSet getResult()
        {
            return result;
        }

        public void caseDoubleConstant(DoubleConstant doubleconstant)
        {
        }

        public void caseFloatConstant(FloatConstant floatconstant)
        {
        }

        public void caseIntConstant(IntConstant intconstant)
        {
        }

        public void caseLongConstant(LongConstant longconstant)
        {
        }

        public void caseNullConstant(NullConstant nullconstant)
        {
        }

        public void caseStringConstant(StringConstant stringconstant)
        {
        }

        public void caseClassConstant(ClassConstant classconstant)
        {
        }

        public void caseMethodHandle(MethodHandle methodhandle)
        {
        }

        public void caseMethodType(MethodType methodtype)
        {
        }

        public void caseAddExpr(AddExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseAndExpr(AndExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseCmpExpr(CmpExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseCmpgExpr(CmpgExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseCmplExpr(CmplExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseDivExpr(DivExpr expr)
        {
            caseBinopDivExpr(expr);
        }

        public void caseEqExpr(EqExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseNeExpr(NeExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseGeExpr(GeExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseGtExpr(GtExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseLeExpr(LeExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseLtExpr(LtExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseMulExpr(MulExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseOrExpr(OrExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseRemExpr(RemExpr expr)
        {
            caseBinopDivExpr(expr);
        }

        public void caseShlExpr(ShlExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseShrExpr(ShrExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseUshrExpr(UshrExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseSubExpr(SubExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseXorExpr(XorExpr expr)
        {
            caseBinopExpr(expr);
        }

        public void caseInterfaceInvokeExpr(InterfaceInvokeExpr expr)
        {
            caseInstanceInvokeExpr(expr);
        }

        public void caseSpecialInvokeExpr(SpecialInvokeExpr expr)
        {
            caseInstanceInvokeExpr(expr);
        }

        public void caseStaticInvokeExpr(StaticInvokeExpr expr)
        {
            result = result.add(mgr.INITIALIZATION_ERRORS);
            for(int i = 0; i < expr.getArgCount(); i++)
                result = result.add(mightThrow(expr.getArg(i)));

            result = result.add(mightThrow(expr.getMethodRef()));
        }

        public void caseVirtualInvokeExpr(VirtualInvokeExpr expr)
        {
            caseInstanceInvokeExpr(expr);
        }

        public void caseDynamicInvokeExpr(DynamicInvokeExpr dynamicinvokeexpr)
        {
        }

        public void caseCastExpr(CastExpr expr)
        {
            result = result.add(mgr.RESOLVE_CLASS_ERRORS);
            Type fromType = expr.getOp().getType();
            Type toType = expr.getCastType();
            if(toType instanceof RefLikeType)
            {
                FastHierarchy h = Scene.v().getOrMakeFastHierarchy();
                if(fromType == null || (fromType instanceof UnknownType) || !(fromType instanceof NullType) && !h.canStoreType(fromType, toType))
                    result = result.add(mgr.CLASS_CAST_EXCEPTION);
            }
            result = result.add(mightThrow(expr.getOp()));
        }

        public void caseInstanceOfExpr(InstanceOfExpr expr)
        {
            result = result.add(mgr.RESOLVE_CLASS_ERRORS);
            result = result.add(mightThrow(expr.getOp()));
        }

        public void caseNewArrayExpr(NewArrayExpr expr)
        {
            if(expr.getBaseType() instanceof RefLikeType)
                result = result.add(mgr.RESOLVE_CLASS_ERRORS);
            Value count = expr.getSize();
            if(!(count instanceof IntConstant) || ((IntConstant)count).isLessThan(UnitThrowAnalysis.INT_CONSTANT_ZERO))
                result = result.add(mgr.NEGATIVE_ARRAY_SIZE_EXCEPTION);
            result = result.add(mightThrow(count));
        }

        public void caseNewMultiArrayExpr(NewMultiArrayExpr expr)
        {
            result = result.add(mgr.RESOLVE_CLASS_ERRORS);
            for(int i = 0; i < expr.getSizeCount(); i++)
            {
                Value count = expr.getSize(i);
                if(!(count instanceof IntConstant) || ((IntConstant)count).isLessThan(UnitThrowAnalysis.INT_CONSTANT_ZERO))
                    result = result.add(mgr.NEGATIVE_ARRAY_SIZE_EXCEPTION);
                result = result.add(mightThrow(count));
            }

        }

        public void caseNewExpr(NewExpr expr)
        {
            result = result.add(mgr.INITIALIZATION_ERRORS);
            for(Iterator iterator = expr.getUseBoxes().iterator(); iterator.hasNext();)
            {
                ValueBox box = (ValueBox)iterator.next();
                result = result.add(mightThrow(box.getValue()));
            }

        }

        public void caseLengthExpr(LengthExpr expr)
        {
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mightThrow(expr.getOp()));
        }

        public void caseNegExpr(NegExpr expr)
        {
            result = result.add(mightThrow(expr.getOp()));
        }

        public void caseArrayRef(ArrayRef ref)
        {
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mgr.ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
            result = result.add(mightThrow(ref.getBase()));
            result = result.add(mightThrow(ref.getIndex()));
        }

        public void caseStaticFieldRef(StaticFieldRef ref)
        {
            result = result.add(mgr.INITIALIZATION_ERRORS);
        }

        public void caseInstanceFieldRef(InstanceFieldRef ref)
        {
            result = result.add(mgr.RESOLVE_FIELD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mightThrow(ref.getBase()));
        }

        public void caseParameterRef(ParameterRef parameterref)
        {
        }

        public void caseCaughtExceptionRef(CaughtExceptionRef caughtexceptionref)
        {
        }

        public void caseThisRef(ThisRef thisref)
        {
        }

        public void caseLocal(Local local)
        {
        }

        public void caseNewInvokeExpr(NewInvokeExpr e)
        {
            caseStaticInvokeExpr(e);
        }

        public void casePhiExpr(PhiExpr e)
        {
            for(Iterator iterator = e.getUseBoxes().iterator(); iterator.hasNext();)
            {
                ValueBox box = (ValueBox)iterator.next();
                result = result.add(mightThrow(box.getValue()));
            }

        }

        public void defaultCase(Object obj1)
        {
        }

        private void caseBinopExpr(BinopExpr expr)
        {
            result = result.add(mightThrow(expr.getOp1()));
            result = result.add(mightThrow(expr.getOp2()));
        }

        private void caseBinopDivExpr(BinopExpr expr)
        {
            Value divisor = expr.getOp2();
            Type divisorType = divisor.getType();
            if(divisorType instanceof UnknownType)
                result = result.add(mgr.ARITHMETIC_EXCEPTION);
            else
            if((divisorType instanceof IntegerType) && (!(divisor instanceof IntConstant) || ((IntConstant)divisor).equals(UnitThrowAnalysis.INT_CONSTANT_ZERO)))
                result = result.add(mgr.ARITHMETIC_EXCEPTION);
            else
            if(divisorType == LongType.v() && (!(divisor instanceof LongConstant) || ((LongConstant)divisor).equals(UnitThrowAnalysis.LONG_CONSTANT_ZERO)))
                result = result.add(mgr.ARITHMETIC_EXCEPTION);
            caseBinopExpr(expr);
        }

        private void caseInstanceInvokeExpr(InstanceInvokeExpr expr)
        {
            result = result.add(mgr.RESOLVE_METHOD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            for(int i = 0; i < expr.getArgCount(); i++)
                result = result.add(mightThrow(expr.getArg(i)));

            result = result.add(mightThrow(expr.getBase()));
            result = result.add(mightThrow(expr.getMethodRef()));
        }

        protected ThrowableSet result;
        final UnitThrowAnalysis this$0;

        protected ValueSwitch()
        {
            this.this$0 = UnitThrowAnalysis.this;
            super();
            result = defaultResult();
        }
    }

    protected class UnitSwitch
        implements InstSwitch, StmtSwitch
    {

        ThrowableSet getResult()
        {
            return result;
        }

        public void caseReturnVoidInst(ReturnVoidInst i)
        {
            result = result.add(mgr.ILLEGAL_MONITOR_STATE_EXCEPTION);
        }

        public void caseReturnInst(ReturnInst i)
        {
            result = result.add(mgr.ILLEGAL_MONITOR_STATE_EXCEPTION);
        }

        public void caseNopInst(NopInst nopinst)
        {
        }

        public void caseGotoInst(GotoInst gotoinst)
        {
        }

        public void caseJSRInst(JSRInst jsrinst)
        {
        }

        public void casePushInst(PushInst pushinst)
        {
        }

        public void casePopInst(PopInst popinst)
        {
        }

        public void caseIdentityInst(IdentityInst identityinst)
        {
        }

        public void caseStoreInst(StoreInst storeinst)
        {
        }

        public void caseLoadInst(LoadInst loadinst)
        {
        }

        public void caseArrayWriteInst(ArrayWriteInst i)
        {
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mgr.ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
            if(i.getOpType() instanceof RefType)
                result = result.add(mgr.ARRAY_STORE_EXCEPTION);
        }

        public void caseArrayReadInst(ArrayReadInst i)
        {
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mgr.ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
        }

        public void caseIfNullInst(IfNullInst ifnullinst)
        {
        }

        public void caseIfNonNullInst(IfNonNullInst ifnonnullinst)
        {
        }

        public void caseIfEqInst(IfEqInst ifeqinst)
        {
        }

        public void caseIfNeInst(IfNeInst ifneinst)
        {
        }

        public void caseIfGtInst(IfGtInst ifgtinst)
        {
        }

        public void caseIfGeInst(IfGeInst ifgeinst)
        {
        }

        public void caseIfLtInst(IfLtInst ifltinst)
        {
        }

        public void caseIfLeInst(IfLeInst ifleinst)
        {
        }

        public void caseIfCmpEqInst(IfCmpEqInst ifcmpeqinst)
        {
        }

        public void caseIfCmpNeInst(IfCmpNeInst ifcmpneinst)
        {
        }

        public void caseIfCmpGtInst(IfCmpGtInst ifcmpgtinst)
        {
        }

        public void caseIfCmpGeInst(IfCmpGeInst ifcmpgeinst)
        {
        }

        public void caseIfCmpLtInst(IfCmpLtInst ifcmpltinst)
        {
        }

        public void caseIfCmpLeInst(IfCmpLeInst ifcmpleinst)
        {
        }

        public void caseStaticGetInst(StaticGetInst i)
        {
            result = result.add(mgr.INITIALIZATION_ERRORS);
        }

        public void caseStaticPutInst(StaticPutInst i)
        {
            result = result.add(mgr.INITIALIZATION_ERRORS);
        }

        public void caseFieldGetInst(FieldGetInst i)
        {
            result = result.add(mgr.RESOLVE_FIELD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
        }

        public void caseFieldPutInst(FieldPutInst i)
        {
            result = result.add(mgr.RESOLVE_FIELD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
        }

        public void caseInstanceCastInst(InstanceCastInst i)
        {
            result = result.add(mgr.RESOLVE_CLASS_ERRORS);
            result = result.add(mgr.CLASS_CAST_EXCEPTION);
        }

        public void caseInstanceOfInst(InstanceOfInst i)
        {
            result = result.add(mgr.RESOLVE_CLASS_ERRORS);
        }

        public void casePrimitiveCastInst(PrimitiveCastInst primitivecastinst)
        {
        }

        public void caseDynamicInvokeInst(DynamicInvokeInst i)
        {
            result = result.add(mgr.RESOLVE_METHOD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mgr.INITIALIZATION_ERRORS);
            result = result.add(ThrowableSet.Manager.v().ALL_THROWABLES);
        }

        public void caseStaticInvokeInst(StaticInvokeInst i)
        {
            result = result.add(mgr.INITIALIZATION_ERRORS);
            result = result.add(mightThrow(i.getMethodRef()));
        }

        public void caseVirtualInvokeInst(VirtualInvokeInst i)
        {
            result = result.add(mgr.RESOLVE_METHOD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mightThrow(i.getMethodRef()));
        }

        public void caseInterfaceInvokeInst(InterfaceInvokeInst i)
        {
            result = result.add(mgr.RESOLVE_METHOD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mightThrow(i.getMethodRef()));
        }

        public void caseSpecialInvokeInst(SpecialInvokeInst i)
        {
            result = result.add(mgr.RESOLVE_METHOD_ERRORS);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mightThrow(i.getMethodRef()));
        }

        public void caseThrowInst(ThrowInst i)
        {
            result = mightThrowImplicitly(i);
            result = result.add(mightThrowExplicitly(i));
        }

        public void caseAddInst(AddInst addinst)
        {
        }

        public void caseAndInst(AndInst andinst)
        {
        }

        public void caseOrInst(OrInst orinst)
        {
        }

        public void caseXorInst(XorInst xorinst)
        {
        }

        public void caseArrayLengthInst(ArrayLengthInst i)
        {
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
        }

        public void caseCmpInst(CmpInst cmpinst)
        {
        }

        public void caseCmpgInst(CmpgInst cmpginst)
        {
        }

        public void caseCmplInst(CmplInst cmplinst)
        {
        }

        public void caseDivInst(DivInst i)
        {
            if((i.getOpType() instanceof IntegerType) || i.getOpType() == LongType.v())
                result = result.add(mgr.ARITHMETIC_EXCEPTION);
        }

        public void caseIncInst(IncInst incinst)
        {
        }

        public void caseMulInst(MulInst mulinst)
        {
        }

        public void caseRemInst(RemInst i)
        {
            if((i.getOpType() instanceof IntegerType) || i.getOpType() == LongType.v())
                result = result.add(mgr.ARITHMETIC_EXCEPTION);
        }

        public void caseSubInst(SubInst subinst)
        {
        }

        public void caseShlInst(ShlInst shlinst)
        {
        }

        public void caseShrInst(ShrInst shrinst)
        {
        }

        public void caseUshrInst(UshrInst ushrinst)
        {
        }

        public void caseNewInst(NewInst i)
        {
            result = result.add(mgr.INITIALIZATION_ERRORS);
        }

        public void caseNegInst(NegInst neginst)
        {
        }

        public void caseSwapInst(SwapInst swapinst)
        {
        }

        public void caseDup1Inst(Dup1Inst dup1inst)
        {
        }

        public void caseDup2Inst(Dup2Inst dup2inst)
        {
        }

        public void caseDup1_x1Inst(Dup1_x1Inst dup1_x1inst)
        {
        }

        public void caseDup1_x2Inst(Dup1_x2Inst dup1_x2inst)
        {
        }

        public void caseDup2_x1Inst(Dup2_x1Inst dup2_x1inst)
        {
        }

        public void caseDup2_x2Inst(Dup2_x2Inst dup2_x2inst)
        {
        }

        public void caseNewArrayInst(NewArrayInst i)
        {
            result = result.add(mgr.RESOLVE_CLASS_ERRORS);
            result = result.add(mgr.NEGATIVE_ARRAY_SIZE_EXCEPTION);
        }

        public void caseNewMultiArrayInst(NewMultiArrayInst i)
        {
            result = result.add(mgr.RESOLVE_CLASS_ERRORS);
            result = result.add(mgr.NEGATIVE_ARRAY_SIZE_EXCEPTION);
        }

        public void caseLookupSwitchInst(LookupSwitchInst lookupswitchinst)
        {
        }

        public void caseTableSwitchInst(TableSwitchInst tableswitchinst)
        {
        }

        public void caseEnterMonitorInst(EnterMonitorInst i)
        {
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
        }

        public void caseExitMonitorInst(ExitMonitorInst i)
        {
            result = result.add(mgr.ILLEGAL_MONITOR_STATE_EXCEPTION);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
        }

        public void caseAssignStmt(AssignStmt s)
        {
            Value lhs = s.getLeftOp();
            if((lhs instanceof ArrayRef) && ((lhs.getType() instanceof UnknownType) || (lhs.getType() instanceof RefType)))
                result = result.add(mgr.ARRAY_STORE_EXCEPTION);
            result = result.add(mightThrow(s.getLeftOp()));
            result = result.add(mightThrow(s.getRightOp()));
        }

        public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
        {
        }

        public void caseEnterMonitorStmt(EnterMonitorStmt s)
        {
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mightThrow(s.getOp()));
        }

        public void caseExitMonitorStmt(ExitMonitorStmt s)
        {
            result = result.add(mgr.ILLEGAL_MONITOR_STATE_EXCEPTION);
            result = result.add(mgr.NULL_POINTER_EXCEPTION);
            result = result.add(mightThrow(s.getOp()));
        }

        public void caseGotoStmt(GotoStmt gotostmt)
        {
        }

        public void caseIdentityStmt(IdentityStmt identitystmt)
        {
        }

        public void caseIfStmt(IfStmt s)
        {
            result = result.add(mightThrow(s.getCondition()));
        }

        public void caseInvokeStmt(InvokeStmt s)
        {
            result = result.add(mightThrow(s.getInvokeExpr()));
        }

        public void caseLookupSwitchStmt(LookupSwitchStmt s)
        {
            result = result.add(mightThrow(s.getKey()));
        }

        public void caseNopStmt(NopStmt nopstmt)
        {
        }

        public void caseRetStmt(RetStmt retstmt)
        {
        }

        public void caseReturnStmt(ReturnStmt returnstmt)
        {
        }

        public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
        {
        }

        public void caseTableSwitchStmt(TableSwitchStmt s)
        {
            result = result.add(mightThrow(s.getKey()));
        }

        public void caseThrowStmt(ThrowStmt s)
        {
            result = mightThrowImplicitly(s);
            result = result.add(mightThrowExplicitly(s, sm));
        }

        public void defaultCase(Object obj1)
        {
        }

        protected ThrowableSet result;
        protected SootMethod sm;
        final UnitThrowAnalysis this$0;

        public UnitSwitch(SootMethod sm)
        {
            this.this$0 = UnitThrowAnalysis.this;
            super();
            result = defaultResult();
            this.sm = sm;
        }
    }


    public UnitThrowAnalysis(soot.Singletons.Global g)
    {
        this(false);
    }

    protected UnitThrowAnalysis()
    {
        this(false);
    }

    public static UnitThrowAnalysis v()
    {
        return G.v().soot_toolkits_exceptions_UnitThrowAnalysis();
    }

    protected UnitThrowAnalysis(boolean isInterproc)
    {
        mgr = ThrowableSet.Manager.v();
        implicitThrowExceptions = ThrowableSet.Manager.v().VM_ERRORS.add(ThrowableSet.Manager.v().NULL_POINTER_EXCEPTION).add(ThrowableSet.Manager.v().ILLEGAL_MONITOR_STATE_EXCEPTION);
        methodToThrowSet = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public ThrowableSet load(SootMethod sm)
                throws Exception
            {
                return mightThrow(sm, new HashSet());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final UnitThrowAnalysis this$0;

            
            {
                this.this$0 = UnitThrowAnalysis.this;
                super();
            }
        }
);
        this.isInterproc = isInterproc;
    }

    public static UnitThrowAnalysis interproc()
    {
        if(interproceduralAnalysis == null)
            interproceduralAnalysis = new UnitThrowAnalysis(true);
        return interproceduralAnalysis;
    }

    protected ThrowableSet defaultResult()
    {
        return mgr.VM_ERRORS;
    }

    protected UnitSwitch unitSwitch(SootMethod sm)
    {
        return new UnitSwitch(sm);
    }

    protected ValueSwitch valueSwitch()
    {
        return new ValueSwitch();
    }

    public ThrowableSet mightThrow(Unit u)
    {
        return mightThrow(u, ((SootMethod) (null)));
    }

    public ThrowableSet mightThrow(Unit u, SootMethod sm)
    {
        UnitSwitch sw = unitSwitch(sm);
        u.apply(sw);
        return sw.getResult();
    }

    public ThrowableSet mightThrowImplicitly(ThrowInst t)
    {
        return implicitThrowExceptions;
    }

    public ThrowableSet mightThrowImplicitly(ThrowStmt t)
    {
        return implicitThrowExceptions;
    }

    protected ThrowableSet mightThrow(Value v)
    {
        ValueSwitch sw = valueSwitch();
        v.apply(sw);
        return sw.getResult();
    }

    public ThrowableSet mightThrow(SootMethodRef m)
    {
        SootMethod sm = m.tryResolve();
        if(sm != null)
            return mightThrow(sm);
        else
            return mgr.ALL_THROWABLES;
    }

    public ThrowableSet mightThrow(SootMethod sm)
    {
        if(!isInterproc)
            return ThrowableSet.Manager.v().ALL_THROWABLES;
        else
            return (ThrowableSet)methodToThrowSet.getUnchecked(sm);
    }

    private ThrowableSet mightThrow(SootMethod sm, Set doneSet)
    {
        if(!doneSet.add(sm))
            return ThrowableSet.Manager.v().EMPTY;
        if(!sm.hasActiveBody())
            if(Options.v().src_prec() == 7)
                return ThrowableSet.Manager.v().ALL_THROWABLES;
            else
                return ThrowableSet.Manager.v().EMPTY;
        PatchingChain units = sm.getActiveBody().getUnits();
        Map unitToTraps = sm.getActiveBody().getTraps().isEmpty() ? null : ((Map) (new HashMap()));
        for(Iterator iterator = sm.getActiveBody().getTraps().iterator(); iterator.hasNext();)
        {
            Trap t = (Trap)iterator.next();
            Iterator unitIt = units.iterator(t.getBeginUnit(), units.getPredOf(t.getEndUnit()));
            while(unitIt.hasNext()) 
            {
                Unit unit = (Unit)unitIt.next();
                Collection unitsForTrap = (Collection)unitToTraps.get(unit);
                if(unitsForTrap == null)
                {
                    unitsForTrap = new ArrayList();
                    unitToTraps.put(unit, unitsForTrap);
                }
                unitsForTrap.add(t);
            }
        }

        ThrowableSet methodSet = ThrowableSet.Manager.v().EMPTY;
        if(sm.hasActiveBody())
        {
            Body methodBody = sm.getActiveBody();
            Iterator iterator1 = methodBody.getUnits().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Unit u = (Unit)iterator1.next();
                if(u instanceof Stmt)
                {
                    Stmt stmt = (Stmt)u;
                    ThrowableSet curStmtSet;
                    if(stmt.containsInvokeExpr())
                    {
                        InvokeExpr inv = stmt.getInvokeExpr();
                        curStmtSet = mightThrow(inv.getMethod(), doneSet);
                    } else
                    {
                        curStmtSet = mightThrow(u, sm);
                    }
                    if(unitToTraps != null)
                    {
                        Collection trapsForUnit = (Collection)unitToTraps.get(stmt);
                        if(trapsForUnit != null)
                        {
                            for(Iterator iterator2 = trapsForUnit.iterator(); iterator2.hasNext();)
                            {
                                Trap t = (Trap)iterator2.next();
                                ThrowableSet.Pair p = curStmtSet.whichCatchableAs(t.getException().getType());
                                curStmtSet = curStmtSet.remove(p.getCaught());
                            }

                        }
                    }
                    methodSet = methodSet.add(curStmtSet);
                }
            } while(true);
        }
        return methodSet;
    }

    protected final ThrowableSet.Manager mgr;
    private final ThrowableSet implicitThrowExceptions;
    protected final boolean isInterproc;
    public static UnitThrowAnalysis interproceduralAnalysis = null;
    protected final LoadingCache methodToThrowSet;
    private static final IntConstant INT_CONSTANT_ZERO = IntConstant.v(0);
    private static final LongConstant LONG_CONSTANT_ZERO = LongConstant.v(0L);




}
