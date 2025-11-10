// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VoidReturnRemover.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.jimple.ReturnVoidStmt;
import soot.jimple.Stmt;
import soot.util.Chain;

public class VoidReturnRemover
{

    public VoidReturnRemover()
    {
    }

    public static void cleanClass(SootClass s)
    {
        List methods = s.getMethods();
        for(Iterator it = methods.iterator(); it.hasNext(); removeReturn((SootMethod)it.next()));
    }

    private static void removeReturn(SootMethod method)
    {
        if(!(method.getReturnType() instanceof VoidType) || !method.hasActiveBody())
            return;
        Chain units = ((DavaBody)method.getActiveBody()).getUnits();
        if(units.size() != 1)
            return;
        ASTNode AST = (ASTNode)units.getFirst();
        if(!(AST instanceof ASTMethodNode))
            throw new RuntimeException("Starting node of DavaBody AST is not an ASTMethodNode");
        ASTMethodNode node = (ASTMethodNode)AST;
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 1)
            return;
        List subBody = (List)subBodies.get(0);
        if(subBody.size() == 0)
            return;
        ASTNode last = (ASTNode)subBody.get(subBody.size() - 1);
        if(!(last instanceof ASTStatementSequenceNode))
            return;
        List stmts = ((ASTStatementSequenceNode)last).getStatements();
        if(stmts.size() == 0)
        {
            subBody.remove(subBody.size() - 1);
            return;
        }
        AugmentedStmt lastas = (AugmentedStmt)stmts.get(stmts.size() - 1);
        Stmt lastStmt = lastas.get_Stmt();
        if(!(lastStmt instanceof ReturnVoidStmt))
            return;
        stmts.remove(stmts.size() - 1);
        if(stmts.size() == 0)
            subBody.remove(subBody.size() - 1);
    }
}
