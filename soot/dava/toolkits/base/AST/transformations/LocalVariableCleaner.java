// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVariableCleaner.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.Local;
import soot.dava.DavaBody;
import soot.dava.DecompilationException;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.traversals.ASTParentNodeFinder;
import soot.dava.toolkits.base.AST.traversals.ASTUsesAndDefs;
import soot.jimple.*;

public class LocalVariableCleaner extends DepthFirstAdapter
{

    public LocalVariableCleaner(ASTNode AST)
    {
        this.AST = AST;
        parentOf = new ASTParentNodeFinder();
        AST.apply(parentOf);
    }

    public LocalVariableCleaner(boolean verbose, ASTNode AST)
    {
        super(verbose);
        this.AST = AST;
        parentOf = new ASTParentNodeFinder();
        AST.apply(parentOf);
    }

    public void outASTMethodNode(ASTMethodNode node)
    {
        boolean redo = false;
        useDefs = new ASTUsesAndDefs(AST);
        AST.apply(useDefs);
        Iterator decIt = node.getDeclaredLocals().iterator();
        ArrayList removeList = new ArrayList();
        while(decIt.hasNext()) 
        {
            Local var = (Local)decIt.next();
            List defs = getDefs(var);
            if(defs.size() == 0)
            {
                removeList.add(var);
            } else
            {
                Iterator defIt = defs.iterator();
                while(defIt.hasNext()) 
                {
                    DefinitionStmt ds = (DefinitionStmt)defIt.next();
                    if(canRemoveDef(ds))
                        redo = removeStmt(ds);
                }
            }
        }
        for(Iterator remIt = removeList.iterator(); remIt.hasNext();)
        {
            Local removeLocal = (Local)remIt.next();
            node.removeDeclaredLocal(removeLocal);
            if(AST instanceof ASTMethodNode)
            {
                DavaBody body = ((ASTMethodNode)AST).getDavaBody();
                Collection localChain = body.getLocals();
                if(removeLocal != null && localChain != null)
                    localChain.remove(removeLocal);
            } else
            {
                throw new DecompilationException("found AST which is not a methodNode");
            }
            redo = true;
        }

        if(redo)
            outASTMethodNode(node);
    }

    public boolean canRemoveDef(DefinitionStmt ds)
    {
        List uses = useDefs.getDUChain(ds);
        if(uses.size() != 0)
            return false;
        return (ds.getRightOp() instanceof Local) || (ds.getRightOp() instanceof Constant);
    }

    public List getDefs(Local var)
    {
        List toReturn = new ArrayList();
        HashMap dU = useDefs.getDUHashMap();
        Iterator it = dU.keySet().iterator();
        do
        {
            if(!it.hasNext())
                break;
            DefinitionStmt s = (DefinitionStmt)it.next();
            soot.Value left = s.getLeftOp();
            if((left instanceof Local) && ((Local)left).getName().compareTo(var.getName()) == 0)
                toReturn.add(s);
        } while(true);
        return toReturn;
    }

    public boolean removeStmt(Stmt stmt)
    {
        Object tempParent = parentOf.getParentOf(stmt);
        if(tempParent == null)
            return false;
        ASTNode parent = (ASTNode)tempParent;
        if(!(parent instanceof ASTStatementSequenceNode))
            return false;
        ASTStatementSequenceNode parentNode = (ASTStatementSequenceNode)parent;
        ArrayList newSequence = new ArrayList();
        int size = parentNode.getStatements().size();
        Iterator iterator = parentNode.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s.toString().compareTo(stmt.toString()) != 0)
                newSequence.add(as);
        } while(true);
        parentNode.setStatements(newSequence);
        return newSequence.size() < size;
    }

    public final boolean DEBUG = false;
    ASTNode AST;
    ASTUsesAndDefs useDefs;
    ASTParentNodeFinder parentOf;
}
