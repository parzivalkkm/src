// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PegCallGraph.java

package soot.jimple.toolkits.thread.mhp.pegcallgraph;

import java.io.PrintStream;
import java.util.*;
import soot.SootClass;
import soot.SootMethod;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.toolkits.graph.DirectedGraph;
import soot.util.Chain;
import soot.util.HashChain;

public class PegCallGraph
    implements DirectedGraph
{

    public PegCallGraph(CallGraph cg)
    {
        chain = new HashChain();
        heads = new ArrayList();
        tails = new ArrayList();
        buildChainAndSuccs(cg);
        buildPreds();
    }

    protected void testChain()
    {
        System.out.println("******** chain of pegcallgraph********");
        SootMethod sm;
        for(Iterator it = chain.iterator(); it.hasNext(); System.out.println(sm))
            sm = (SootMethod)it.next();

    }

    public Set getClinitMethods()
    {
        return clinitMethods;
    }

    private void buildChainAndSuccs(CallGraph cg)
    {
        Iterator it = cg.sourceMethods();
        do
        {
            if(!it.hasNext())
                break;
            SootMethod sm = (SootMethod)it.next();
            if(sm.getName().equals("main"))
                heads.add(sm);
            if(sm.isConcrete() && sm.getDeclaringClass().isApplicationClass())
            {
                if(!chain.contains(sm))
                    chain.add(sm);
                List succsList = new ArrayList();
                Iterator edgeIt = cg.edgesOutOf(sm);
                do
                {
                    if(!edgeIt.hasNext())
                        break;
                    Edge edge = (Edge)edgeIt.next();
                    SootMethod target = edge.tgt();
                    if(target.isConcrete() && target.getDeclaringClass().isApplicationClass())
                    {
                        succsList.add(target);
                        if(!chain.contains(target))
                            chain.add(target);
                        if(edge.isClinit())
                            clinitMethods.add(target);
                    }
                } while(true);
                if(succsList.size() > 0)
                    methodToSuccs.put(sm, succsList);
            }
        } while(true);
        Iterator chainIt = chain.iterator();
        do
        {
            if(!chainIt.hasNext())
                break;
            SootMethod sm = (SootMethod)chainIt.next();
            if(!methodToSuccs.containsKey(sm))
                methodToSuccs.put(sm, new ArrayList());
        } while(true);
        chainIt = chain.iterator();
        do
        {
            if(!it.hasNext())
                break;
            SootMethod s = (SootMethod)chainIt.next();
            if(methodToSuccs.containsKey(s))
            {
                List succList = (List)methodToSuccs.get(s);
                if(succList.size() > 0);
            }
        } while(true);
        chainIt = chain.iterator();
        do
        {
            if(!chainIt.hasNext())
                break;
            SootMethod s = (SootMethod)chainIt.next();
            if(methodToSuccs.containsKey(s))
                methodToSuccs.put(s, Collections.unmodifiableList((List)methodToSuccs.get(s)));
        } while(true);
    }

    private void buildPreds()
    {
        Iterator unitIt;
        for(unitIt = chain.iterator(); unitIt.hasNext(); methodToPreds.put(unitIt.next(), new ArrayList()));
        unitIt = chain.iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Object s = unitIt.next();
            List succList = (List)methodToSuccs.get(s);
            if(succList.size() > 0)
            {
                Iterator succIt = succList.iterator();
                while(succIt.hasNext()) 
                {
                    Object successor = succIt.next();
                    List predList = (List)methodToPreds.get(successor);
                    try
                    {
                        predList.add(s);
                    }
                    catch(NullPointerException e)
                    {
                        System.out.println((new StringBuilder()).append(s).append("successor: ").append(successor).toString());
                        throw e;
                    }
                }
            }
        } while(true);
        unitIt = chain.iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            SootMethod s = (SootMethod)unitIt.next();
            if(methodToPreds.containsKey(s))
            {
                List predList = (List)methodToPreds.get(s);
                methodToPreds.put(s, Collections.unmodifiableList(predList));
            }
        } while(true);
    }

    public void trim()
    {
        Set maps = methodToSuccs.entrySet();
        java.util.Map.Entry entry;
        List newList;
label0:
        for(Iterator iter = maps.iterator(); iter.hasNext(); methodToSuccsTrim.put(entry.getKey(), newList))
        {
            entry = (java.util.Map.Entry)iter.next();
            List list = (List)entry.getValue();
            newList = new ArrayList();
            Iterator it = list.iterator();
            do
            {
                if(!it.hasNext())
                    continue label0;
                Object obj = it.next();
                if(!list.contains(obj))
                    newList.add(obj);
            } while(true);
        }

    }

    public List getHeads()
    {
        return heads;
    }

    public List getTails()
    {
        return tails;
    }

    public List getTrimSuccsOf(Object s)
    {
        if(!methodToSuccsTrim.containsKey(s))
            return Collections.EMPTY_LIST;
        else
            return (List)methodToSuccsTrim.get(s);
    }

    public List getSuccsOf(Object s)
    {
        if(!methodToSuccs.containsKey(s))
            return Collections.EMPTY_LIST;
        else
            return (List)methodToSuccs.get(s);
    }

    public List getPredsOf(Object s)
    {
        if(!methodToPreds.containsKey(s))
            return Collections.EMPTY_LIST;
        else
            return (List)methodToPreds.get(s);
    }

    public Iterator iterator()
    {
        return chain.iterator();
    }

    public int size()
    {
        return chain.size();
    }

    protected void testMethodToSucc()
    {
        System.out.println("=====test methodToSucc ");
        Set maps = methodToSuccs.entrySet();
        Iterator iter = maps.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            System.out.println((new StringBuilder()).append("---key=  ").append(entry.getKey()).toString());
            List list = (List)entry.getValue();
            if(list.size() > 0)
            {
                System.out.println("**succ set:");
                Iterator it = list.iterator();
                while(it.hasNext()) 
                    System.out.println(it.next());
            }
        } while(true);
        System.out.println("=========methodToSucc--ends--------");
    }

    protected void testMethodToPred()
    {
        System.out.println("=====test methodToPred ");
        Set maps = methodToPreds.entrySet();
        Iterator iter = maps.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            System.out.println((new StringBuilder()).append("---key=  ").append(entry.getKey()).toString());
            List list = (List)entry.getValue();
            if(list.size() > 0)
            {
                System.out.println("**pred set:");
                Iterator it = list.iterator();
                while(it.hasNext()) 
                    System.out.println(it.next());
            }
        } while(true);
        System.out.println("=========methodToPred--ends--------");
    }

    List heads;
    List tails;
    Chain chain;
    private final Map methodToSuccs = new HashMap();
    private final Map methodToPreds = new HashMap();
    private final Map methodToSuccsTrim = new HashMap();
    private final Set clinitMethods = new HashSet();
}
