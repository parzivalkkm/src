// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OpStackCalculator.java

package soot.baf.toolkits.base;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.baf.*;
import soot.baf.internal.AbstractOpTypeInst;
import soot.baf.internal.BPopInst;
import soot.jimple.Constant;
import soot.toolkits.graph.BriefUnitGraph;
import soot.util.Chain;

public class OpStackCalculator
{
    private static class StackEffectSwitch
        implements InstSwitch
    {

        private static RefLikeType arrayRefType()
        {
            return RefType.v();
        }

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
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseArrayWriteInst(ArrayWriteInst i)
        {
            remove_types = (new Type[] {
                arrayRefType(), IntType.v(), i.getOpType()
            });
            add_types = null;
        }

        public void caseArrayReadInst(ArrayReadInst i)
        {
            remove_types = (new Type[] {
                arrayRefType(), IntType.v()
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

        private void staticinvoke(MethodArgInst i)
        {
            SootMethod m = i.getMethod();
            int len = m.getParameterCount();
            remove_types = new Type[len];
            System.arraycopy(((Object) (m.getParameterTypes().toArray())), 0, remove_types, 0, len);
            Type retTy = m.getReturnType();
            add_types = (retTy instanceof VoidType) ? null : (new Type[] {
                retTy
            });
        }

        private void instanceinvoke(MethodArgInst i)
        {
            SootMethod m = i.getMethod();
            int len = m.getParameterCount();
            remove_types = new Type[len + 1];
            remove_types[0] = RefType.v("java.lang.Object");
            System.arraycopy(((Object) (m.getParameterTypes().toArray())), 0, remove_types, 1, len);
            Type retTy = m.getReturnType();
            add_types = (retTy instanceof VoidType) ? null : (new Type[] {
                retTy
            });
        }

        public void caseDynamicInvokeInst(DynamicInvokeInst i)
        {
            staticinvoke(i);
        }

        public void caseStaticInvokeInst(StaticInvokeInst i)
        {
            staticinvoke(i);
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
                arrayRefType()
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
                i.getOpType(), IntType.v()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseShrInst(ShrInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), IntType.v()
            });
            add_types = (new Type[] {
                i.getOpType()
            });
        }

        public void caseUshrInst(UshrInst i)
        {
            remove_types = (new Type[] {
                i.getOpType(), IntType.v()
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
                arrayRefType()
            });
        }

        public void caseNewMultiArrayInst(NewMultiArrayInst i)
        {
            int size = i.getDimensionCount();
            remove_types = new Type[size];
            Arrays.fill(remove_types, 0, size, IntType.v());
            add_types = (new Type[] {
                arrayRefType()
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
        public Type remove_types[];
        public Type add_types[];

        private StackEffectSwitch()
        {
            shouldThrow = true;
            remove_types = null;
            add_types = null;
        }

    }


    public static Map calculateStacks(BafBody b)
    {
        Map results;
label0:
        {
            results = new IdentityHashMap();
            StackEffectSwitch sw = new StackEffectSwitch();
            BriefUnitGraph bug = new BriefUnitGraph(b);
            RefType handlerExc;
            Stack stack;
label1:
            do
            {
                for(Iterator iterator = bug.getHeads().iterator(); iterator.hasNext();)
                {
                    Unit h = (Unit)iterator.next();
                    handlerExc = isHandlerUnit(b.getTraps(), h);
                    stack = (Stack)results.get(h);
                    if(stack != null)
                        continue label1;
                    stack = new Stack();
                    if(handlerExc != null)
                        stack.push(handlerExc);
                    results.put(h, stack);
                    List worklist = new ArrayList();
                    worklist.add(h);
                    while(!worklist.isEmpty()) 
                    {
                        Inst inst = (Inst)worklist.remove(0);
                        inst.apply(sw);
                        stack = updateStack(sw, (Stack)results.get(inst));
                        Iterator iterator1 = bug.getSuccsOf(inst).iterator();
                        while(iterator1.hasNext()) 
                        {
                            Unit next = (Unit)iterator1.next();
                            Stack nxtStck = (Stack)results.get(next);
                            if(nxtStck != null)
                            {
                                if(nxtStck.size() != stack.size())
                                {
                                    printStack(sw, b.getUnits(), results);
                                    throw new RuntimeException((new StringBuilder()).append("Problem with stack height at: ").append(next).append("\n\rHas Stack ").append(nxtStck).append(" but is expecting ").append(stack).toString());
                                }
                            } else
                            {
                                results.put(next, stack);
                                worklist.add(next);
                            }
                        }
                    }
                }

                break label0;
            } while(stack.size() == (handlerExc == null ? 0 : 1));
            throw new RuntimeException("Problem with stack height - head expects 0 (or 1 if exception handler)");
        }
        return results;
    }

    private static Stack updateStack(StackEffectSwitch sw, Stack st)
    {
        Stack clone = (Stack)st.clone();
        Type remove_types[] = sw.remove_types;
        if(remove_types != null)
        {
            if(remove_types.length > clone.size())
            {
                StringBuilder exc = new StringBuilder();
                exc.append("Expecting values on stack: ");
                Type atype1[] = remove_types;
                int k = atype1.length;
                for(int i1 = 0; i1 < k; i1++)
                {
                    Type element = atype1[i1];
                    String type = element.toString();
                    if(type.trim().isEmpty())
                        type = (element instanceof RefLikeType) ? "L" : "U";
                    exc.append(type).append("  ");
                }

                exc.append("\n\tbut only found: ");
                String type;
                for(Iterator iterator = clone.iterator(); iterator.hasNext(); exc.append(type).append("  "))
                {
                    Type element = (Type)iterator.next();
                    type = element.toString();
                    if(type.trim().isEmpty())
                        type = (element instanceof RefLikeType) ? "L" : "U";
                }

                if(sw.shouldThrow)
                    throw new RuntimeException(exc.toString());
                logger.debug(exc.toString());
            }
            for(int i = remove_types.length - 1; i >= 0; i--)
                try
                {
                    Type t = (Type)clone.pop();
                    if(!$assertionsDisabled && !typesAreCompatible(t, remove_types[i]))
                        throw new AssertionError();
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

    private static boolean typesAreCompatible(Type t1, Type t2)
    {
        if(t1 == t2 || (t1 instanceof RefLikeType) && (t2 instanceof RefLikeType))
            return true;
        if((t1 instanceof IntegerType) && (t2 instanceof IntegerType) || (t1 instanceof LongType) && (t2 instanceof LongType))
            return true;
        if((t1 instanceof DoubleType) && (t2 instanceof DoubleType))
            return true;
        return (t1 instanceof FloatType) && (t2 instanceof FloatType);
    }

    private static RefType isHandlerUnit(Chain traps, Unit h)
    {
        for(Iterator iterator = traps.iterator(); iterator.hasNext();)
        {
            Trap t = (Trap)iterator.next();
            if(t.getHandlerUnit() == h)
                return t.getException().getType();
        }

        return null;
    }

    private static void printStack(StackEffectSwitch sw, PatchingChain units, Map stacks)
    {
        Map indexes;
        Iterator it;
        sw.shouldThrow = false;
        indexes = new HashMap();
        int count = 0;
        for(Iterator it = units.snapshotIterator(); it.hasNext(); indexes.put(it.next(), Integer.valueOf(count++)));
        it = units.snapshotIterator();
_L5:
        Unit unit;
        StringBuilder s;
        Stack stack;
        if(!it.hasNext())
            break MISSING_BLOCK_LABEL_452;
        unit = (Unit)it.next();
        s = new StringBuilder();
        try
        {
            s.append(indexes.get(unit)).append(' ').append(unit).append("  ");
        }
        catch(Exception e)
        {
            logger.debug("Error in OpStackCalculator trying to find index of unit");
        }
        if(unit instanceof TargetArgInst)
            s.append(indexes.get(((TargetArgInst)unit).getTarget()));
        else
        if(unit instanceof TableSwitchInst)
        {
            TableSwitchInst tswi = (TableSwitchInst)unit;
            s.append("\r\tdefault: ").append(tswi.getDefaultTarget());
            s.append("  ").append(indexes.get(tswi.getDefaultTarget()));
            int index = 0;
            int x = tswi.getLowIndex();
            for(int e = tswi.getHighIndex(); x <= e; x++)
            {
                s.append("\r\t ").append(x).append(": ").append(tswi.getTarget(index));
                s.append("  ").append(indexes.get(tswi.getTarget(index++)));
            }

        }
        s.append("   [");
        stack = (Stack)stacks.get(unit);
        if(stack == null) goto _L2; else goto _L1
_L1:
        unit.apply(sw);
        stack = updateStack(sw, stack);
        if(stack != null) goto _L4; else goto _L3
_L3:
        printUnits(units, " StackTypeHeightCalc failed");
        sw.shouldThrow = true;
        return;
_L4:
        int i = 0;
        for(int e = stack.size(); i < e; i++)
            s.append(printType((Type)stack.get(i)));

        break MISSING_BLOCK_LABEL_433;
_L2:
        s.append("***missing***");
        s.append(']');
        System.out.println(s);
          goto _L5
        sw.shouldThrow = true;
        break MISSING_BLOCK_LABEL_470;
        Exception exception;
        exception;
        sw.shouldThrow = true;
        throw exception;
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

    private static void printUnits(PatchingChain u, String msg)
    {
        System.out.println((new StringBuilder()).append("\r\r***********  ").append(msg).toString());
        HashMap numbers = new HashMap();
        int i = 0;
        for(Iterator it = u.snapshotIterator(); it.hasNext(); numbers.put(it.next(), Integer.valueOf(i++)));
        for(Iterator udit = u.snapshotIterator(); udit.hasNext();)
        {
            Unit unit = (Unit)udit.next();
            Integer numb = (Integer)numbers.get(unit);
            if(unit instanceof TargetArgInst)
            {
                TargetArgInst ti = (TargetArgInst)unit;
                if(ti.getTarget() == null)
                    System.out.println((new StringBuilder()).append(unit).append(" null null null null null null null null null").toString());
                else
                    System.out.println((new StringBuilder()).append(numb).append(" ").append(unit).append("   #").append(numbers.get(ti.getTarget())).toString());
            } else
            if(unit instanceof TableSwitchInst)
            {
                TableSwitchInst tswi = (TableSwitchInst)unit;
                System.out.println((new StringBuilder()).append(numb).append(" SWITCH:").toString());
                System.out.println((new StringBuilder()).append("\tdefault: ").append(tswi.getDefaultTarget()).append("  ").append(numbers.get(tswi.getDefaultTarget())).toString());
                int idx = 0;
                int x = tswi.getLowIndex();
                int e = tswi.getHighIndex();
                while(x <= e) 
                {
                    System.out.println((new StringBuilder()).append("\t ").append(x).append(": ").append(tswi.getTarget(idx)).append("  ").append(numbers.get(tswi.getTarget(idx++))).toString());
                    x++;
                }
            } else
            {
                System.out.println((new StringBuilder()).append(numb).append(" ").append(unit).toString());
            }
        }

    }

    private OpStackCalculator()
    {
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/baf/toolkits/base/OpStackCalculator);
    static final boolean $assertionsDisabled = !soot/baf/toolkits/base/OpStackCalculator.desiredAssertionStatus();

}
