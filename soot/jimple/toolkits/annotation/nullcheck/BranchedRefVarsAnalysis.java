// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BranchedRefVarsAnalysis.java

package soot.jimple.toolkits.annotation.nullcheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.annotation.nullcheck:
//            RefIntPair

/**
 * @deprecated Class BranchedRefVarsAnalysis is deprecated
 */

public class BranchedRefVarsAnalysis extends ForwardBranchedFlowAnalysis
{

    /**
     * @deprecated Method BranchedRefVarsAnalysis is deprecated
     */

    public BranchedRefVarsAnalysis(UnitGraph g)
    {
        super(g);
        tempFlowSet = null;
        initRefTypeLists();
        int len = refTypeValues.size();
        RefIntPair universeArray[] = new RefIntPair[2 * len];
        for(int i = 0; i < len; i++)
        {
            int j = i * 2;
            EquivalentValue r = (EquivalentValue)refTypeValues.get(i);
            universeArray[j] = getKRefIntPair(r, 1);
            universeArray[j + 1] = getKRefIntPair(r, 2);
        }

        ArrayPackedSet temp = new ArrayPackedSet(new ArrayFlowUniverse(universeArray));
        emptySet = temp;
        fullSet = temp.clone();
        temp.complement(fullSet);
        tempFlowSet = newInitialFlow();
        int cap = graph.size() * 2 + 1;
        unitToGenerateSet = new HashMap(cap, 0.7F);
        unitToPreserveSet = new HashMap(cap, 0.7F);
        unitToAnalyzedChecksSet = new HashMap(cap, 0.7F);
        unitToArrayRefChecksSet = new HashMap(cap, 0.7F);
        unitToInstanceFieldRefChecksSet = new HashMap(cap, 0.7F);
        unitToInstanceInvokeExprChecksSet = new HashMap(cap, 0.7F);
        unitToLengthExprChecksSet = new HashMap(cap, 0.7F);
        initUnitSets();
        doAnalysis();
    }

    public EquivalentValue getEquivalentValue(Value v)
    {
        if(valueToEquivValue.containsKey(v))
        {
            return (EquivalentValue)valueToEquivValue.get(v);
        } else
        {
            EquivalentValue ev = new EquivalentValue(v);
            valueToEquivValue.put(v, ev);
            return ev;
        }
    }

    public RefIntPair getKRefIntPair(EquivalentValue r, int v)
    {
        HashMap pairsMap;
        switch(v)
        {
        case 2: // '\002'
            pairsMap = kRefNonNullPairs;
            break;

        case 1: // '\001'
            pairsMap = kRefNullPairs;
            break;

        case 99: // 'c'
            pairsMap = kRefTopPairs;
            break;

        case 0: // '\0'
            pairsMap = kRefBotttomPairs;
            break;

        default:
            throw new RuntimeException((new StringBuilder()).append("invalid constant (").append(v).append(")").toString());
        }
        if(pairsMap.containsKey(r))
        {
            return (RefIntPair)pairsMap.get(r);
        } else
        {
            RefIntPair pair = new RefIntPair(r, v, this);
            pairsMap.put(r, pair);
            return pair;
        }
    }

    private static boolean isAlwaysNull(Value r)
    {
        return (r instanceof NullConstant) || (r.getType() instanceof NullType);
    }

    private static boolean isAlwaysTop(Value r)
    {
        return (r instanceof InstanceFieldRef) || (r instanceof StaticFieldRef);
    }

    private static boolean isAlwaysNonNull(Value ro)
    {
        return (ro instanceof NewExpr) || (ro instanceof NewArrayExpr) || (ro instanceof NewMultiArrayExpr) || (ro instanceof ThisRef) || (ro instanceof CaughtExceptionRef) || (ro instanceof StringConstant);
    }

    private static boolean isAnalyzedRef(Value r)
    {
        if(isAlwaysNull(r) || isAlwaysTop(r))
            return false;
        if((r instanceof Local) || (r instanceof InstanceFieldRef) || (r instanceof StaticFieldRef))
        {
            Type rType = r.getType();
            return (rType instanceof RefType) || (rType instanceof ArrayType);
        } else
        {
            return false;
        }
    }

