// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FinalFieldDefinition.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.DecompilationException;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.*;
import soot.dava.toolkits.base.AST.structuredAnalysis.MustMayInitialize;
import soot.dava.toolkits.base.AST.traversals.ASTParentNodeFinder;
import soot.dava.toolkits.base.AST.traversals.AllVariableUses;
import soot.grimp.internal.GAssignStmt;
import soot.jimple.*;
import soot.jimple.internal.JimpleLocal;
import soot.tagkit.*;
import soot.util.Chain;

public class FinalFieldDefinition
{

    public FinalFieldDefinition(ASTMethodNode node)
    {
        davaBody = node.getDavaBody();
        sootMethod = davaBody.getMethod();
        sootClass = sootMethod.getDeclaringClass();
        String subSignature = sootMethod.getName();
        if(subSignature.compareTo("<clinit>") != 0 && subSignature.compareTo("<init>") != 0)
            return;
        ArrayList interesting = findFinalFields();
        if(interesting.isEmpty())
            return;
        cancelFinalModifier = new ArrayList();
        analyzeMethod(node, interesting);
        SootField field;
        for(Iterator iterator = cancelFinalModifier.iterator(); iterator.hasNext(); field.setModifiers(0xffef & field.getModifiers()))
            field = (SootField)iterator.next();

    }

