// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitGraph.java

package soot.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.graph:
//            DirectedBodyGraph

public abstract class UnitGraph
    implements DirectedBodyGraph
{

    protected UnitGraph(Body body)
    {
        this.body = body;
        unitChain = body.getUnits();
        method = body.getMethod();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(method.getName()).append("]     Constructing ").append(getClass().getName()).append("...").toString());
    }

    protected void buildUnexceptionalEdges(Map unitToSuccs, Map unitToPreds)
    {
        Iterator unitIt = unitChain.iterator();
        Unit nextUnit = unitIt.hasNext() ? (Unit)unitIt.next() : null;
        do
        {
            if(nextUnit == null)
                break;
            Unit currentUnit = nextUnit;
            nextUnit = unitIt.hasNext() ? (Unit)unitIt.next() : null;
            ArrayList successors = new ArrayList();
            if(currentUnit.fallsThrough() && nextUnit != null)
            {
                successors.add(nextUnit);
                List preds = (List)unitToPreds.get(nextUnit);
                if(preds == null)
                {
                    preds = new ArrayList();
                    unitToPreds.put(nextUnit, preds);
                }
                preds.add(currentUnit);
            }
            if(currentUnit.branches())
            {
                Iterator iterator1 = currentUnit.getUnitBoxes().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    UnitBox targetBox = (UnitBox)iterator1.next();
                    Unit target = targetBox.getUnit();
                    if(!successors.contains(target))
                    {
                        successors.add(target);
                        List preds = (List)unitToPreds.get(target);
                        if(preds == null)
                        {
                            preds = new ArrayList();
                            unitToPreds.put(target, preds);
                        }
                        preds.add(currentUnit);
                    }
                } while(true);
            }
            if(!successors.isEmpty())
            {
                successors.trimToSize();
                unitToSuccs.put(currentUnit, successors);
            }
        } while(true);
    }

    protected void buildHeadsAndTails()
    {
        tails = new ArrayList();
        heads = new ArrayList();
        Unit entryPoint = null;
        if(!unitChain.isEmpty())
            entryPoint = (Unit)unitChain.getFirst();
        boolean hasEntryPoint = false;
        Iterator iterator1 = unitChain.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit s = (Unit)iterator1.next();
            List succs = (List)unitToSuccs.get(s);
            if(succs == null || succs.isEmpty())
                tails.add(s);
            List preds = (List)unitToPreds.get(s);
            if(preds == null || preds.isEmpty())
            {
                if(s == entryPoint)
                    hasEntryPoint = true;
                heads.add(s);
            }
        } while(true);
        if(entryPoint != null && !hasEntryPoint)
            heads.add(entryPoint);
    }

    protected Map combineMapValues(Map mapA, Map mapB)
    {
        Map result = new LinkedHashMap(mapA.size() * 2 + 1, 0.7F);
        for(Iterator iterator1 = unitChain.iterator(); iterator1.hasNext();)
        {
            Unit unit = (Unit)iterator1.next();
            List listA = (List)mapA.get(unit);
            if(listA == null)
                listA = Collections.emptyList();
            List listB = (List)mapB.get(unit);
            if(listB == null)
                listB = Collections.emptyList();
            int resultSize = listA.size() + listB.size();
            if(resultSize == 0)
            {
                result.put(unit, Collections.emptyList());
            } else
            {
                List resultList = new ArrayList(resultSize);
                List list;
                if(listA.size() >= listB.size())
                {
                    resultList.addAll(listA);
                    list = listB;
                } else
                {
                    resultList.addAll(listB);
                    list = listA;
                }
                Iterator iterator2 = list.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    Unit element = (Unit)iterator2.next();
                    if(!resultList.contains(element))
                        resultList.add(element);
                } while(true);
                result.put(unit, resultList);
            }
        }

        return result;
    }

    protected void addEdge(Map unitToSuccs, Map unitToPreds, Unit head, Unit tail)
    {
        List headsSuccs = (List)unitToSuccs.get(head);
        if(headsSuccs == null)
        {
            headsSuccs = new ArrayList(3);
            unitToSuccs.put(head, headsSuccs);
        }
        if(!headsSuccs.contains(tail))
        {
            headsSuccs.add(tail);
            List tailsPreds = (List)unitToPreds.get(tail);
            if(tailsPreds == null)
            {
                tailsPreds = new ArrayList();
                unitToPreds.put(tail, tailsPreds);
            }
            tailsPreds.add(head);
        }
    }

    public Body getBody()
    {
        return body;
    }

    public List getExtendedBasicBlockPathBetween(Unit from, Unit to)
    {
        if(getPredsOf(to).size() > 1)
            return null;
        LinkedList pathStack = new LinkedList();
        LinkedList pathStackIndex = new LinkedList();
        pathStack.add(from);
        pathStackIndex.add(Integer.valueOf(0));
        int psiMax = getSuccsOf(from).size();
        int level = 0;
        while(((Integer)pathStackIndex.get(0)).intValue() != psiMax) 
        {
            int p = ((Integer)pathStackIndex.get(level)).intValue();
            List succs = getSuccsOf((Unit)pathStack.get(level));
            if(p >= succs.size())
            {
                pathStack.remove(level);
                pathStackIndex.remove(level);
                level--;
                int q = ((Integer)pathStackIndex.get(level)).intValue();
                pathStackIndex.set(level, Integer.valueOf(q + 1));
            } else
            {
                Unit betweenUnit = (Unit)succs.get(p);
                if(betweenUnit == to)
                {
                    pathStack.add(to);
                    return pathStack;
                }
                if(getPredsOf(betweenUnit).size() > 1)
                {
                    pathStackIndex.set(level, Integer.valueOf(p + 1));
                } else
                {
                    level++;
                    pathStackIndex.add(Integer.valueOf(0));
                    pathStack.add(betweenUnit);
                }
            }
        }
        return null;
    }

    public List getHeads()
    {
        return heads;
    }

    public List getTails()
    {
        return tails;
    }

    public List getPredsOf(Unit u)
    {
        List l = (List)unitToPreds.get(u);
        return l != null ? l : Collections.emptyList();
    }

    public List getSuccsOf(Unit u)
    {
        List l = (List)unitToSuccs.get(u);
        return l != null ? l : Collections.emptyList();
    }

    public int size()
    {
        return unitChain.size();
    }

    public Iterator iterator()
    {
        return unitChain.iterator();
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        Unit u;
        for(Iterator iterator1 = unitChain.iterator(); iterator1.hasNext(); buf.append("// succs ").append(getSuccsOf(u)).append('\n'))
        {
            u = (Unit)iterator1.next();
            buf.append("// preds: ").append(getPredsOf(u)).append('\n');
            buf.append(u).append('\n');
        }

        return buf.toString();
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((Unit)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((Unit)obj);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/UnitGraph);
    protected final Body body;
    protected final Chain unitChain;
    protected final SootMethod method;
    protected List heads;
    protected List tails;
    protected Map unitToSuccs;
    protected Map unitToPreds;

}
