// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartJoinFinder.java

package soot.jimple.toolkits.thread.mhp;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.spark.pag.PAG;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            StartJoinAnalysis

public class StartJoinFinder
{

    public StartJoinFinder(CallGraph callGraph, PAG pag)
    {
        startStatements = new HashSet();
        joinStatements = new HashSet();
        startToRunMethods = new HashMap();
        startToAllocNodes = new HashMap();
        startToJoin = new HashMap();
        startToContainingMethod = new HashMap();
        for(Iterator runAnalysisClassesIt = Scene.v().getApplicationClasses().iterator(); runAnalysisClassesIt.hasNext();)
        {
            SootClass appClass = (SootClass)runAnalysisClassesIt.next();
            Iterator methodsIt = appClass.getMethods().iterator();
            while(methodsIt.hasNext()) 
            {
                SootMethod method = (SootMethod)methodsIt.next();
                boolean mayHaveStartStmt = false;
                Iterator edgesIt = callGraph.edgesOutOf(method);
                do
                {
                    if(!edgesIt.hasNext())
                        break;
                    SootMethod target = ((Edge)edgesIt.next()).tgt();
                    if(target.getName().equals("start") || target.getName().equals("run"))
                        mayHaveStartStmt = true;
                } while(true);
                if(mayHaveStartStmt && method.isConcrete())
                {
                    Body b = method.retrieveActiveBody();
                    StartJoinAnalysis sja = new StartJoinAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b), method, callGraph, pag);
                    startStatements.addAll(sja.getStartStatements());
                    joinStatements.addAll(sja.getJoinStatements());
                    startToRunMethods.putAll(sja.getStartToRunMethods());
                    startToAllocNodes.putAll(sja.getStartToAllocNodes());
                    startToJoin.putAll(sja.getStartToJoin());
                    Iterator startIt = sja.getStartStatements().iterator();
                    while(startIt.hasNext()) 
                    {
                        Stmt start = (Stmt)startIt.next();
                        startToContainingMethod.put(start, method);
                    }
                }
            }
        }

    }

    public Set getStartStatements()
    {
        return startStatements;
    }

    public Set getJoinStatements()
    {
        return joinStatements;
    }

    public Map getStartToRunMethods()
    {
        return startToRunMethods;
    }

    public Map getStartToAllocNodes()
    {
        return startToAllocNodes;
    }

    public Map getStartToJoin()
    {
        return startToJoin;
    }

    public Map getStartToContainingMethod()
    {
        return startToContainingMethod;
    }

    Set startStatements;
    Set joinStatements;
    Map startToRunMethods;
    Map startToAllocNodes;
    Map startToJoin;
    Map startToContainingMethod;
}
