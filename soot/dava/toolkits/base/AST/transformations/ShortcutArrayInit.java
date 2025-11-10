// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortcutArrayInit.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.DecompilationException;
import soot.dava.internal.AST.ASTMethodNode;
import soot.dava.internal.AST.ASTStatementSequenceNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.*;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.traversals.InitializationDeclarationShortcut;
import soot.jimple.*;

public class ShortcutArrayInit extends DepthFirstAdapter
{

    public ShortcutArrayInit()
    {
    }

    public ShortcutArrayInit(boolean verbose)
    {
        super(verbose);
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        methodNode = node;
    }

    public void debug(String msg)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("[SHortcutArrayInit]  DEBUG").append(msg).toString());
    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        debug("inASTStatementSequenceNode");
        boolean success = false;
        ArrayList toRemove = new ArrayList();
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            success = false;
            Stmt s = as.get_Stmt();
            if(!(s instanceof DefinitionStmt))
                continue;
            DefinitionStmt ds = (DefinitionStmt)s;
            ValueBox right = ds.getRightOpBox();
            Value rightValue = right.getValue();
            if(!(rightValue instanceof NewArrayExpr))
                continue;
            debug((new StringBuilder()).append("Found a new ArrayExpr").append(rightValue).toString());
            debug((new StringBuilder()).append("Type of array is:").append(rightValue.getType()).toString());
            Type arrayType = rightValue.getType();
            Value size = ((NewArrayExpr)rightValue).getSize();
            if(!(size instanceof IntConstant))
                continue;
            if(((IntConstant)size).value == 0)
            {
                debug("Size of array is 0 dont do anything");
                continue;
            }
            if(DEBUG)
                System.out.println((new StringBuilder()).append("Size of array is: ").append(((IntConstant)size).value).toString());
            Iterator tempIt = node.getStatements().iterator();
            Stmt tempS;
            do
            {
                if(!tempIt.hasNext())
                    break;
                AugmentedStmt tempAs = (AugmentedStmt)tempIt.next();
                tempS = tempAs.get_Stmt();
            } while(!tempS.equals(s));
            ValueBox array[] = new ValueBox[((IntConstant)size).value];
            success = true;
            for(int i = 0; i < ((IntConstant)size).value; i++)
            {
                if(!tempIt.hasNext())
                {
                    if(DEBUG)
                        System.out.println("returning");
                    return;
                }
                AugmentedStmt aug = (AugmentedStmt)tempIt.next();
                Stmt augS = aug.get_Stmt();
                if(!isInSequenceAssignment(augS, ds.getLeftOp(), i))
                {
                    if(DEBUG)
                        System.out.println("Out of order assignment aborting attempt");
                    success = false;
                    break;
                }
                if(DEBUG)
                    System.out.println("Assignment stmt in order adding to array");
                array[i] = ((DefinitionStmt)augS).getRightOpBox();
                toRemove.add(aug);
            }

            if(!success)
                continue;
            DArrayInitExpr tempExpr = new DArrayInitExpr(array, arrayType);
            DArrayInitValueBox tempValueBox = new DArrayInitValueBox(tempExpr);
            DAssignStmt newStmt = new DAssignStmt(ds.getLeftOpBox(), tempValueBox);
            if(DEBUG)
                System.out.println("Created new DAssignStmt and replacing it");
            InitializationDeclarationShortcut shortcutChecker = new InitializationDeclarationShortcut(as);
            methodNode.apply(shortcutChecker);
            boolean possible = shortcutChecker.isShortcutPossible();
            if(possible)
            {
                if(DEBUG)
                    System.out.println("Shortcut is possible");
                DShortcutAssignStmt newShortcutStmt = new DShortcutAssignStmt(newStmt, arrayType);
                as.set_Stmt(newShortcutStmt);
                markLocal(ds.getLeftOp());
            }
            break;
        } while(true);
        if(success)
        {
            List newStmtList = new ArrayList();
            for(Iterator iterator1 = node.getStatements().iterator(); iterator1.hasNext();)
            {
                AugmentedStmt as = (AugmentedStmt)iterator1.next();
                if(toRemove.contains(as))
                    toRemove.remove(as);
                else
                    newStmtList.add(as);
            }

            node.setStatements(newStmtList);
            inASTStatementSequenceNode(node);
            G.v().ASTTransformations_modified = true;
        }
        secondPattern(node);
    }

    public boolean isInSequenceAssignment(Stmt s, Value leftOp, int index)
    {
        if(!(s instanceof DefinitionStmt))
            return false;
        DefinitionStmt ds = (DefinitionStmt)s;
        Value leftValue = ds.getLeftOp();
        if(!(leftValue instanceof ArrayRef))
            return false;
        if(DEBUG)
        {
            System.out.println((new StringBuilder()).append("Stmt number ").append(index).append(" is an array ref assignment").append(leftValue).toString());
            System.out.println((new StringBuilder()).append("Array is").append(leftOp).toString());
        }
        ArrayRef leftRef = (ArrayRef)leftValue;
        if(!leftOp.equals(leftRef.getBase()))
        {
            if(DEBUG)
                System.out.println("Not assigning to same array");
            return false;
        }
        if(!(leftRef.getIndex() instanceof IntConstant))
        {
            if(DEBUG)
                System.out.println("Cant determine index of assignment");
            return false;
        }
        IntConstant leftIndex = (IntConstant)leftRef.getIndex();
        if(leftIndex.value != index)
        {
            if(DEBUG)
                System.out.println("Out of order assignment");
            return false;
        } else
        {
            return true;
        }
    }

    public void secondPattern(ASTStatementSequenceNode node)
    {
        boolean success = false;
        ArrayList toRemove = new ArrayList();
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            success = false;
            Stmt s = as.get_Stmt();
            if(!(s instanceof DefinitionStmt))
                continue;
            DefinitionStmt ds = (DefinitionStmt)s;
            ValueBox right = ds.getRightOpBox();
            Value rightValue = right.getValue();
            if(!(rightValue instanceof NewArrayExpr))
                continue;
            if(DEBUG)
            {
                System.out.println((new StringBuilder()).append("Found a new ArrayExpr").append(rightValue).toString());
                System.out.println((new StringBuilder()).append("Type of array is:").append(rightValue.getType()).toString());
            }
            Type arrayType = rightValue.getType();
            Value size = ((NewArrayExpr)rightValue).getSize();
            if(!(size instanceof IntConstant))
                continue;
            if(((IntConstant)size).value == 0)
            {
                debug("Found value to be 0 doing nothing");
                continue;
            }
            if(DEBUG)
                System.out.println((new StringBuilder()).append("Size of array is: ").append(((IntConstant)size).value).toString());
            Iterator tempIt = node.getStatements().iterator();
            Stmt tempS;
            do
            {
                if(!tempIt.hasNext())
                    break;
                AugmentedStmt tempAs = (AugmentedStmt)tempIt.next();
                tempS = tempAs.get_Stmt();
            } while(!tempS.equals(s));
            ValueBox array[] = new ValueBox[((IntConstant)size).value];
            success = true;
            for(int i = 0; i < ((IntConstant)size).value; i++)
            {
                if(!tempIt.hasNext())
                {
                    if(DEBUG)
                        System.out.println("returning");
                    return;
                }
                AugmentedStmt augOne = (AugmentedStmt)tempIt.next();
                Stmt augSOne = augOne.get_Stmt();
                if(!tempIt.hasNext())
                {
                    if(DEBUG)
                        System.out.println("returning");
                    return;
                }
                AugmentedStmt augTwo = (AugmentedStmt)tempIt.next();
                Stmt augSTwo = augTwo.get_Stmt();
                if(!isInSequenceAssignmentPatternTwo(augSOne, augSTwo, ds.getLeftOp(), i))
                {
                    if(DEBUG)
                        System.out.println("Out of order assignment aborting attempt");
                    success = false;
                    break;
                }
                if(DEBUG)
                    System.out.println("Assignment stmt in order adding to array");
                array[i] = ((DShortcutAssignStmt)augSOne).getRightOpBox();
                toRemove.add(augOne);
                toRemove.add(augTwo);
            }

            if(!success)
                continue;
            DArrayInitExpr tempExpr = new DArrayInitExpr(array, arrayType);
            DArrayInitValueBox tempValueBox = new DArrayInitValueBox(tempExpr);
            DAssignStmt newStmt = new DAssignStmt(ds.getLeftOpBox(), tempValueBox);
            if(DEBUG)
                System.out.println("Created new DAssignStmt and replacing it");
            InitializationDeclarationShortcut shortcutChecker = new InitializationDeclarationShortcut(as);
            methodNode.apply(shortcutChecker);
            boolean possible = shortcutChecker.isShortcutPossible();
            if(possible)
            {
                if(DEBUG)
                    System.out.println("Shortcut is possible");
                DShortcutAssignStmt newShortcutStmt = new DShortcutAssignStmt(newStmt, arrayType);
                as.set_Stmt(newShortcutStmt);
                markLocal(ds.getLeftOp());
            }
            break;
        } while(true);
        if(success)
        {
            List newStmtList = new ArrayList();
            for(Iterator iterator1 = node.getStatements().iterator(); iterator1.hasNext();)
            {
                AugmentedStmt as = (AugmentedStmt)iterator1.next();
                if(toRemove.contains(as))
                    toRemove.remove(as);
                else
                    newStmtList.add(as);
            }

            node.setStatements(newStmtList);
            inASTStatementSequenceNode(node);
            G.v().ASTTransformations_modified = true;
        }
    }

    public boolean isInSequenceAssignmentPatternTwo(Stmt one, Stmt two, Value leftOp, int index)
    {
        if(!(two instanceof DefinitionStmt))
            return false;
        DefinitionStmt ds = (DefinitionStmt)two;
        Value leftValue = ds.getLeftOp();
        if(!(leftValue instanceof ArrayRef))
            return false;
        ArrayRef leftRef = (ArrayRef)leftValue;
        if(!leftOp.equals(leftRef.getBase()))
        {
            if(DEBUG)
                System.out.println("Not assigning to same array");
            return false;
        }
        if(!(leftRef.getIndex() instanceof IntConstant))
        {
            if(DEBUG)
                System.out.println("Cant determine index of assignment");
            return false;
        }
        IntConstant leftIndex = (IntConstant)leftRef.getIndex();
        if(leftIndex.value != index)
        {
            if(DEBUG)
                System.out.println("Out of order assignment");
            return false;
        }
        Value rightOp = ds.getRightOp();
        if(!(one instanceof DShortcutAssignStmt))
            return false;
        DShortcutAssignStmt shortcut = (DShortcutAssignStmt)one;
        Value shortcutVar = shortcut.getLeftOp();
        return shortcutVar.equals(rightOp);
    }

    public void markLocal(Value shortcutLocal)
    {
        if(!(shortcutLocal instanceof Local))
        {
            throw new DecompilationException("Found non local. report to developer.");
        } else
        {
            methodNode.addToDontPrintLocalsList((Local)shortcutLocal);
            return;
        }
    }

    public static boolean DEBUG = false;
    ASTMethodNode methodNode;

}
