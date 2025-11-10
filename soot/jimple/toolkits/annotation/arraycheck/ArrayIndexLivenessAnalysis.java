// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayIndexLivenessAnalysis.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JAddExpr;
import soot.jimple.internal.JSubExpr;
import soot.options.Options;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.scalar.BackwardFlowAnalysis;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.annotation.arraycheck:
//            IntContainer, Array2ndDimensionSymbol

class ArrayIndexLivenessAnalysis extends BackwardFlowAnalysis
{

    public ArrayIndexLivenessAnalysis(DirectedGraph dg, boolean takeFieldRef, boolean takeArrayRef, boolean takeCSE, boolean takeRectArray)
    {
        super(dg);
        fullSet = new HashSet();
        zero = new IntContainer(0);
        fieldin = takeFieldRef;
        arrayin = takeArrayRef;
        csin = takeCSE;
        rectarray = takeRectArray;
        if(Options.v().debug())
            logger.debug("Enter ArrayIndexLivenessAnalysis");
        eug = (ExceptionalUnitGraph)dg;
        retrieveAllArrayLocals(eug.getBody(), fullSet);
        genOfUnit = new HashMap(eug.size() * 2 + 1);
        absGenOfUnit = new HashMap(eug.size() * 2 + 1);
        killOfUnit = new HashMap(eug.size() * 2 + 1);
        conditionOfGen = new HashMap(eug.size() * 2 + 1);
        if(fieldin)
        {
            localToFieldRef = new HashMap();
            fieldToFieldRef = new HashMap();
            allFieldRefs = new HashSet();
        }
        if(arrayin)
        {
            localToArrayRef = new HashMap();
            allArrayRefs = new HashSet();
            killArrayRelated = new HashMap();
            killAllArrayRef = new HashMap();
            if(rectarray)
            {
                multiarraylocals = new HashSet();
                retrieveMultiArrayLocals(eug.getBody(), multiarraylocals);
            }
        }
        if(csin)
            localToExpr = new HashMap();
        getAllRelatedMaps(eug.getBody());
        getGenAndKillSet(eug.getBody(), absGenOfUnit, genOfUnit, killOfUnit, conditionOfGen);
        doAnalysis();
        if(Options.v().debug())
            logger.debug("Leave ArrayIndexLivenessAnalysis");
    }

    public HashMap getLocalToFieldRef()
    {
        return localToFieldRef;
    }

    public HashMap getFieldToFieldRef()
    {
        return fieldToFieldRef;
    }

    public HashSet getAllFieldRefs()
    {
        return allFieldRefs;
    }

    public HashMap getLocalToArrayRef()
    {
        return localToArrayRef;
    }

    public HashSet getAllArrayRefs()
    {
        return allArrayRefs;
    }

    public HashMap getLocalToExpr()
    {
        return localToExpr;
    }

    public HashSet getMultiArrayLocals()
    {
        return multiarraylocals;
    }

