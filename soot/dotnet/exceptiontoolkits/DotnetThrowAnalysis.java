// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetThrowAnalysis.java

package soot.dotnet.exceptiontoolkits;

import soot.*;
import soot.baf.*;
import soot.dotnet.types.DotnetBasicTypes;
import soot.grimp.NewInvokeExpr;
import soot.jimple.*;
import soot.toolkits.exceptions.ThrowableSet;
import soot.toolkits.exceptions.UnitThrowAnalysis;

public class DotnetThrowAnalysis extends UnitThrowAnalysis
{

    public DotnetThrowAnalysis(soot.Singletons.Global g)
    {
    }

    public static DotnetThrowAnalysis v()
    {
        return G.v().soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis();
    }

    protected DotnetThrowAnalysis(boolean isInterproc)
    {
        super(isInterproc);
    }

    public DotnetThrowAnalysis(soot.Singletons.Global g, boolean isInterproc)
    {
        super(isInterproc);
    }

    protected ThrowableSet defaultResult()
    {
        return mgr.EMPTY;
    }

    protected soot.toolkits.exceptions.UnitThrowAnalysis.UnitSwitch unitSwitch(SootMethod sm)
    {
        return new soot.toolkits.exceptions.UnitThrowAnalysis.UnitSwitch(sm) {

            public void caseReturnVoidInst(ReturnVoidInst returnvoidinst)
            {
            }

            public void caseReturnInst(ReturnInst returninst)
            {
            }

            public void caseIdentityInst(IdentityInst i)
            {
                Value rightOp = i.getRightOp();
                if(rightOp instanceof CaughtExceptionRef)
                    result = result.add(Scene.v().getRefType(i.getLeftOp().getType().toString()));
            }

            public void caseStoreInst(StoreInst storeinst)
            {
            }

            public void caseLoadInst(LoadInst loadinst)
            {
            }

            public void caseArrayWriteInst(ArrayWriteInst i)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(Scene.v().getRefType("System.IndexOutOfRangeException"));
                if(i.getOpType() instanceof RefType)
                    result = result.add(Scene.v().getRefType("System.ArrayTypeMismatchException"));
            }

            public void caseArrayReadInst(ArrayReadInst i)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(Scene.v().getRefType("System.IndexOutOfRangeException"));
            }

            public void caseStaticGetInst(StaticGetInst i)
            {
                result = result.add(Scene.v().getRefType("System.FieldAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingFieldException"));
            }

            public void caseStaticPutInst(StaticPutInst i)
            {
                result = result.add(Scene.v().getRefType("System.FieldAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingFieldException"));
            }

