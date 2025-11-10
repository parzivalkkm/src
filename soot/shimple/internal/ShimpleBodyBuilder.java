// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleBodyBuilder.java

package soot.shimple.internal;

import java.util.*;
import soot.*;
import soot.jimple.DefinitionStmt;
import soot.jimple.internal.JimpleLocal;
import soot.jimple.toolkits.base.Aggregator;
import soot.jimple.toolkits.scalar.*;
import soot.options.ShimpleOptions;
import soot.shimple.*;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.UnusedLocalEliminator;
import soot.util.Chain;

// Referenced classes of package soot.shimple.internal:
//            PhiNodeManager, PiNodeManager

public class ShimpleBodyBuilder
{

    public ShimpleBodyBuilder(ShimpleBody body)
    {
        NopEliminator.v().transform(body);
        this.body = body;
        options = body.getOptions();
        sf = new DefaultShimpleFactory(body);
        sf.clearCache();
        phi = new PhiNodeManager(body, sf);
        pi = new PiNodeManager(body, false, sf);
        makeUniqueLocalNames();
    }

    public void update()
    {
        origLocals = Collections.unmodifiableList(new ArrayList(body.getLocals()));
    }

    public void transform()
    {
        sf.clearCache();
        update();
        phi.insertTrivialPhiNodes();
        if(options.extended())
        {
            for(boolean change = pi.insertTrivialPiNodes(); change && phi.insertTrivialPhiNodes(); change = pi.insertTrivialPiNodes());
        }
        renameLocals();
        phi.trimExceptionalPhiNodes();
        makeUniqueLocalNames();
    }

    public void preElimOpt()
    {
    }

    public void postElimOpt()
    {
        if(options.node_elim_opt())
        {
            DeadAssignmentEliminator.v().transform(body);
            UnreachableCodeEliminator.v().transform(body);
            UnconditionalBranchFolder.v().transform(body);
            Aggregator.v().transform(body);
            UnusedLocalEliminator.v().transform(body);
        }
    }

    public void eliminatePhiNodes()
    {
        if(phi.doEliminatePhiNodes())
            makeUniqueLocalNames();
    }

    public void eliminatePiNodes()
    {
        pi.eliminatePiNodes(options.node_elim_opt());
    }

    public void renameLocals()
    {
        update();
        newLocals = new HashMap();
        newLocalsToOldLocal = new HashMap();
        int size = origLocals.size();
        assignmentCounters = new int[size];
        Stack temp[] = new Stack[size];
        for(int i = 0; i < size; i++)
            temp[i] = new Stack();

        namingStacks = temp;
        List heads = sf.getBlockGraph().getHeads();
        switch(heads.size())
        {
        case 0: // '\0'
            return;

        case 1: // '\001'
            renameLocalsSearch((Block)heads.get(0));
            return;
        }
        throw new RuntimeException("Assertion failed: Only one head expected.");
    }

    public void renameLocalsSearch(Block block)
    {
        List lhsLocals = new ArrayList();
        DominatorTree dt = block.iterator();
        do
        {
            if(!dt.hasNext())
                break;
            Unit unit = (Unit)dt.next();
            if(!Shimple.isPhiNode(unit))
            {
                Iterator iterator2 = unit.getUseBoxes().iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    ValueBox useBox = (ValueBox)iterator2.next();
                    Value use = useBox.getValue();
                    int localIndex = indexOfLocal(use);
                    if(localIndex != -1)
                    {
                        Stack namingStack = namingStacks[localIndex];
                        if(!namingStack.empty())
                        {
                            Integer subscript = (Integer)namingStack.peek();
                            Local renamedLocal = fetchNewLocal((Local)use, subscript);
                            useBox.setValue(renamedLocal);
                        }
                    }
                } while(true);
            }
            if(unit instanceof DefinitionStmt)
            {
                DefinitionStmt defStmt = (DefinitionStmt)unit;
                ValueBox lhsLocalBox = defStmt.getLeftOpBox();
                Value lhsValue = lhsLocalBox.getValue();
                if(origLocals.contains(lhsValue))
                {
                    Local lhsLocal = (Local)lhsValue;
                    lhsLocals.add(lhsLocal);
                    int localIndex = indexOfLocal(lhsLocal);
                    if(localIndex == -1)
                        throw new RuntimeException("Assertion failed.");
                    Integer subscript = Integer.valueOf(assignmentCounters[localIndex]);
                    Local newLhsLocal = fetchNewLocal(lhsLocal, subscript);
                    lhsLocalBox.setValue(newLhsLocal);
                    namingStacks[localIndex].push(subscript);
                    assignmentCounters[localIndex]++;
                }
            }
        } while(true);
        for(dt = sf.getBlockGraph().getSuccsOf(block).iterator(); dt.hasNext();)
        {
            Block succ = (Block)dt.next();
            if(block.getHead() != null || block.getTail() != null)
            {
                Iterator iterator3 = succ.iterator();
                while(iterator3.hasNext()) 
                {
                    Unit unit = (Unit)iterator3.next();
                    PhiExpr phiExpr = Shimple.getPhiExpr(unit);
                    if(phiExpr != null)
                    {
                        ValueBox phiArgBox = phiExpr.getArgBox(block);
                        if(phiArgBox == null)
                            throw new RuntimeException((new StringBuilder()).append("Assertion failed. Cannot find ").append(block).append(" in ").append(phiExpr).toString());
                        Local phiArg = (Local)phiArgBox.getValue();
                        int localIndex = indexOfLocal(phiArg);
                        if(localIndex == -1)
                            throw new RuntimeException("Assertion failed.");
                        Stack namingStack = namingStacks[localIndex];
                        if(!namingStack.empty())
                        {
                            Integer subscript = (Integer)namingStack.peek();
                            Local newPhiArg = fetchNewLocal(phiArg, subscript);
                            phiArgBox.setValue(newPhiArg);
                        }
                    }
                }
            }
        }

