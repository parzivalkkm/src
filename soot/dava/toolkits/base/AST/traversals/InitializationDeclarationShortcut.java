// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitializationDeclarationShortcut.java

package soot.dava.toolkits.base.AST.traversals;

import java.util.List;
import soot.Local;
import soot.Value;
import soot.dava.internal.AST.ASTMethodNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;

public class InitializationDeclarationShortcut extends DepthFirstAdapter
{

    public InitializationDeclarationShortcut(AugmentedStmt ofInterest)
    {
        possible = false;
        definedLocal = null;
        seenBefore = 0;
        this.ofInterest = ofInterest;
    }

    public InitializationDeclarationShortcut(boolean verbose, AugmentedStmt ofInterest)
    {
        super(verbose);
        possible = false;
        definedLocal = null;
        seenBefore = 0;
        this.ofInterest = ofInterest;
    }

    public boolean isShortcutPossible()
    {
        return possible;
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        Stmt s = ofInterest.get_Stmt();
        if(!(s instanceof DefinitionStmt))
        {
            possible = false;
            return;
        }
        Value defined = ((DefinitionStmt)s).getLeftOp();
        if(!(defined instanceof Local))
        {
            possible = false;
            return;
        }
        List declaredLocals = node.getDeclaredLocals();
        if(!declaredLocals.contains(defined))
        {
            possible = false;
            return;
        } else
        {
            definedLocal = (Local)defined;
            return;
        }
    }

    public void inDefinitionStmt(DefinitionStmt s)
    {
        if(definedLocal == null)
            return;
        Value defined = s.getLeftOp();
        if(!(defined instanceof Local))
            return;
        if(defined.equals(definedLocal))
            if(s.equals(ofInterest.get_Stmt()))
            {
                if(seenBefore == 0)
                    possible = true;
                else
                    possible = false;
            } else
            {
                seenBefore++;
            }
    }

    AugmentedStmt ofInterest;
    boolean possible;
    Local definedLocal;
    int seenBefore;
}