            public void caseFieldGetInst(FieldGetInst i)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(Scene.v().getRefType("System.FieldAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingFieldException"));
            }

            public void caseFieldPutInst(FieldPutInst i)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(Scene.v().getRefType("System.FieldAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingFieldException"));
            }

            public void caseInstanceCastInst(InstanceCastInst i)
            {
                result = result.add(Scene.v().getRefType("System.InvalidCastException"));
                result = result.add(Scene.v().getRefType("System.TypeLoadException"));
            }

            public void caseInstanceOfInst(InstanceOfInst i)
            {
                result = result.add(Scene.v().getRefType("System.TypeLoadException"));
            }

            public void casePrimitiveCastInst(PrimitiveCastInst i)
            {
                result = result.add(Scene.v().getRefType("System.TypeLoadException"));
                result = result.add(Scene.v().getRefType("System.InvalidCastException"));
            }

            public void caseDynamicInvokeInst(DynamicInvokeInst dynamicinvokeinst)
            {
            }

            public void caseStaticInvokeInst(StaticInvokeInst i)
            {
                result = result.add(Scene.v().getRefType("System.MethodAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingMethodException"));
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(mightThrow(i.getMethodRef()));
            }

            public void caseVirtualInvokeInst(VirtualInvokeInst i)
            {
                result = result.add(Scene.v().getRefType("System.MethodAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingMethodException"));
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(mightThrow(i.getMethodRef()));
            }

            public void caseInterfaceInvokeInst(InterfaceInvokeInst i)
            {
                result = result.add(Scene.v().getRefType("System.MethodAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingMethodException"));
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(mightThrow(i.getMethodRef()));
            }

            public void caseSpecialInvokeInst(SpecialInvokeInst i)
            {
                result = result.add(Scene.v().getRefType("System.MethodAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingMethodException"));
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(mightThrow(i.getMethodRef()));
            }

            public void caseThrowInst(ThrowInst i)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(mightThrowExplicitly(i));
            }

            public void caseArrayLengthInst(ArrayLengthInst i)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
            }

            public void caseDivInst(DivInst i)
            {
                result = result.add(Scene.v().getRefType("System.ArithmeticException"));
                result = result.add(Scene.v().getRefType("System.DivideByZeroException"));
            }

            public void caseRemInst(RemInst i)
            {
                result = result.add(Scene.v().getRefType("System.ArithmeticException"));
                result = result.add(Scene.v().getRefType("System.DivideByZeroException"));
            }

            public void caseNewInst(NewInst i)
            {
                result = result.add(Scene.v().getRefType("System.InvalidOperationException"));
                result = result.add(Scene.v().getRefType("System.MethodAccessException"));
                result = result.add(Scene.v().getRefType("System.OutOfMemoryException"));
                result = result.add(Scene.v().getRefType("System.MissingMethodException"));
            }

            public void caseNewArrayInst(NewArrayInst i)
            {
                result = result.add(Scene.v().getRefType("System.OutOfMemoryException"));
                result = result.add(Scene.v().getRefType("System.OverflowException"));
            }

            public void caseNewMultiArrayInst(NewMultiArrayInst i)
            {
                result = result.add(Scene.v().getRefType("System.OutOfMemoryException"));
                result = result.add(Scene.v().getRefType("System.OverflowException"));
            }

            public void caseLookupSwitchInst(LookupSwitchInst lookupswitchinst)
            {
            }

            public void caseTableSwitchInst(TableSwitchInst tableswitchinst)
            {
            }

            public void caseEnterMonitorInst(EnterMonitorInst entermonitorinst)
            {
            }

            public void caseExitMonitorInst(ExitMonitorInst exitmonitorinst)
            {
            }

            public void caseAssignStmt(AssignStmt s)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(Scene.v().getRefType("System.TypeLoadException"));
                result = result.add(mightThrow(s.getLeftOp()));
                result = result.add(mightThrow(s.getRightOp()));
            }

            public void caseEnterMonitorStmt(EnterMonitorStmt entermonitorstmt)
            {
            }

            public void caseExitMonitorStmt(ExitMonitorStmt exitmonitorstmt)
            {
            }

            public void caseGotoStmt(GotoStmt gotostmt)
            {
            }

            public void caseIdentityStmt(IdentityStmt s)
            {
                Value rightOp = s.getRightOp();
                if(rightOp instanceof CaughtExceptionRef)
                    result = result.add(Scene.v().getRefType(s.getLeftOp().getType().toString()));
            }

            public void caseIfStmt(IfStmt s)
            {
                result = result.add(mightThrow(s.getCondition()));
            }

            public void caseInvokeStmt(InvokeStmt s)
            {
                result = result.add(mightThrow(s.getInvokeExpr()));
            }

            public void caseLookupSwitchStmt(LookupSwitchStmt lookupswitchstmt)
            {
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
                result = result.add(Scene.v().getRefType(s.getOp().getType().toString()));
                result = result.add(mightThrowExplicitly(s, sm));
            }

            public void defaultCase(Object obj1)
            {
            }

            final DotnetThrowAnalysis this$0;

            
            {
                this.this$0 = DotnetThrowAnalysis.this;
                super(DotnetThrowAnalysis.this, sm);
            }
        }