    public ArrayList findFinalFields()
    {
        ArrayList interestingFinalFields = new ArrayList();
        Iterator iterator = sootClass.getFields().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootField tempField = (SootField)iterator.next();
            if(tempField.isFinal())
            {
                if(tempField.isStatic() && sootMethod.getName().compareTo("<clinit>") == 0)
                    interestingFinalFields.add(tempField);
                if(!tempField.isStatic() && sootMethod.getName().compareTo("<init>") == 0)
                    interestingFinalFields.add(tempField);
            }
        } while(true);
        return interestingFinalFields;
    }

    public void analyzeMethod(ASTMethodNode node, List varsOfInterest)
    {
        MustMayInitialize must = new MustMayInitialize(node, 0);
        Iterator iterator = varsOfInterest.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootField interest = (SootField)iterator.next();
            Type fieldType = interest.getType();
            if((!(fieldType instanceof DoubleType) || !interest.hasTag("DoubleConstantValueTag")) && (!(fieldType instanceof FloatType) || !interest.hasTag("FloatConstantValueTag")) && (!(fieldType instanceof LongType) || !interest.hasTag("LongConstantValueTag")) && (!(fieldType instanceof CharType) || !interest.hasTag("IntegerConstantValueTag")) && (!(fieldType instanceof BooleanType) || !interest.hasTag("IntegerConstantValueTag")) && (!(fieldType instanceof IntType) && !(fieldType instanceof ByteType) && !(fieldType instanceof ShortType) || !interest.hasTag("IntegerConstantValueTag")) && !interest.hasTag("StringConstantValueTag") && !must.isMustInitialized(interest))
            {
                MustMayInitialize may = new MustMayInitialize(node, 1);
                if(may.isMayInitialized(interest))
                {
                    List defs = must.getDefs(interest);
                    if(defs == null)
                        throw new RuntimeException((new StringBuilder()).append("Sootfield: ").append(interest).append(" is mayInitialized but the defs is null").toString());
                    handleAssignOnSomePaths(node, interest, defs);
                } else
                {
                    assignDefault(node, interest);
                }
            }
        } while(true);
    }

    public void assignDefault(ASTMethodNode node, SootField f)
    {
        AugmentedStmt defaultStmt = createDefaultStmt(f);
        if(defaultStmt == null)
            return;
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 1)
            throw new RuntimeException("SubBodies size of method node not equal to 1");
        List body = (List)subBodies.get(0);
        boolean done = false;
        if(!body.isEmpty())
        {
            ASTNode lastNode = (ASTNode)body.get(body.size() - 1);
            if(lastNode instanceof ASTStatementSequenceNode)
            {
                List stmts = ((ASTStatementSequenceNode)lastNode).getStatements();
                if(!stmts.isEmpty())
                {
                    soot.jimple.Stmt s = ((AugmentedStmt)stmts.get(0)).get_Stmt();
                    if(!(s instanceof DVariableDeclarationStmt))
                    {
                        stmts.add(defaultStmt);
                        ASTStatementSequenceNode newNode = new ASTStatementSequenceNode(stmts);
                        body.remove(body.size() - 1);
                        body.add(newNode);
                        node.replaceBody(body);
                        done = true;
                    }
                }
            }
        }
        if(!done)
        {
            List newBody = new ArrayList();
            newBody.add(defaultStmt);
            ASTStatementSequenceNode newNode = new ASTStatementSequenceNode(newBody);
            body.add(newNode);
            node.replaceBody(body);
        }
    }

    public AugmentedStmt createDefaultStmt(Object field)
    {
        Value ref = null;
        Type fieldType = null;
        if(field instanceof SootField)
        {
            SootFieldRef tempFieldRef = ((SootField)field).makeRef();
            fieldType = ((SootField)field).getType();
            if(((SootField)field).isStatic())
                ref = new DStaticFieldRef(tempFieldRef, true);
            else
                ref = new DInstanceFieldRef(new JimpleLocal("this", fieldType), tempFieldRef, new HashSet());
        } else
        if(field instanceof Local)
        {
            ref = (Local)field;
            fieldType = ((Local)field).getType();
        }
        GAssignStmt assignStmt = null;
        if(fieldType instanceof RefType)
            assignStmt = new GAssignStmt(ref, NullConstant.v());
        else
        if(fieldType instanceof DoubleType)
            assignStmt = new GAssignStmt(ref, DoubleConstant.v(0.0D));
        else
        if(fieldType instanceof FloatType)
            assignStmt = new GAssignStmt(ref, FloatConstant.v(0.0F));
        else
        if(fieldType instanceof LongType)
            assignStmt = new GAssignStmt(ref, LongConstant.v(0L));
        else
        if((fieldType instanceof IntType) || (fieldType instanceof ByteType) || (fieldType instanceof ShortType) || (fieldType instanceof CharType) || (fieldType instanceof BooleanType))
            assignStmt = new GAssignStmt(ref, DIntConstant.v(0, fieldType));
        if(assignStmt != null)
        {
            AugmentedStmt as = new AugmentedStmt(assignStmt);
            return as;
        } else
        {
            return null;
        }
    }

    public void handleAssignOnSomePaths(ASTMethodNode node, SootField field, List defs)
    {
        if(defs.size() != 1)
        {
            cancelFinalModifier.add(field);
        } else
        {
            AllVariableUses varUses = new AllVariableUses(node);
            node.apply(varUses);
            List allUses = varUses.getUsesForField(field);
            if(allUses != null && !allUses.isEmpty())
            {
                cancelFinalModifier.add(field);
            } else
            {
                Type localType = field.getType();
                Local newLocal = new JimpleLocal((new StringBuilder()).append("DavaTemp_").append(field.getName()).toString(), localType);
                DVariableDeclarationStmt varStmt = new DVariableDeclarationStmt(localType, davaBody);
                varStmt.addLocal(newLocal);
                AugmentedStmt as = new AugmentedStmt(varStmt);
                ASTStatementSequenceNode declNode = node.getDeclarations();
                List stmts = declNode.getStatements();
                stmts.add(as);
                declNode = new ASTStatementSequenceNode(stmts);
                List subBodies = node.get_SubBodies();
                if(subBodies.size() != 1)
                    throw new DecompilationException("ASTMethodNode does not have one subBody");
                List body = (List)subBodies.get(0);
                body.remove(0);
                body.add(0, declNode);
                node.replaceBody(body);
                node.setDeclarations(declNode);
                AugmentedStmt initialization = createDefaultStmt(newLocal);
                if(body.size() < 2)
                    throw new RuntimeException("Size of body is less than 1");
                ASTNode nodeSecond = (ASTNode)body.get(1);
                if(nodeSecond instanceof ASTStatementSequenceNode)
                {
                    List stmts1 = ((ASTStatementSequenceNode)nodeSecond).getStatements();
                    stmts1.add(initialization);
                    nodeSecond = new ASTStatementSequenceNode(stmts1);
                    body.remove(1);
                } else
                {
                    List tempList = new ArrayList();
                    tempList.add(initialization);
                    nodeSecond = new ASTStatementSequenceNode(tempList);
                }
                body.add(1, nodeSecond);
                node.replaceBody(body);
                ((GAssignStmt)defs.get(0)).setLeftOp(newLocal);
                SootFieldRef tempFieldRef = field.makeRef();
                Value ref;
                if(field.isStatic())
                    ref = new DStaticFieldRef(tempFieldRef, true);
                else
                    ref = new DInstanceFieldRef(new JimpleLocal("this", field.getType()), tempFieldRef, new HashSet());
                GAssignStmt assignStmt = new GAssignStmt(ref, newLocal);
                AugmentedStmt assignStmt1 = new AugmentedStmt(assignStmt);
                ASTParentNodeFinder parentFinder = new ASTParentNodeFinder();
                node.apply(parentFinder);
                Object parent = parentFinder.getParentOf(defs.get(0));
                if(!(parent instanceof ASTStatementSequenceNode))
                    throw new DecompilationException("Parent of stmt was not a stmt seq node");
                Object grandParent = parentFinder.getParentOf(parent);
                if(grandParent == null)
                    throw new DecompilationException("Parent of stmt seq node was null");
                MustMayInitialize must = new MustMayInitialize(node, 0);
                do
                {
                    if(must.isMustInitialized(field))
                        break;
                    Object parentOfGrandParent = parentFinder.getParentOf(grandParent);
                    if(!(grandParent instanceof ASTMethodNode) && parentOfGrandParent == null)
                        throw new DecompilationException("Parent of non method node was null");
                    boolean notResolved = false;
                    ASTNode ancestor = (ASTNode)parentOfGrandParent;
                    Iterator iterator = ancestor.get_SubBodies().iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        Object next = iterator.next();
                        List ancestorSubBody;
                        if(ancestor instanceof ASTTryNode)
                            ancestorSubBody = (List)((soot.dava.internal.AST.ASTTryNode.container)next).o;
                        else
                            ancestorSubBody = (List)next;
                        if(ancestorSubBody.indexOf(grandParent) <= -1)
                            continue;
                        int index = ancestorSubBody.indexOf(grandParent);
                        if(index + 1 < ancestorSubBody.size() && (ancestorSubBody.get(index + 1) instanceof ASTStatementSequenceNode))
                        {
                            ASTStatementSequenceNode someNode = (ASTStatementSequenceNode)ancestorSubBody.get(index + 1);
                            List stmtsLast = someNode.getStatements();
                            List newStmts = new ArrayList();
                            newStmts.add(assignStmt1);
                            newStmts.addAll(stmtsLast);
                            someNode.setStatements(newStmts);
                            must = new MustMayInitialize(node, 0);
                            if(!must.isMustInitialized(field))
                            {
                                someNode.setStatements(stmtsLast);
                                notResolved = true;
                            }
                        } else
                        {
                            List tempList = new ArrayList();
                            tempList.add(assignStmt1);
                            ASTStatementSequenceNode lastNode = new ASTStatementSequenceNode(tempList);
                            ancestorSubBody.add(index + 1, lastNode);
                            must = new MustMayInitialize(node, 0);
                            if(!must.isMustInitialized(field))
                            {
                                ancestorSubBody.remove(index + 1);
                                notResolved = true;
                            }
                        }
                        break;
                    } while(true);
                    if(notResolved)
                        grandParent = parentFinder.getParentOf(grandParent);
                } while(true);
            }
        }
    }

    SootClass sootClass;
    SootMethod sootMethod;
    DavaBody davaBody;
    List cancelFinalModifier;
}