    protected final int refInfo(EquivalentValue r, FlowSet fs)
    {
        boolean isNull = fs.contains(getKRefIntPair(r, 1));
        boolean isNonNull = fs.contains(getKRefIntPair(r, 2));
        if(isNull && isNonNull)
            return 99;
        if(isNull)
            return 1;
        return !isNonNull ? 0 : 2;
    }

    private int refInfo(Value r, FlowSet fs)
    {
        return refInfo(getEquivalentValue(r), fs);
    }

    public final int anyRefInfo(Value r, FlowSet f)
    {
        if(isAlwaysNull(r))
            return 1;
        if(isAlwaysTop(r))
            return 99;
        if(isAlwaysNonNull(r))
            return 2;
        else
            return refInfo(r, f);
    }

    private void uAddTopToFlowSet(EquivalentValue r, FlowSet genFS, FlowSet preFS)
    {
        RefIntPair nullPair = getKRefIntPair(r, 1);
        RefIntPair nullNonPair = getKRefIntPair(r, 2);
        if(genFS != preFS)
        {
            preFS.remove(nullPair, preFS);
            preFS.remove(nullNonPair, preFS);
        }
        genFS.add(nullPair, genFS);
        genFS.add(nullNonPair, genFS);
    }

    private void uAddTopToFlowSet(Value r, FlowSet genFS, FlowSet preFS)
    {
        uAddTopToFlowSet(getEquivalentValue(r), genFS, preFS);
    }

    private void uAddTopToFlowSet(Value r, FlowSet fs)
    {
        uAddTopToFlowSet(getEquivalentValue(r), fs, fs);
    }

    private void uAddTopToFlowSet(EquivalentValue r, FlowSet fs)
    {
        uAddTopToFlowSet(r, fs, fs);
    }

    private void uAddInfoToFlowSet(EquivalentValue r, int v, FlowSet genFS, FlowSet preFS)
    {
        int kill;
        switch(v)
        {
        case 1: // '\001'
            kill = 2;
            break;

        case 2: // '\002'
            kill = 1;
            break;

        default:
            throw new RuntimeException("invalid info");
        }
        if(genFS != preFS)
            preFS.remove(getKRefIntPair(r, kill), preFS);
        genFS.remove(getKRefIntPair(r, kill), genFS);
        genFS.add(getKRefIntPair(r, v), genFS);
    }

    private void uAddInfoToFlowSet(Value r, int v, FlowSet genF, FlowSet preF)
    {
        uAddInfoToFlowSet(getEquivalentValue(r), v, genF, preF);
    }

    private void uAddInfoToFlowSet(Value r, int v, FlowSet fs)
    {
        uAddInfoToFlowSet(getEquivalentValue(r), v, fs, fs);
    }

    private void uAddInfoToFlowSet(EquivalentValue r, int v, FlowSet fs)
    {
        uAddInfoToFlowSet(r, v, fs, fs);
    }

    private void uListAddTopToFlowSet(List refs, FlowSet genFS, FlowSet preFS)
    {
        EquivalentValue ev;
        for(Iterator iterator = refs.iterator(); iterator.hasNext(); uAddTopToFlowSet(ev, genFS, preFS))
            ev = (EquivalentValue)iterator.next();

    }