    private void getAllRelatedMaps(Body body)
    {
        for(Iterator unitIt = body.getUnits().iterator(); unitIt.hasNext();)
        {
            Stmt stmt = (Stmt)unitIt.next();
            if(csin && (stmt instanceof DefinitionStmt))
            {
                Value rhs = ((DefinitionStmt)stmt).getRightOp();
                if(rhs instanceof BinopExpr)
                {
                    Value op1 = ((BinopExpr)rhs).getOp1();
                    Value op2 = ((BinopExpr)rhs).getOp2();
                    if(rhs instanceof AddExpr)
                    {
                        if((op1 instanceof Local) && (op2 instanceof Local))
                        {
                            HashSet refs = (HashSet)localToExpr.get(op1);
                            if(refs == null)
                            {
                                refs = new HashSet();
                                localToExpr.put(op1, refs);
                            }
                            refs.add(rhs);
                            refs = (HashSet)localToExpr.get(op2);
                            if(refs == null)
                            {
                                refs = new HashSet();
                                localToExpr.put(op2, refs);
                            }
                            refs.add(rhs);
                        }
                    } else
                    if(rhs instanceof MulExpr)
                    {
                        HashSet refs = (HashSet)localToExpr.get(op1);
                        if(refs == null)
                        {
                            refs = new HashSet();
                            localToExpr.put(op1, refs);
                        }
                        refs.add(rhs);
                        refs = (HashSet)localToExpr.get(op2);
                        if(refs == null)
                        {
                            refs = new HashSet();
                            localToExpr.put(op2, refs);
                        }
                        refs.add(rhs);
                    } else
                    if((rhs instanceof SubExpr) && (op2 instanceof Local))
                    {
                        HashSet refs = (HashSet)localToExpr.get(op2);
                        if(refs == null)
                        {
                            refs = new HashSet();
                            localToExpr.put(op2, refs);
                        }
                        refs.add(rhs);
                        if(op1 instanceof Local)
                        {
                            refs = (HashSet)localToExpr.get(op1);
                            if(refs == null)
                            {
                                refs = new HashSet();
                                localToExpr.put(op1, refs);
                            }
                            refs.add(rhs);
                        }
                    }
                }
            }
            Iterator iterator = stmt.getUseAndDefBoxes().iterator();
            while(iterator.hasNext()) 
            {
                ValueBox vbox = (ValueBox)iterator.next();
                Value v = vbox.getValue();
                if(fieldin)
                {
                    if(v instanceof InstanceFieldRef)
                    {
                        Value base = ((InstanceFieldRef)v).getBase();
                        SootField field = ((InstanceFieldRef)v).getField();
                        HashSet baseset = (HashSet)localToFieldRef.get(base);
                        if(baseset == null)
                        {
                            baseset = new HashSet();
                            localToFieldRef.put(base, baseset);
                        }
                        baseset.add(v);
                        HashSet fieldset = (HashSet)fieldToFieldRef.get(field);
                        if(fieldset == null)
                        {
                            fieldset = new HashSet();
                            fieldToFieldRef.put(field, fieldset);
                        }
                        fieldset.add(v);
                    }
                    if(v instanceof FieldRef)
                        allFieldRefs.add(v);
                }
                if(!arrayin);
            }
        }

    }

