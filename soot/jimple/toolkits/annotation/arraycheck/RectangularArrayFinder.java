// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RectangularArrayFinder.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JArrayRef;
import soot.jimple.internal.JNewMultiArrayExpr;
import soot.jimple.toolkits.callgraph.*;
import soot.options.Options;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.annotation.arraycheck:
//            ExtendedHashMutableDirectedGraph, MethodLocal, MethodParameter, MethodReturn, 
//            ArrayReferenceNode, BoolValue

public class RectangularArrayFinder extends SceneTransformer
{

    public RectangularArrayFinder(soot.Singletons.Global g)
    {
    }

    public static RectangularArrayFinder v()
    {
        return G.v().soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder();
    }

    protected void internalTransform(String phaseName, Map opts)
    {
        Scene sc = Scene.v();
        cg = sc.getCallGraph();
        Date start = new Date();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[ra] Finding rectangular arrays, start on ").append(start).toString());
        for(Iterator iterator = sc.getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            Iterator methodIt = c.methodIterator();
            while(methodIt.hasNext()) 
            {
                SootMethod method = (SootMethod)methodIt.next();
                if(method.isConcrete() && sc.getReachableMethods().contains(method))
                {
                    recoverRectArray(method);
                    addInfoFromMethod(method);
                }
            }
        }

        if(agraph.containsNode(BoolValue.v(false)))
        {
            List startNodes = agraph.getSuccsOf(BoolValue.v(false));
            falseSet.addAll(startNodes);
            for(List changedNodeList = new ArrayList(startNodes); !changedNodeList.isEmpty();)
            {
                Object node = changedNodeList.remove(0);
                Iterator iterator5 = agraph.getSuccsOf(node).iterator();
                while(iterator5.hasNext()) 
                {
                    Object succ = iterator5.next();
                    if(!falseSet.contains(succ))
                    {
                        falseSet.add(succ);
                        changedNodeList.add(succ);
                    }
                }
            }

        }
        if(agraph.containsNode(BoolValue.v(true)))
        {
            List changedNodeList = new ArrayList();
            Iterator iterator3 = agraph.getSuccsOf(BoolValue.v(true)).iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                Object node = iterator3.next();
                if(!falseSet.contains(node))
                {
                    changedNodeList.add(node);
                    trueSet.add(node);
                }
            } while(true);
            while(!changedNodeList.isEmpty()) 
            {
                Object node = changedNodeList.remove(0);
                Iterator iterator4 = agraph.getSuccsOf(node).iterator();
                while(iterator4.hasNext()) 
                {
                    Object succ = iterator4.next();
                    if(!falseSet.contains(succ) && !trueSet.contains(succ))
                    {
                        trueSet.add(succ);
                        changedNodeList.add(succ);
                    }
                }
            }
        }
        if(Options.v().debug())
        {
            logger.debug("Rectangular Array :");
            Object node;
            for(Iterator iterator1 = trueSet.iterator(); iterator1.hasNext(); logger.debug((new StringBuilder()).append("").append(node).toString()))
                node = iterator1.next();

            logger.debug("\nNon-rectangular Array :");
            Object node;
            for(Iterator iterator2 = falseSet.iterator(); iterator2.hasNext(); logger.debug((new StringBuilder()).append("").append(node).toString()))
                node = iterator2.next();

        }
        if(Options.v().verbose())
        {
            Date finish = new Date();
            long runtime = finish.getTime() - start.getTime();
            long mins = runtime / 60000L;
            long secs = (runtime % 60000L) / 1000L;
            logger.debug((new StringBuilder()).append("[ra] Rectangular array finder finishes. It took ").append(mins).append(" mins and ").append(secs).append(" secs.").toString());
        }
    }

    private void addInfoFromMethod(SootMethod method)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[ra] Operating ").append(method.getSignature()).toString());
        boolean needTransfer = true;
        boolean trackReturn = false;
        Type rtnType = method.getReturnType();
        if((rtnType instanceof ArrayType) && ((ArrayType)rtnType).numDimensions > 1)
        {
            trackReturn = true;
            needTransfer = true;
        }
        Body body = method.getActiveBody();
        Set tmpNode = new HashSet();
        Set arrayLocal = new HashSet();
        ExtendedHashMutableDirectedGraph ehmdg = body.getLocals().iterator();
        do
        {
            if(!ehmdg.hasNext())
                break;
            Local local = (Local)ehmdg.next();
            Type type = local.getType();
            if(type instanceof ArrayType)
                if(((ArrayType)type).numDimensions > 1)
                    arrayLocal.add(local);
                else
                    tmpNode.add(new MethodLocal(method, local));
        } while(true);
        ehmdg = new ExtendedHashMutableDirectedGraph();
        Iterator unitIt = body.getUnits().snapshotIterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Stmt s = (Stmt)unitIt.next();
            if(s.containsInvokeExpr())
            {
                InvokeExpr iexpr = s.getInvokeExpr();
                int argnum = iexpr.getArgCount();
                for(int i = 0; i < argnum; i++)
                {
                    Value arg = iexpr.getArg(i);
                    if(!arrayLocal.contains(arg))
                        continue;
                    needTransfer = true;
                    MethodLocal ml = new MethodLocal(method, (Local)arg);
                    MethodParameter mp;
                    for(Targets targetIt = new Targets(cg.edgesOutOf(s)); targetIt.hasNext(); ehmdg.addMutualEdge(ml, mp))
                    {
                        SootMethod target = (SootMethod)targetIt.next();
                        mp = new MethodParameter(target, i);
                    }

                }

            }
            if(trackReturn && (s instanceof ReturnStmt))
            {
                Value op = ((ReturnStmt)s).getOp();
                if(op instanceof Local)
                    ehmdg.addMutualEdge(new MethodLocal(method, (Local)op), new MethodReturn(method));
            }
            if(s instanceof DefinitionStmt)
            {
                Value leftOp = ((DefinitionStmt)s).getLeftOp();
                Value rightOp = ((DefinitionStmt)s).getRightOp();
                if((leftOp.getType() instanceof ArrayType) || (rightOp.getType() instanceof ArrayType))
                    if((leftOp instanceof Local) && (rightOp instanceof Local))
                    {
                        if(arrayLocal.contains(leftOp) && arrayLocal.contains(rightOp))
                        {
                            int leftDims = ((ArrayType)((Local)leftOp).getType()).numDimensions;
                            int rightDims = ((ArrayType)((Local)rightOp).getType()).numDimensions;
                            Object to = new MethodLocal(method, (Local)leftOp);
                            Object from = new MethodLocal(method, (Local)rightOp);
                            ehmdg.addMutualEdge(from, to);
                            if(leftDims != rightDims)
                                ehmdg.addEdge(BoolValue.v(false), from);
                        } else
                        if(!arrayLocal.contains(leftOp))
                            ehmdg.addEdge(BoolValue.v(false), new MethodLocal(method, (Local)rightOp));
                    } else
                    if((leftOp instanceof Local) && (rightOp instanceof ParameterRef))
                    {
                        if(arrayLocal.contains(leftOp))
                        {
                            Object to = new MethodLocal(method, (Local)leftOp);
                            int index = ((ParameterRef)rightOp).getIndex();
                            Object from = new MethodParameter(method, index);
                            ehmdg.addMutualEdge(from, to);
                            needTransfer = true;
                        }
                    } else
                    if((leftOp instanceof Local) && (rightOp instanceof ArrayRef))
                    {
                        Local base = (Local)((ArrayRef)rightOp).getBase();
                        if(arrayLocal.contains(base))
                        {
                            Object to = new ArrayReferenceNode(method, base);
                            Object from = new MethodLocal(method, base);
                            ehmdg.addMutualEdge(from, to);
                            tmpNode.add(to);
                            from = to;
                            to = new MethodLocal(method, (Local)leftOp);
                            ehmdg.addMutualEdge(from, to);
                        }
                    } else
                    if((leftOp instanceof ArrayRef) && (rightOp instanceof Local))
                    {
                        Local base = (Local)((ArrayRef)leftOp).getBase();
                        if(arrayLocal.contains(base))
                        {
                            Object suspect = new MethodLocal(method, (Local)rightOp);
                            boolean addEdge = true;
                            if(ehmdg.containsNode(suspect))
                            {
                                Set neighbor = new HashSet();
                                neighbor.addAll(ehmdg.getSuccsOf(suspect));
                                neighbor.addAll(ehmdg.getSuccsOf(suspect));
                                if(neighbor.size() == 1)
                                {
                                    Object arrRef = new ArrayReferenceNode(method, base);
                                    if(arrRef.equals(neighbor.iterator().next()))
                                        addEdge = false;
                                }
                            }
                            if(addEdge)
                                ehmdg.addEdge(BoolValue.v(false), new MethodLocal(method, base));
                        }
                    } else
                    if((leftOp instanceof Local) && (rightOp instanceof InvokeExpr))
                    {
                        if(arrayLocal.contains(leftOp))
                        {
                            Object to = new MethodLocal(method, (Local)leftOp);
                            Targets targetIt = new Targets(cg.edgesOutOf(s));
                            while(targetIt.hasNext()) 
                            {
                                SootMethod target = (SootMethod)targetIt.next();
                                ehmdg.addMutualEdge(new MethodReturn(target), to);
                            }
                        }
                    } else
                    if((leftOp instanceof FieldRef) && (rightOp instanceof Local))
                    {
                        if(arrayLocal.contains(rightOp))
                        {
                            Object to = ((FieldRef)leftOp).getField();
                            Object from = new MethodLocal(method, (Local)rightOp);
                            ehmdg.addMutualEdge(from, to);
                            Type ftype = ((FieldRef)leftOp).getType();
                            Type ltype = ((Local)rightOp).getType();
                            if(!ftype.equals(ltype))
                                ehmdg.addEdge(BoolValue.v(false), to);
                            needTransfer = true;
                        }
                    } else
                    if((leftOp instanceof Local) && (rightOp instanceof FieldRef))
                    {
                        if(arrayLocal.contains(leftOp))
                        {
                            Object to = new MethodLocal(method, (Local)leftOp);
                            Object from = ((FieldRef)rightOp).getField();
                            ehmdg.addMutualEdge(from, to);
                            Type ftype = ((FieldRef)rightOp).getType();
                            Type ltype = ((Local)leftOp).getType();
                            if(!ftype.equals(ltype))
                                ehmdg.addEdge(BoolValue.v(false), to);
                            needTransfer = true;
                        }
                    } else
                    if((leftOp instanceof Local) && ((rightOp instanceof NewArrayExpr) || (rightOp instanceof NewMultiArrayExpr)))
                    {
                        if(arrayLocal.contains(leftOp))
                            ehmdg.addEdge(BoolValue.v(true), new MethodLocal(method, (Local)leftOp));
                    } else
                    if((leftOp instanceof Local) && (rightOp instanceof CastExpr))
                    {
                        Local rOp = (Local)((CastExpr)rightOp).getOp();
                        Object to = new MethodLocal(method, (Local)leftOp);
                        Object from = new MethodLocal(method, rOp);
                        if(arrayLocal.contains(leftOp) && arrayLocal.contains(rOp))
                        {
                            ArrayType lat = (ArrayType)leftOp.getType();
                            ArrayType rat = (ArrayType)rOp.getType();
                            if(lat.numDimensions == rat.numDimensions)
                            {
                                ehmdg.addMutualEdge(from, to);
                            } else
                            {
                                ehmdg.addEdge(BoolValue.v(false), from);
                                ehmdg.addEdge(BoolValue.v(false), to);
                            }
                        } else
                        if(arrayLocal.contains(leftOp))
                            ehmdg.addEdge(BoolValue.v(false), to);
                        else
                        if(arrayLocal.contains(rOp))
                            ehmdg.addEdge(BoolValue.v(false), from);
                    }
            }
        } while(true);
        if(needTransfer)
        {
            Object next;
            for(Iterator iterator = tmpNode.iterator(); iterator.hasNext(); ehmdg.skipNode(next))
                next = iterator.next();

            agraph.mergeWith(ehmdg);
        }
    }

    private void recoverRectArray(SootMethod method)
    {
        Body body = method.getActiveBody();
        HashSet malocal = new HashSet();
        Chain units = body.getLocals().iterator();
        do
        {
            if(!units.hasNext())
                break;
            Local local = (Local)units.next();
            Type type = local.getType();
            if((type instanceof ArrayType) && ((ArrayType)type).numDimensions == 2)
                malocal.add(local);
        } while(true);
        if(malocal.isEmpty())
            return;
        units = body.getUnits();
        for(Stmt stmt = (Stmt)units.getFirst(); stmt != null && stmt.fallsThrough(); stmt = (Stmt)units.getSuccOf(stmt))
        {
            if(!(stmt instanceof AssignStmt))
                continue;
            Value leftOp = ((AssignStmt)stmt).getLeftOp();
            Value rightOp = ((AssignStmt)stmt).getRightOp();
            if(!malocal.contains(leftOp) || !(rightOp instanceof NewArrayExpr))
                continue;
            Local local = (Local)leftOp;
            NewArrayExpr naexpr = (NewArrayExpr)rightOp;
            Value size = naexpr.getSize();
            if(!(size instanceof IntConstant))
                continue;
            int firstdim = ((IntConstant)size).value;
            if(firstdim > 100)
                continue;
            ArrayType localtype = (ArrayType)local.getType();
            Type basetype = localtype.baseType;
            Local tmplocals[] = new Local[firstdim];
            int seconddim = lookforPattern(units, stmt, firstdim, local, basetype, tmplocals);
            if(seconddim >= 0)
                transferPattern(units, stmt, firstdim, seconddim, local, basetype, tmplocals);
        }

    }

    private int lookforPattern(Chain units, Stmt startpoint, int firstdim, Local local, Type baseTy, Local tmplocals[])
    {
        int seconddim;
        int curdim;
        Value curtmp;
        Stmt curstmt;
        int fault;
        int state;
        seconddim = -1;
        curdim = 0;
        curtmp = local;
        curstmt = startpoint;
        fault = 99;
        state = 1;
_L2:
        Value leftOp;
        Value rightOp;
        curstmt = (Stmt)units.getSuccOf(curstmt);
        if(curstmt == null || !(curstmt instanceof AssignStmt))
            return -1;
        leftOp = ((AssignStmt)curstmt).getLeftOp();
        rightOp = ((AssignStmt)curstmt).getRightOp();
        state;
        JVM INSTR tableswitch 0 3: default 345
    //                   0 104
    //                   1 107
    //                   2 212
    //                   3 342;
           goto _L1 _L2 _L3 _L4 _L5
_L3:
        state = fault;
        if(rightOp instanceof NewArrayExpr) goto _L6; else goto _L2
_L6:
        Type type;
        Value size;
        NewArrayExpr naexpr = (NewArrayExpr)rightOp;
        type = naexpr.getBaseType();
        size = naexpr.getSize();
        if(type.equals(baseTy) && (size instanceof IntConstant)) goto _L7; else goto _L2
_L7:
        if(curdim != 0) goto _L9; else goto _L8
_L8:
        seconddim = ((IntConstant)size).value;
          goto _L10
_L9:
        if(((IntConstant)size).value == seconddim) goto _L10; else goto _L2
_L10:
        curtmp = leftOp;
        state = 2;
          goto _L2
_L4:
        state = fault;
        if(leftOp instanceof ArrayRef)
        {
            Value base = ((ArrayRef)leftOp).getBase();
            Value idx = ((ArrayRef)leftOp).getIndex();
            if(base.equals(curtmp))
                state = 2;
            else
            if(base.equals(local) && (idx instanceof IntConstant) && curdim == ((IntConstant)idx).value && rightOp.equals(curtmp))
            {
                tmplocals[curdim] = (Local)curtmp;
                if(++curdim >= firstdim)
                    state = 3;
                else
                    state = 1;
            }
        }
          goto _L2
_L5:
        return seconddim;
_L1:
        return -1;
    }

    private void transferPattern(Chain units, Stmt startpoint, int firstdim, int seconddim, Local local, Type baseTy, Local tmplocals[])
    {
        List sizes = new ArrayList(2);
        sizes.add(IntConstant.v(firstdim));
        sizes.add(IntConstant.v(seconddim));
        Value nmexpr = new JNewMultiArrayExpr((ArrayType)local.getType(), sizes);
        ((AssignStmt)startpoint).setRightOp(nmexpr);
        int curdim = 0;
        Local tmpcur = local;
        Stmt curstmt = (Stmt)units.getSuccOf(startpoint);
        while(curdim < firstdim) 
        {
            Value leftOp = ((AssignStmt)curstmt).getLeftOp();
            Value rightOp = ((AssignStmt)curstmt).getRightOp();
            if(tmplocals[curdim].equals(leftOp) && (rightOp instanceof NewArrayExpr))
            {
                ArrayRef arexpr = new JArrayRef(local, IntConstant.v(curdim));
                ((AssignStmt)curstmt).setRightOp(arexpr);
                tmpcur = (Local)leftOp;
            } else
            if((leftOp instanceof ArrayRef) && rightOp.equals(tmpcur))
            {
                Stmt tmpstmt = curstmt;
                curstmt = (Stmt)units.getSuccOf(curstmt);
                units.remove(tmpstmt);
                curdim++;
            } else
            {
                curstmt = (Stmt)units.getSuccOf(curstmt);
            }
        }
    }

    public boolean isRectangular(Object obj)
    {
        return trueSet.contains(obj);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/arraycheck/RectangularArrayFinder);
    private final ExtendedHashMutableDirectedGraph agraph = new ExtendedHashMutableDirectedGraph();
    private final Set falseSet = new HashSet();
    private final Set trueSet = new HashSet();
    private CallGraph cg;

}