    private void initRefTypeLists()
    {
        Iterator iterator = ((UnitGraph)graph).getBody().getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local l = (Local)iterator.next();
            Type type = l.getType();
            if((type instanceof RefType) || (type instanceof ArrayType))
                refTypeLocals.add(getEquivalentValue(l));
        } while(true);
        refTypeValues.addAll(refTypeLocals);
        refTypeValues.addAll(refTypeInstFields);
        refTypeValues.addAll(refTypeStaticFields);
    }

    private void initRefTypeLists(ValueBox box)
    {
        Value val = box.getValue();
        if(val instanceof InstanceFieldRef)
        {
            InstanceFieldRef ir = (InstanceFieldRef)val;
            Type opType = ir.getType();
            if((opType instanceof RefType) || (opType instanceof ArrayType))
            {
                EquivalentValue eir = getEquivalentValue(ir);
                if(!refTypeInstFields.contains(eir))
                {
                    refTypeInstFields.add(eir);
                    EquivalentValue eirbase = getEquivalentValue(ir.getBase());
                    if(!refTypeInstFieldBases.contains(eirbase))
                        refTypeInstFieldBases.add(eirbase);
                }
            }
        } else
        if(val instanceof StaticFieldRef)
        {
            StaticFieldRef sr = (StaticFieldRef)val;
            Type opType = sr.getType();
            if((opType instanceof RefType) || (opType instanceof ArrayType))
            {
                EquivalentValue esr = getEquivalentValue(sr);
                if(!refTypeStaticFields.contains(esr))
                    refTypeStaticFields.add(esr);
            }
        }
    }

    private void initUnitSets()
    {
        Unit s;
        HashSet lengthExprChecksSet;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); unitToLengthExprChecksSet.put(s, lengthExprChecksSet))
        {
            s = (Unit)iterator.next();
            FlowSet genSet = emptySet.clone();
            FlowSet preSet = fullSet.clone();
            if(((Stmt)s).containsInvokeExpr())
            {
                uListAddTopToFlowSet(refTypeInstFields, genSet, preSet);
                uListAddTopToFlowSet(refTypeStaticFields, genSet, preSet);
            }
            DefinitionStmt as = s.getDefBoxes().iterator();
            do
            {
                if(!as.hasNext())
                    break;
                ValueBox box = (ValueBox)as.next();
                Value val = box.getValue();
                if(isAnalyzedRef(val))
                    uAddTopToFlowSet(val, genSet, preSet);
            } while(true);
            if(s instanceof DefinitionStmt)
            {
                as = (DefinitionStmt)s;
                Value ro = as.getRightOp();
                if(ro instanceof CastExpr)
                    ro = ((CastExpr)ro).getOp();
                Value lo = as.getLeftOp();
                if(isAnalyzedRef(lo))
                    if(isAlwaysNonNull(ro))
                        uAddInfoToFlowSet(lo, 2, genSet, preSet);
                    else
                    if(isAlwaysNull(ro))
                        uAddInfoToFlowSet(lo, 1, genSet, preSet);
                    else
                    if(isAlwaysTop(ro))
                        uAddTopToFlowSet(lo, genSet, preSet);
            }
            HashSet analyzedChecksSet = new HashSet(5, 0.7F);
            HashSet arrayRefChecksSet = new HashSet(5, 0.7F);
            HashSet instanceFieldRefChecksSet = new HashSet(5, 0.7F);
            HashSet instanceInvokeExprChecksSet = new HashSet(5, 0.7F);
            lengthExprChecksSet = new HashSet(5, 0.7F);
            Iterator iterator1 = s.getUseBoxes().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                ValueBox next = (ValueBox)iterator1.next();
                Value base = null;
                Value boxValue = next.getValue();
                if(boxValue instanceof InstanceFieldRef)
                {
                    base = ((InstanceFieldRef)boxValue).getBase();
                    instanceFieldRefChecksSet.add(base);
                } else
                if(boxValue instanceof ArrayRef)
                {
                    base = ((ArrayRef)boxValue).getBase();
                    arrayRefChecksSet.add(base);
                } else
                if(boxValue instanceof InstanceInvokeExpr)
                {
                    base = ((InstanceInvokeExpr)boxValue).getBase();
                    instanceInvokeExprChecksSet.add(base);
                } else
                if(boxValue instanceof LengthExpr)
                {
                    base = ((LengthExpr)boxValue).getOp();
                    lengthExprChecksSet.add(base);
                } else
                if(s instanceof ThrowStmt)
                    base = ((ThrowStmt)s).getOp();
                else
                if(s instanceof MonitorStmt)
                    base = ((MonitorStmt)s).getOp();
                if(base != null && isAnalyzedRef(base))
                {
                    uAddInfoToFlowSet(base, 2, genSet, preSet);
                    analyzedChecksSet.add(base);
                }
            } while(true);
            iterator1 = s.getDefBoxes().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                ValueBox name = (ValueBox)iterator1.next();
                Value base = null;
                Value boxValue = name.getValue();
                if(boxValue instanceof InstanceFieldRef)
                {
                    base = ((InstanceFieldRef)boxValue).getBase();
                    instanceFieldRefChecksSet.add(base);
                } else
                if(boxValue instanceof ArrayRef)
                {
                    base = ((ArrayRef)boxValue).getBase();
                    arrayRefChecksSet.add(base);
                } else
                if(boxValue instanceof InstanceInvokeExpr)
                {
                    base = ((InstanceInvokeExpr)boxValue).getBase();
                    instanceInvokeExprChecksSet.add(base);
                } else
                if(boxValue instanceof LengthExpr)
                {
                    base = ((LengthExpr)boxValue).getOp();
                    lengthExprChecksSet.add(base);
                } else
                if(s instanceof ThrowStmt)
                    base = ((ThrowStmt)s).getOp();
                else
                if(s instanceof MonitorStmt)
                    base = ((MonitorStmt)s).getOp();
                if(base != null && isAnalyzedRef(base))
                {
                    uAddInfoToFlowSet(base, 2, genSet, preSet);
                    analyzedChecksSet.add(base);
                }
            } while(true);
            unitToGenerateSet.put(s, genSet);
            unitToPreserveSet.put(s, preSet);
            unitToAnalyzedChecksSet.put(s, analyzedChecksSet);
            unitToArrayRefChecksSet.put(s, arrayRefChecksSet);
            unitToInstanceFieldRefChecksSet.put(s, instanceFieldRefChecksSet);
            unitToInstanceInvokeExprChecksSet.put(s, instanceInvokeExprChecksSet);
        }

    }

    protected void flowThrough(FlowSet in, Unit stmt, List outFall, List outBranch)
    {
        FlowSet out = tempFlowSet;
        FlowSet pre = (FlowSet)unitToPreserveSet.get(stmt);
        FlowSet gen = (FlowSet)unitToGenerateSet.get(stmt);
        in.intersection(pre, out);
        out.union(gen, out);
        if(stmt instanceof AssignStmt)
        {
            AssignStmt as = (AssignStmt)stmt;
            Value rightOp = as.getRightOp();
            if(rightOp instanceof CastExpr)
                rightOp = ((CastExpr)rightOp).getOp();
            Value leftOp = as.getLeftOp();
            if(isAnalyzedRef(leftOp) && isAnalyzedRef(rightOp))
            {
                int roInfo = refInfo(rightOp, in);
                if(roInfo == 99)
                    uAddTopToFlowSet(leftOp, out);
                else
                if(roInfo != 0)
                    uAddInfoToFlowSet(leftOp, roInfo, out);
            }
        }
        FlowSet fs;
        for(Iterator iterator = outBranch.iterator(); iterator.hasNext(); copy(out, fs))
            fs = (FlowSet)iterator.next();

        FlowSet fs;
        for(Iterator iterator1 = outFall.iterator(); iterator1.hasNext(); copy(out, fs))
            fs = (FlowSet)iterator1.next();

        if(stmt instanceof IfStmt)
        {
            Value cond = ((IfStmt)stmt).getCondition();
            Value op1 = ((BinopExpr)cond).getOp1();
            Value op2 = ((BinopExpr)cond).getOp2();
            if(!isAlwaysTop(op1) && !isAlwaysTop(op2) && (isAnalyzedRef(op1) || isAnalyzedRef(op2)))
            {
                Value toGen = null;
                int toGenInfo = 0;
                int op1Info = anyRefInfo(op1, in);
                int op2Info = anyRefInfo(op2, in);
                boolean op2isKnown = op2Info == 1 || op2Info == 2;
                if(op1Info == 1 || op1Info == 2)
                {
                    if(!op2isKnown)
                    {
                        toGen = op2;
                        toGenInfo = op1Info;
                    }
                } else
                if(op2isKnown)
                {
                    toGen = op1;
                    toGenInfo = op2Info;
                }
                if(toGen != null && isAnalyzedRef(toGen))
                {
                    int fInfo = 0;
                    int bInfo = 0;
                    if(cond instanceof EqExpr)
                    {
                        bInfo = toGenInfo;
                        if(toGenInfo == 1)
                            fInfo = 2;
                    } else
                    if(cond instanceof NeExpr)
                    {
                        fInfo = toGenInfo;
                        if(toGenInfo == 1)
                            bInfo = 2;
                    } else
                    {
                        throw new RuntimeException("invalid condition");
                    }
                    if(fInfo != 0)
                    {
                        FlowSet fs;
                        for(Iterator iterator2 = outFall.iterator(); iterator2.hasNext(); uAddInfoToFlowSet(toGen, fInfo, fs))
                        {
                            fs = (FlowSet)iterator2.next();
                            copy(out, fs);
                        }

                    }
                    if(bInfo != 0)
                    {
                        FlowSet fs;
                        for(Iterator iterator3 = outBranch.iterator(); iterator3.hasNext(); uAddInfoToFlowSet(toGen, bInfo, fs))
                        {
                            fs = (FlowSet)iterator3.next();
                            copy(out, fs);
                        }

                    }
                }
            }
        }
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        FlowSet inSet1Copy = in1.clone();
        FlowSet inSet2Copy = in2.clone();
        in1.intersection(in2, out);
        Iterator iterator = refTypeValues.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            EquivalentValue r = (EquivalentValue)iterator.next();
            int refInfoIn1 = refInfo(r, inSet1Copy);
            int refInfoIn2 = refInfo(r, inSet2Copy);
            if(refInfoIn1 != refInfoIn2)
                if(refInfoIn1 == 99 || refInfoIn2 == 99)
                    uAddTopToFlowSet(r, out);
                else
                if(refInfoIn1 == 0)
                    uAddInfoToFlowSet(r, refInfoIn2, out);
                else
                if(refInfoIn2 == 0)
                    uAddInfoToFlowSet(r, refInfoIn1, out);
                else
                    uAddTopToFlowSet(r, out);
        } while(true);
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected FlowSet newInitialFlow()
    {
        return emptySet.clone();
    }

    protected FlowSet entryInitialFlow()
    {
        return fullSet.clone();
    }

    public boolean treatTrapHandlersAsEntries()
    {
        return true;
    }

    protected volatile void flowThrough(Object obj, Unit unit, List list, List list1)
    {
        flowThrough((FlowSet)obj, unit, list, list1);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/nullcheck/BranchedRefVarsAnalysis);
    private static final boolean isNotConservative = false;
    private static final boolean isBranched = true;
    private static final boolean careForAliases = false;
    private static final boolean careForMethodCalls = true;
    public static final int kBottom = 0;
    public static final int kNull = 1;
    public static final int kNonNull = 2;
    public static final int kTop = 99;
    protected final FlowSet emptySet;
    protected final FlowSet fullSet;
    protected final Map unitToGenerateSet;
    protected final Map unitToPreserveSet;
    protected final Map unitToAnalyzedChecksSet;
    protected final Map unitToArrayRefChecksSet;
    protected final Map unitToInstanceFieldRefChecksSet;
    protected final Map unitToInstanceInvokeExprChecksSet;
    protected final Map unitToLengthExprChecksSet;
    protected final List refTypeLocals = new ArrayList();
    protected final List refTypeInstFields = new ArrayList();
    protected final List refTypeInstFieldBases = new ArrayList();
    protected final List refTypeStaticFields = new ArrayList();
    protected final List refTypeValues = new ArrayList();
    private final HashMap valueToEquivValue = new HashMap(2293, 0.7F);
    private final HashMap kRefBotttomPairs = new HashMap(2293, 0.7F);
    private final HashMap kRefNonNullPairs = new HashMap(2293, 0.7F);
    private final HashMap kRefNullPairs = new HashMap(2293, 0.7F);
    private final HashMap kRefTopPairs = new HashMap(2293, 0.7F);
    protected FlowSet tempFlowSet;

}