;
    }

    protected soot.toolkits.exceptions.UnitThrowAnalysis.ValueSwitch valueSwitch()
    {
        return new soot.toolkits.exceptions.UnitThrowAnalysis.ValueSwitch() {

            public void caseClassConstant(ClassConstant c)
            {
                result = result.add(Scene.v().getRefType("System.TypeLoadException"));
            }

            public void caseMethodHandle(MethodHandle methodhandle)
            {
            }

            public void caseMethodType(MethodType methodtype)
            {
            }

            public void caseDivExpr(DivExpr expr)
            {
                caseBinopDivExpr(expr);
            }

            public void caseRemExpr(RemExpr expr)
            {
                caseBinopDivExpr(expr);
            }

            public void caseInterfaceInvokeExpr(InterfaceInvokeExpr expr)
            {
                caseInstanceInvokeExpr(expr, false);
            }

            public void caseSpecialInvokeExpr(SpecialInvokeExpr expr)
            {
                caseInstanceInvokeExpr(expr, false);
            }

            public void caseStaticInvokeExpr(StaticInvokeExpr expr)
            {
                caseInstanceInvokeExpr(expr, true);
            }

            public void caseVirtualInvokeExpr(VirtualInvokeExpr expr)
            {
                caseInstanceInvokeExpr(expr, false);
            }

            public void caseDynamicInvokeExpr(DynamicInvokeExpr dynamicinvokeexpr)
            {
            }

            public void caseCastExpr(CastExpr expr)
            {
                result = result.add(Scene.v().getRefType("System.OutOfMemoryException"));
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                Type fromType = expr.getOp().getType();
                Type toType = expr.getCastType();
                if(!(fromType instanceof RefLikeType))
                    result = result.add(Scene.v().getRefType("System.InvalidCastException"));
                if(toType instanceof RefLikeType)
                {
                    FastHierarchy h = Scene.v().getOrMakeFastHierarchy();
                    if(fromType == null || (fromType instanceof UnknownType) || !(fromType instanceof NullType) && !h.canStoreType(fromType, toType))
                        result = result.add(Scene.v().getRefType("System.TypeLoadException"));
                }
                result = result.add(mightThrow(expr.getOp()));
            }

            public void caseInstanceOfExpr(InstanceOfExpr expr)
            {
                result = result.add(Scene.v().getRefType("System.TypeLoadException"));
                result = result.add(mightThrow(expr.getOp()));
            }

            public void caseNewArrayExpr(NewArrayExpr expr)
            {
                result = result.add(Scene.v().getRefType("System.OutOfMemoryException"));
                Value count = expr.getSize();
                if(!(count instanceof IntConstant) || ((IntConstant)count).lessThan(DotnetThrowAnalysis.INT_CONSTANT_ZERO).equals(DotnetThrowAnalysis.INT_CONSTANT_ZERO))
                    result = result.add(Scene.v().getRefType("System.OverflowException"));
                result = result.add(mightThrow(count));
            }

            public void caseNewMultiArrayExpr(NewMultiArrayExpr expr)
            {
                result = result.add(Scene.v().getRefType("System.OutOfMemoryException"));
                for(int i = 0; i < expr.getSizeCount(); i++)
                {
                    Value count = expr.getSize(i);
                    if(!(count instanceof IntConstant) || ((IntConstant)count).lessThan(DotnetThrowAnalysis.INT_CONSTANT_ZERO).equals(DotnetThrowAnalysis.INT_CONSTANT_ZERO))
                        result = result.add(Scene.v().getRefType("System.OverflowException"));
                    result = result.add(mightThrow(count));
                }

            }

            public void caseNewExpr(NewExpr newexpr)
            {
            }

            public void caseLengthExpr(LengthExpr expr)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(mightThrow(expr.getOp()));
            }

            public void caseArrayRef(ArrayRef ref)
            {
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(Scene.v().getRefType("System.IndexOutOfRangeException"));
                result = result.add(mightThrow(ref.getBase()));
                result = result.add(mightThrow(ref.getIndex()));
            }

            public void caseStaticFieldRef(StaticFieldRef ref)
            {
                result = result.add(Scene.v().getRefType("System.FieldAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingFieldException"));
            }

            public void caseInstanceFieldRef(InstanceFieldRef ref)
            {
                result = result.add(Scene.v().getRefType("System.FieldAccessException"));
                result = result.add(Scene.v().getRefType("System.InvalidOperationException"));
                result = result.add(Scene.v().getRefType("System.MissingFieldException"));
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                result = result.add(mightThrow(ref.getBase()));
            }

            public void caseParameterRef(ParameterRef parameterref)
            {
            }

            public void caseCaughtExceptionRef(CaughtExceptionRef v)
            {
                result = result.add(Scene.v().getRefType(v.getType().toString()));
            }

            public void caseLocal(Local l)
            {
                result = result.add(Scene.v().getRefType("System.VerificationException"));
            }

            public void caseNewInvokeExpr(NewInvokeExpr e)
            {
                caseStaticInvokeExpr(e);
            }

            public void defaultCase(Object obj1)
            {
            }

            private void caseBinopDivExpr(BinopExpr expr)
            {
                Value divisor = expr.getOp2();
                Type divisorType = divisor.getType();
                if((divisorType instanceof UnknownType) || (divisorType instanceof IntegerType) && (!(divisor instanceof IntConstant) || divisor.equals(DotnetThrowAnalysis.INT_CONSTANT_ZERO)) || (divisorType instanceof LongType) && (!(divisor instanceof LongConstant) || divisor.equals(DotnetThrowAnalysis.LONG_CONSTANT_ZERO)))
                    result = result.add(Scene.v().getRefType("System.DivideByZeroException"));
                result = result.add(Scene.v().getRefType("System.ArithmeticException"));
                result = result.add(mightThrow(expr.getOp1()));
                result = result.add(mightThrow(expr.getOp2()));
            }

            private void caseInstanceInvokeExpr(InvokeExpr expr, boolean staticInvoke)
            {
                result = result.add(Scene.v().getRefType("System.MethodAccessException"));
                result = result.add(Scene.v().getRefType("System.MissingMethodException"));
                result = result.add(Scene.v().getRefType("System.NullReferenceException"));
                for(int i = 0; i < expr.getArgCount(); i++)
                    result = result.add(mightThrow(expr.getArg(i)));

                if(!staticInvoke)
                    result = result.add(mightThrow(((InstanceInvokeExpr)expr).getBase()));
                result = result.add(mightThrow(expr.getMethodRef()));
            }

            final DotnetThrowAnalysis this$0;

            
            {
                this.this$0 = DotnetThrowAnalysis.this;
                super(DotnetThrowAnalysis.this);
            }
        }
;
    }

    public static DotnetThrowAnalysis interproceduralAnalysis = null;
    private static final IntConstant INT_CONSTANT_ZERO = IntConstant.v(0);
    private static final LongConstant LONG_CONSTANT_ZERO = LongConstant.v(0L);




















}
