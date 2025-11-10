// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StackTypeHeightCalculator.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.baf.*;
import soot.baf.internal.AbstractOpTypeInst;
import soot.baf.internal.BPopInst;
import soot.jbco.util.Debugger;
import soot.jimple.Constant;
import soot.toolkits.graph.BriefUnitGraph;
import soot.util.Chain;

public class StackTypeHeightCalculator
{
    protected class StackEffectSwitch
        implements InstSwitch
    {

        public void caseReturnInst(ReturnInst i)
        {
            remove_types = (new Type[] {
                i.getOpType()
            });
            add_types = null;
        }

        public void caseReturnVoidInst(ReturnVoidInst i)
        {
            remove_types = null;
            add_types = null;
        }

        public void caseNopInst(NopInst i)
        {
            remove_types = null;
            add_types = null;
        }

        public void caseGotoInst(GotoInst i)
        {
            remove_types = null;
            add_types = null;
        }

        public void caseJSRInst(JSRInst i)
        {
            remove_types = null;
            add_types = (new Type[] {
                StmtAddressType.v()
            });
        }

        public void casePushInst(PushInst i)
        {
            remove_types = null;
            add_types = (new Type[] {
                i.getConstant().getType()
            });
        }

        public void casePopInst(PopInst i)
        {
            remove_types = (new Type[] {
                ((BPopInst)i).getType()
            });
            add_types = null;
        }

        public void caseIdentityInst(IdentityInst i)
        {
            remove_types = null;
            add_types = null;
        }

        public void caseStoreInst(StoreInst i)
        {
            remove_types = (new Type[] {
                ((AbstractOpTypeInst)i).getOpType()
            });
            add_types = null;
        }

        public void caseLoadInst(LoadInst i)
        {
            remove_types = null;
            add_types = null;
            if(bafToJLocals != null)
            {
                Local jl = (Local)bafToJLocals.get(i.getLocal());
                if(jl != null)
                    add_types = (new Type[] {
                        jl.getType()
                    });
            }
            if(add_types == null)
                add_types = (new Type[] {
                    i.getOpType()
                });
        }

        public void caseArrayWriteInst(ArrayWriteInst i)
        {
            remove_types = (new Type[] {
                RefType.v(), IntType.v(), i.getOpType()
            });
            add_types = null;
        }

        public void caseArrayReadInst(ArrayReadInst i)
        {
            remove_types = (new Type[] {
                RefType.v(), IntType.v()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseIfNullInst(IfNullInst i)
        {
            remove_types = (new Type[] {
                RefType.v("java.lang.Object")
            });
            add_types = null;
        }

        public void caseIfNonNullInst(IfNonNullInst i)
        {
            remove_types = (new Type[] {
                RefType.v("java.lang.Object")
            });
            add_types = null;
        }

        public void caseIfEqInst(IfEqInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseIfNeInst(IfNeInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseIfGtInst(IfGtInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseIfGeInst(IfGeInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseIfLtInst(IfLtInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseIfLeInst(IfLeInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseIfCmpEqInst(IfCmpEqInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = null;
        }

        public void caseIfCmpNeInst(IfCmpNeInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = null;
        }

        public void caseIfCmpGtInst(IfCmpGtInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = null;
        }

        public void caseIfCmpGeInst(IfCmpGeInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = null;
        }

        public void caseIfCmpLtInst(IfCmpLtInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = null;
        }

        public void caseIfCmpLeInst(IfCmpLeInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = null;
        }

        public void caseStaticGetInst(StaticGetInst i)
        {
            remove_types = null;
            add_types = (new Type[] {
                i.getField().getType()
            });
        }

        public void caseStaticPutInst(StaticPutInst i)
        {
            remove_types = (new Type[] {
                i.getField().getType()
            });
            add_types = null;
        }

        public void caseFieldGetInst(FieldGetInst i)
        {
            remove_types = (new Type[] {
                i.getField().getDeclaringClass().getType()
            });
            add_types = (new Type[] {
                i.getField().getType()
            });
        }

        public void caseFieldPutInst(FieldPutInst i)
        {
            remove_types = (new Type[] {
                i.getField().getDeclaringClass().getType(), i.getField().getType()
            });
            add_types = null;
        }

        public void caseInstanceCastInst(InstanceCastInst i)
        {
            remove_types = (new Type[] {
                RefType.v("java.lang.Object")
            });
            add_types = (new Type[] {
                i.getCastType()
            });
        }

        public void caseInstanceOfInst(InstanceOfInst i)
        {
            remove_types = (new Type[] {
                RefType.v("java.lang.Object")
            });
            add_types = (new Type[] {
                IntType.v()
            });
        }

        public void casePrimitiveCastInst(PrimitiveCastInst i)
        {
            remove_types = (new Type[] {
                i.getFromType()
            });
            add_types = (new Type[] {
                i.getToType()
            });
        }

        public void caseDynamicInvokeInst(DynamicInvokeInst i)
        {
            SootMethod m = i.getMethod();
            Object args[] = m.getParameterTypes().toArray();
            remove_types = new Type[args.length];
            for(int ii = 0; ii < args.length; ii++)
                remove_types[ii] = (Type)args[ii];

            if(m.getReturnType() instanceof VoidType)
                add_types = null;
            else
                add_types = (new Type[] {
                    m.getReturnType()
                });
        }

        public void caseStaticInvokeInst(StaticInvokeInst i)
        {
            SootMethod m = i.getMethod();
            Object args[] = m.getParameterTypes().toArray();
            remove_types = new Type[args.length];
            for(int ii = 0; ii < args.length; ii++)
                remove_types[ii] = (Type)args[ii];

            if(m.getReturnType() instanceof VoidType)
                add_types = null;
            else
                add_types = (new Type[] {
                    m.getReturnType()
                });
        }

        private void instanceinvoke(MethodArgInst i)
        {
            SootMethod m = i.getMethod();
            int length = m.getParameterCount();
            remove_types = new Type[length + 1];
            remove_types[0] = RefType.v();
            System.arraycopy(((Object) (m.getParameterTypes().toArray())), 0, remove_types, 1, length);
            if(m.getReturnType() instanceof VoidType)
                add_types = null;
            else
                add_types = (new Type[] {
                    m.getReturnType()
                });
        }

        public void caseVirtualInvokeInst(VirtualInvokeInst i)
        {
            instanceinvoke(i);
        }

        public void caseInterfaceInvokeInst(InterfaceInvokeInst i)
        {
            instanceinvoke(i);
        }

        public void caseSpecialInvokeInst(SpecialInvokeInst i)
        {
            instanceinvoke(i);
        }

        public void caseThrowInst(ThrowInst i)
        {
            remove_types = (new Type[] {
                RefType.v("java.lang.Throwable")
            });
            add_types = null;
        }

        public void caseAddInst(AddInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        private void bitOps(OpTypeArgInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseAndInst(AndInst i)
        {
            bitOps(i);
        }

        public void caseOrInst(OrInst i)
        {
            bitOps(i);
        }

        public void caseXorInst(XorInst i)
        {
            bitOps(i);
        }

        public void caseArrayLengthInst(ArrayLengthInst i)
        {
            remove_types = (new Type[] {
                RefType.v()
            });
            add_types = (new Type[] {
                IntType.v()
            });
        }

        public void caseCmpInst(CmpInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                IntType.v()
            });
        }

        public void caseCmpgInst(CmpgInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                IntType.v()
            });
        }

        public void caseCmplInst(CmplInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                IntType.v()
            });
        }

        public void caseDivInst(DivInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseIncInst(IncInst i)
        {
            remove_types = null;
            add_types = null;
        }

        public void caseMulInst(MulInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseRemInst(RemInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseSubInst(SubInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseShlInst(ShlInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseShrInst(ShrInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseUshrInst(UshrInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), i.getOpType()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseNewInst(NewInst i)
        {
            remove_types = null;
            add_types = (new Type[] {
                i.getBaseType()
            });
        }

        public void caseNegInst(NegInst i)
        {
            remove_types = null;
            add_types = null;
        }

        public void caseSwapInst(SwapInst i)
        {
            remove_types = (new Type[] {
                i.getFromType(), i.getToType()
            });
            add_types = (new Type[] {
                i.getToType(), i.getFromType()
            });
        }

        public void caseDup1Inst(Dup1Inst i)
        {
            remove_types = (new Type[] {
                i.getOp1Type()
            });
            add_types = (new Type[] {
                i.getOp1Type(), i.getOp1Type()
            });
        }

        public void caseDup2Inst(Dup2Inst i)
        {
            if(!(i.getOp1Type() instanceof DoubleType) && !(i.getOp1Type() instanceof LongType))
            {
                add_types = (new Type[] {
                    i.getOp2Type(), i.getOp1Type()
                });
                remove_types = null;
            } else
            {
                add_types = (new Type[] {
                    i.getOp1Type()
                });
                remove_types = null;
            }
        }

        public void caseDup1_x1Inst(Dup1_x1Inst i)
        {
            remove_types = (new Type[] {
                i.getUnder1Type(), i.getOp1Type()
            });
            add_types = (new Type[] {
                i.getOp1Type(), i.getUnder1Type(), i.getOp1Type()
            });
        }

        public void caseDup1_x2Inst(Dup1_x2Inst i)
        {
            Type u1 = i.getUnder1Type();
            if((u1 instanceof DoubleType) || (u1 instanceof LongType))
            {
                remove_types = (new Type[] {
                    u1, i.getOp1Type()
                });
                add_types = (new Type[] {
                    i.getOp1Type(), u1, i.getOp1Type()
                });
            } else
            {
                remove_types = (new Type[] {
                    i.getUnder2Type(), u1, i.getOp1Type()
                });
                add_types = (new Type[] {
                    i.getOp1Type(), i.getUnder2Type(), u1, i.getOp1Type()
                });
            }
        }

        public void caseDup2_x1Inst(Dup2_x1Inst i)
        {
            Type ot = i.getOp1Type();
            if((ot instanceof DoubleType) || (ot instanceof LongType))
            {
                remove_types = (new Type[] {
                    i.getUnder1Type(), ot
                });
                add_types = (new Type[] {
                    ot, i.getUnder1Type(), ot
                });
            } else
            {
                remove_types = (new Type[] {
                    i.getUnder1Type(), i.getOp2Type(), ot
                });
                add_types = (new Type[] {
                    i.getOp2Type(), ot, i.getUnder1Type(), i.getOp2Type(), ot
                });
            }
        }

        public void caseDup2_x2Inst(Dup2_x2Inst i)
        {
            Type u1 = i.getUnder1Type();
            Type o1 = i.getOp1Type();
            if((u1 instanceof DoubleType) || (u1 instanceof LongType))
            {
                if((o1 instanceof DoubleType) || (o1 instanceof LongType))
                {
                    remove_types = (new Type[] {
                        u1, o1
                    });
                    add_types = (new Type[] {
                        o1, u1, o1
                    });
                } else
                {
                    remove_types = (new Type[] {
                        u1, i.getOp2Type(), o1
                    });
                    add_types = (new Type[] {
                        i.getOp2Type(), o1, u1, i.getOp2Type(), o1
                    });
                }
            } else
            if((o1 instanceof DoubleType) || (o1 instanceof LongType))
            {
                remove_types = (new Type[] {
                    i.getUnder2Type(), u1, o1
                });
                add_types = (new Type[] {
                    o1, i.getUnder2Type(), u1, o1
                });
            } else
            {
                remove_types = (new Type[] {
                    i.getUnder2Type(), u1, i.getOp2Type(), o1
                });
                add_types = (new Type[] {
                    i.getOp2Type(), o1, i.getUnder2Type(), u1, i.getOp2Type(), o1
                });
            }
        }

        public void caseNewArrayInst(NewArrayInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = (new Type[] {
                RefType.v()
            });
        }

        public void caseNewMultiArrayInst(NewMultiArrayInst i)
        {
            remove_types = new Type[i.getDimensionCount()];
            for(int ii = 0; ii < remove_types.length; ii++)
                remove_types[ii] = IntType.v();

            add_types = (new Type[] {
                RefType.v()
            });
        }

        public void caseLookupSwitchInst(LookupSwitchInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseTableSwitchInst(TableSwitchInst i)
        {
            remove_types = (new Type[] {
                IntType.v()
            });
            add_types = null;
        }

        public void caseEnterMonitorInst(EnterMonitorInst i)
        {
            remove_types = (new Type[] {
                RefType.v("java.lang.Object")
            });
            add_types = null;
        }

        public void caseExitMonitorInst(ExitMonitorInst i)
        {
            remove_types = (new Type[] {
                RefType.v("java.lang.Object")
            });
            add_types = null;
        }

        public boolean shouldThrow;
        public Map bafToJLocals;
        public Type remove_types[];
        public Type add_types[];
        final StackTypeHeightCalculator this$0;

        protected StackEffectSwitch()
        {
            this.this$0 = StackTypeHeightCalculator.this;
            super();
            shouldThrow = true;
            bafToJLocals = null;
            remove_types = null;
            add_types = null;
        }
    }


    public StackTypeHeightCalculator()
    {
    }

    public static Map calculateStackHeights(Body b, Map b2JLocs)
    {
        sw.bafToJLocals = b2JLocs;
        return calculateStackHeights(b, true);
    }

    public static Map calculateStackHeights(Body b)
    {
        sw.bafToJLocals = null;
        return calculateStackHeights(b, false);
    }

    public static Map calculateStackHeights(Body b, boolean jimpleLocals)
    {
        if(!(b instanceof BafBody))
            throw new RuntimeException("Expecting Baf Body");
        Map results = new HashMap();
        bug = new BriefUnitGraph(b);
        List heads = bug.getHeads();
label0:
        for(int i = 0; i < heads.size(); i++)
        {
            Unit h = (Unit)heads.get(i);
            RefType handlerExc = isHandlerUnit(b.getTraps(), h);
            Stack stack = (Stack)results.get(h);
            if(stack != null)
            {
                if(stack.size() != (handlerExc == null ? 0 : 1))
                    throw new RuntimeException("Problem with stack height - head expects ZERO or one if handler");
                continue;
            }
            List worklist = new ArrayList();
            stack = new Stack();
            if(handlerExc != null)
                stack.push(handlerExc);
            results.put(h, stack);
            worklist.add(h);
            do
            {
                if(worklist.isEmpty())
                    continue label0;
                Inst inst = (Inst)worklist.remove(0);
                inst.apply(sw);
                stack = updateStack(sw, (Stack)results.get(inst));
                Iterator lit = bug.getSuccsOf(inst).iterator();
                while(lit.hasNext()) 
                {
                    Unit next = (Unit)lit.next();
                    Stack nxtStck = (Stack)results.get(next);
                    if(nxtStck != null)
                    {
                        if(nxtStck.size() != stack.size())
                        {
                            printStack(b.getUnits(), results, false);
                            throw new RuntimeException((new StringBuilder()).append("Problem with stack height at: ").append(next).append("\n\rHas Stack ").append(nxtStck).append(" but is expecting ").append(stack).toString());
                        }
                    } else
                    {
                        results.put(next, stack);
                        worklist.add(next);
                    }
                }
            } while(true);
        }

        return results;
    }

    public static Stack updateStack(Unit u, Stack st)
    {
        u.apply(sw);
        return updateStack(sw, st);
    }

    public static Stack updateStack(StackEffectSwitch sw, Stack st)
    {
        Stack clone = (Stack)st.clone();
        if(sw.remove_types != null)
        {
            if(sw.remove_types.length > clone.size())
            {
                String exc = "Expecting values on stack: ";
                Type atype1[] = sw.remove_types;
                int k = atype1.length;
                for(int i1 = 0; i1 < k; i1++)
                {
                    Type element = atype1[i1];
                    String type = element.toString();
                    if(type.trim().length() == 0)
                        type = (element instanceof RefLikeType) ? "L" : "U";
                    exc = (new StringBuilder()).append(exc).append(type).append("  ").toString();
                }

                exc = (new StringBuilder()).append(exc).append("\n\tbut only found: ").toString();
                for(int i = 0; i < clone.size(); i++)
                {
                    String type = ((Type)clone.get(i)).toString();
                    if(type.trim().length() == 0)
                        type = (clone.get(i) instanceof RefLikeType) ? "L" : "U";
                    exc = (new StringBuilder()).append(exc).append(type).append("  ").toString();
                }

                if(sw.shouldThrow)
                    throw new RuntimeException(exc);
                logger.debug((new StringBuilder()).append("").append(exc).toString());
            }
            for(int i = sw.remove_types.length - 1; i >= 0; i--)
                try
                {
                    Type t = (Type)clone.pop();
                    if(checkTypes(t, sw.remove_types[i]));
                }
                catch(Exception exc)
                {
                    return null;
                }

        }
        if(sw.add_types != null)
        {
            Type atype[] = sw.add_types;
            int j = atype.length;
            for(int l = 0; l < j; l++)
            {
                Type element = atype[l];
                clone.push(element);
            }

        }
        return clone;
    }

    private static boolean checkTypes(Type t1, Type t2)
    {
        if(t1 == t2 || (t1 instanceof RefLikeType) && (t2 instanceof RefLikeType))
            return true;
        if((t1 instanceof IntegerType) && (t2 instanceof IntegerType) || (t1 instanceof LongType) && (t2 instanceof LongType))
            return true;
        if((t1 instanceof DoubleType) && (t2 instanceof DoubleType))
            return true;
        return (t1 instanceof FloatType) && (t2 instanceof FloatType);
    }

    public static void printStack(PatchingChain units, Map stacks, boolean before)
    {
        int count = 0;
        sw.shouldThrow = false;
        Map indexes = new HashMap();
        for(Iterator it = units.snapshotIterator(); it.hasNext(); indexes.put(it.next(), new Integer(count++)));
        String s;
        for(Iterator it = units.snapshotIterator(); it.hasNext(); System.out.println((new StringBuilder()).append(s).append("]").toString()))
        {
            s = "";
            Unit unit = (Unit)it.next();
            if(unit instanceof TargetArgInst)
            {
                Object t = ((TargetArgInst)unit).getTarget();
                s = ((Integer)indexes.get(t)).toString();
            } else
            if(unit instanceof TableSwitchInst)
            {
                TableSwitchInst tswi = (TableSwitchInst)unit;
                s = (new StringBuilder()).append(s).append("\r\tdefault: ").append(tswi.getDefaultTarget()).append("  ").append(indexes.get(tswi.getDefaultTarget())).toString();
                int index = 0;
                for(int x = tswi.getLowIndex(); x <= tswi.getHighIndex(); x++)
                    s = (new StringBuilder()).append(s).append("\r\t ").append(x).append(": ").append(tswi.getTarget(index)).append("  ").append(indexes.get(tswi.getTarget(index++))).toString();

            }
            try
            {
                s = (new StringBuilder()).append(indexes.get(unit)).append(" ").append(unit).append("  ").append(s).append("   [").toString();
            }
            catch(Exception e)
            {
                logger.debug("Error in StackTypeHeightCalculator trying to find index of unit");
            }
            Stack stack = (Stack)stacks.get(unit);
            if(stack != null)
            {
                if(!before)
                {
                    unit.apply(sw);
                    stack = updateStack(sw, stack);
                    if(stack == null)
                    {
                        Debugger.printUnits(units, " StackTypeHeightCalc failed");
                        sw.shouldThrow = true;
                        return;
                    }
                }
                for(int i = 0; i < stack.size(); i++)
                    s = (new StringBuilder()).append(s).append(printType((Type)stack.get(i))).toString();

            } else
            {
                s = (new StringBuilder()).append(s).append("***missing***").toString();
            }
        }

        sw.shouldThrow = true;
    }

    private static String printType(Type t)
    {
        if(t instanceof IntegerType)
            return "I";
        if(t instanceof FloatType)
            return "F";
        if(t instanceof DoubleType)
            return "D";
        if(t instanceof LongType)
            return "J";
        if(t instanceof RefLikeType)
            return (new StringBuilder()).append("L").append(t.toString()).toString();
        else
            return (new StringBuilder()).append("U(").append(t.getClass().toString()).append(")").toString();
    }

    private static RefType isHandlerUnit(Chain traps, Unit h)
    {
        for(Iterator it = traps.iterator(); it.hasNext();)
        {
            Trap t = (Trap)it.next();
            if(t.getHandlerUnit() == h)
                return t.getException().getType();
        }

        return null;
    }

    public static Stack getAfterStack(Body b, Unit u)
    {
        Stack stack = (Stack)calculateStackHeights(b).get(u);
        u.apply(sw);
        return updateStack(sw, stack);
    }

    public static Stack getAfterStack(Stack beforeStack, Unit u)
    {
        u.apply(sw);
        return updateStack(sw, beforeStack);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jbco/bafTransformations/StackTypeHeightCalculator);
    public static StackEffectSwitch sw = (new StackTypeHeightCalculator()). new StackEffectSwitch();
    public static BriefUnitGraph bug = null;

}