        dt = sf.getDominatorTree();
        DominatorNode childNode;
        for(Iterator iterator1 = dt.getChildrenOf(dt.getDode(block)).iterator(); iterator1.hasNext(); renameLocalsSearch((Block)childNode.getGode()))
            childNode = (DominatorNode)iterator1.next();

        int lhsLocalIndex;
        for(Iterator iterator = lhsLocals.iterator(); iterator.hasNext(); namingStacks[lhsLocalIndex].pop())
        {
            Local lhsLocal = (Local)iterator.next();
            lhsLocalIndex = indexOfLocal(lhsLocal);
            if(lhsLocalIndex == -1)
                throw new RuntimeException("Assertion failed.");
        }

    }

    protected Local fetchNewLocal(Local local, Integer subscript)
    {
        Local oldLocal = origLocals.contains(local) ? local : (Local)newLocalsToOldLocal.get(local);
        if(subscript.intValue() == 0)
            return oldLocal;
        String name = (new StringBuilder()).append(oldLocal.getName()).append(freshSeparator).append(subscript).toString();
        Local newLocal = (Local)newLocals.get(name);
        if(newLocal == null)
        {
            newLocal = new JimpleLocal(name, oldLocal.getType());
            newLocals.put(name, newLocal);
            newLocalsToOldLocal.put(newLocal, oldLocal);
            body.getLocals().add(newLocal);
        }
        return newLocal;
    }

    protected int indexOfLocal(Value local)
    {
        int localIndex = origLocals.indexOf(local);
        if(localIndex == -1)
        {
            Local oldLocal = (Local)newLocalsToOldLocal.get(local);
            localIndex = origLocals.indexOf(oldLocal);
        }
        return localIndex;
    }

    public void makeUniqueLocalNames()
    {
        if(options.standard_local_names())
        {
            LocalNameStandardizer.v().transform(body);
            return;
        }
        Set localNames = new HashSet();
        for(Iterator iterator = body.getLocals().iterator(); iterator.hasNext();)
        {
            Local local = (Local)iterator.next();
            String localName = local.getName();
            if(localNames.contains(localName))
            {
                String uniqueName = makeUniqueLocalName(localName, localNames);
                local.setName(uniqueName);
                localNames.add(uniqueName);
            } else
            {
                localNames.add(localName);
            }
        }

    }

    public static String makeUniqueLocalName(String dupName, Set localNames)
    {
        int counter = 1;
        String newName;
        for(newName = dupName; localNames.contains(newName); newName = (new StringBuilder()).append(dupName).append(freshSeparator).append(counter++).toString());
        return newName;
    }

    public static void setSeparator(String sep)
    {
        freshSeparator = sep;
    }

    private static String freshSeparator = "_";
    protected final ShimpleBody body;
    protected final ShimpleOptions options;
    protected final ShimpleFactory sf;
    protected List origLocals;
    protected Map newLocals;
    protected Map newLocalsToOldLocal;
    protected int assignmentCounters[];
    protected Stack namingStacks[];
    public final PhiNodeManager phi;
    public final PiNodeManager pi;

}