    private void retrieveAllArrayLocals(Body body, Set container)
    {
        Iterator iterator = body.getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local local = (Local)iterator.next();
            Type type = local.getType();
            if((type instanceof IntType) || (type instanceof ArrayType))
                container.add(local);
        } while(true);
    }

    private void retrieveMultiArrayLocals(Body body, Set container)
    {
        Iterator iterator = body.getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local local = (Local)iterator.next();
            Type type = local.getType();
            if((type instanceof ArrayType) && ((ArrayType)type).numDimensions > 1)
                multiarraylocals.add(local);
        } while(true);
    }

    private void getGenAndKillSetForDefnStmt(DefinitionStmt asstmt, HashMap absgen, HashSet genset, HashSet absgenset, HashSet killset, HashSet condset)
    {
        Value lhs = asstmt.getLeftOp();
        Value rhs = asstmt.getRightOp();
        boolean killarrayrelated = false;
        boolean killallarrayref = false;
        if(fieldin)
        {
            if(lhs instanceof Local)
            {
                HashSet related = (HashSet)localToFieldRef.get(lhs);
                if(related != null)
                    killset.addAll(related);
            } else
            if(lhs instanceof StaticFieldRef)
            {
                killset.add(lhs);
                condset.add(lhs);
            } else
            if(lhs instanceof InstanceFieldRef)
            {
                SootField field = ((InstanceFieldRef)lhs).getField();
                HashSet related = (HashSet)fieldToFieldRef.get(field);
                if(related != null)
                    killset.addAll(related);
                condset.add(lhs);
            }
            if(asstmt.containsInvokeExpr())
                killset.addAll(allFieldRefs);
        }
        if(arrayin)
        {
            if(lhs instanceof Local)
                killarrayrelated = true;
            else
            if(lhs instanceof ArrayRef)
            {
                killallarrayref = true;
                condset.add(lhs);
            }
            if(asstmt.containsInvokeExpr())
                killallarrayref = true;
        }
        if(csin)
        {
            HashSet exprs = (HashSet)localToExpr.get(lhs);
            if(exprs != null)
                killset.addAll(exprs);
            if(rhs instanceof BinopExpr)
            {
                Value op1 = ((BinopExpr)rhs).getOp1();
                Value op2 = ((BinopExpr)rhs).getOp2();
                if(rhs instanceof AddExpr)
                {
                    if((op1 instanceof Local) && (op2 instanceof Local))
                        genset.add(rhs);
                } else
                if(rhs instanceof MulExpr)
                {
                    if((op1 instanceof Local) || (op2 instanceof Local))
                        genset.add(rhs);
                } else
                if((rhs instanceof SubExpr) && (op2 instanceof Local))
                    genset.add(rhs);
            }
        }
        if((lhs instanceof Local) && fullSet.contains(lhs))
        {
            killset.add(lhs);
            condset.add(lhs);
        } else
        if(lhs instanceof ArrayRef)
        {
            Value base = ((ArrayRef)lhs).getBase();
            Value index = ((ArrayRef)lhs).getIndex();
            absgenset.add(base);
            if(index instanceof Local)
                absgenset.add(index);
        }
        if(rhs instanceof Local)
        {
            if(fullSet.contains(rhs))
                genset.add(rhs);
        } else
        if(rhs instanceof FieldRef)
        {
            if(fieldin)
                genset.add(rhs);
        } else
        if(rhs instanceof ArrayRef)
        {
            Value base = ((ArrayRef)rhs).getBase();
            Value index = ((ArrayRef)rhs).getIndex();
            absgenset.add(base);
            if(index instanceof Local)
                absgenset.add(index);
            if(arrayin)
            {
                genset.add(rhs);
                if(rectarray)
                    genset.add(Array2ndDimensionSymbol.v(base));
            }
        } else
        if(rhs instanceof NewArrayExpr)
        {
            Value size = ((NewArrayExpr)rhs).getSize();
            if(size instanceof Local)
                genset.add(size);
        } else
        if(rhs instanceof NewMultiArrayExpr)
        {
            List sizes = ((NewMultiArrayExpr)rhs).getSizes();
            Iterator sizeIt = sizes.iterator();
            do
            {
                if(!sizeIt.hasNext())
                    break;
                Value size = (Value)sizeIt.next();
                if(size instanceof Local)
                    genset.add(size);
            } while(true);
        } else
        if(rhs instanceof LengthExpr)
        {
            Value op = ((LengthExpr)rhs).getOp();
            genset.add(op);
        } else
        if(rhs instanceof JAddExpr)
        {
            Value op1 = ((JAddExpr)rhs).getOp1();
            Value op2 = ((JAddExpr)rhs).getOp2();
            if((op1 instanceof IntConstant) && (op2 instanceof Local))
                genset.add(op2);
            else
            if((op2 instanceof IntConstant) && (op1 instanceof Local))
                genset.add(op1);
        } else
        if(rhs instanceof JSubExpr)
        {
            Value op1 = ((JSubExpr)rhs).getOp1();
            Value op2 = ((JSubExpr)rhs).getOp2();
            if((op1 instanceof Local) && (op2 instanceof IntConstant))
                genset.add(op1);
        }
        if(arrayin)
        {
            if(killarrayrelated)
                killArrayRelated.put(asstmt, lhs);
            if(killallarrayref)
                killAllArrayRef.put(asstmt, new Boolean(true));
        }
    }

    private void getGenAndKillSet(Body body, HashMap absgen, HashMap gen, HashMap kill, HashMap condition)
    {
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            Stmt stmt = (Stmt)u;
            HashSet genset = new HashSet();
            HashSet absgenset = new HashSet();
            HashSet killset = new HashSet();
            HashSet condset = new HashSet();
            if(stmt instanceof DefinitionStmt)
                getGenAndKillSetForDefnStmt((DefinitionStmt)stmt, absgen, genset, absgenset, killset, condset);
            else
            if(stmt instanceof IfStmt)
            {
                Value cmpcond = ((IfStmt)stmt).getCondition();
                if(cmpcond instanceof ConditionExpr)
                {
                    Value op1 = ((ConditionExpr)cmpcond).getOp1();
                    Value op2 = ((ConditionExpr)cmpcond).getOp2();
                    if(fullSet.contains(op1) && fullSet.contains(op2))
                    {
                        condset.add(op1);
                        condset.add(op2);
                        genset.add(op1);
                        genset.add(op2);
                    }
                }
            }
            if(genset.size() != 0)
                gen.put(stmt, genset);
            if(absgenset.size() != 0)
                absgen.put(stmt, absgenset);
            if(killset.size() != 0)
                kill.put(stmt, killset);
            if(condset.size() != 0)
                condition.put(stmt, condset);
        } while(true);
    }

    protected Object newInitialFlow()
    {
        return new HashSet();
    }

    protected Object entryInitialFlow()
    {
        return new HashSet();
    }

    protected void flowThrough(Object inValue, Object unit, Object outValue)
    {
        HashSet outset;
        HashSet absgenset;
label0:
        {
            HashSet inset = (HashSet)inValue;
            outset = (HashSet)outValue;
            Stmt stmt = (Stmt)unit;
            outset.clear();
            outset.addAll(inset);
            HashSet genset = (HashSet)genOfUnit.get(unit);
            absgenset = (HashSet)absGenOfUnit.get(unit);
            HashSet killset = (HashSet)killOfUnit.get(unit);
            HashSet condset = (HashSet)conditionOfGen.get(unit);
            if(killset != null)
                outset.removeAll(killset);
            if(arrayin)
            {
                Boolean killall = (Boolean)killAllArrayRef.get(stmt);
                if(killall != null && killall.booleanValue())
                {
                    List keylist = new ArrayList(outset);
                    Iterator keyIt = keylist.iterator();
                    do
                    {
                        if(!keyIt.hasNext())
                            break;
                        Object key = keyIt.next();
                        if(key instanceof ArrayRef)
                            outset.remove(key);
                    } while(true);
                } else
                {
                    Object local = killArrayRelated.get(stmt);
                    if(local != null)
                    {
                        List keylist = new ArrayList(outset);
                        Iterator keyIt = keylist.iterator();
                        do
                        {
                            if(!keyIt.hasNext())
                                break;
                            Object key = keyIt.next();
                            if(key instanceof ArrayRef)
                            {
                                Value base = ((ArrayRef)key).getBase();
                                Value index = ((ArrayRef)key).getIndex();
                                if(base.equals(local) || index.equals(local))
                                    outset.remove(key);
                            }
                            if(rectarray && (key instanceof Array2ndDimensionSymbol))
                            {
                                Object base = ((Array2ndDimensionSymbol)key).getVar();
                                if(base.equals(local))
                                    outset.remove(key);
                            }
                        } while(true);
                    }
                }
            }
            if(genset == null)
                break label0;
            if(condset == null || condset.size() == 0)
            {
                outset.addAll(genset);
                break label0;
            }
            Iterator condIt = condset.iterator();
            do
                if(!condIt.hasNext())
                    break label0;
            while(!inset.contains(condIt.next()));
            outset.addAll(genset);
        }
        if(absgenset != null)
            outset.addAll(absgenset);
    }

    protected void merge(Object in1, Object in2, Object out)
    {
        HashSet inset1 = (HashSet)in1;
        HashSet inset2 = (HashSet)in2;
        HashSet outset = (HashSet)out;
        HashSet src = inset1;
        if(outset == inset1)
            src = inset2;
        else
        if(outset == inset2)
        {
            src = inset1;
        } else
        {
            outset.clear();
            outset.addAll(inset2);
        }
        outset.addAll(src);
    }

    protected void copy(Object source, Object dest)
    {
        if(source == dest)
        {
            return;
        } else
        {
            HashSet sourceSet = (HashSet)source;
            HashSet destSet = (HashSet)dest;
            destSet.clear();
            destSet.addAll(sourceSet);
            return;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/arraycheck/ArrayIndexLivenessAnalysis);
    HashSet fullSet;
    ExceptionalUnitGraph eug;
    HashMap genOfUnit;
    HashMap absGenOfUnit;
    HashMap killOfUnit;
    HashMap conditionOfGen;
    HashMap killArrayRelated;
    HashMap killAllArrayRef;
    IntContainer zero;
    private final boolean fieldin;
    HashMap localToFieldRef;
    HashMap fieldToFieldRef;
    HashSet allFieldRefs;
    private final boolean arrayin;
    HashMap localToArrayRef;
    HashSet allArrayRefs;
    private final boolean csin;
    HashMap localToExpr;
    private final boolean rectarray;
    HashSet multiarraylocals;

}
