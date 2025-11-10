// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DepthFirstAdapter.java

package soot.dava.toolkits.base.AST.analysis;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.internal.BafLocal;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.*;
import soot.jimple.*;
import soot.jimple.internal.JimpleLocal;

// Referenced classes of package soot.dava.toolkits.base.AST.analysis:
//            AnalysisAdapter

public class DepthFirstAdapter extends AnalysisAdapter
{

    public DepthFirstAdapter()
    {
        DEBUG = false;
        verbose = false;
    }

    public DepthFirstAdapter(boolean verbose)
    {
        DEBUG = false;
        this.verbose = false;
        this.verbose = verbose;
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        if(verbose)
            System.out.println("inASTMethodNode");
    }

    public void outASTMethodNode(ASTMethodNode node)
    {
        if(verbose)
            System.out.println("outASTMethodNode");
    }

    public void caseASTMethodNode(ASTMethodNode node)
    {
        inASTMethodNode(node);
        normalRetrieving(node);
        outASTMethodNode(node);
    }

    public void inASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        if(verbose)
            System.out.println("inASTSynchronizedBlockNode");
    }

    public void outASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        if(verbose)
            System.out.println("outASTSynchronizedBlockNode");
    }

    public void caseASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        inASTSynchronizedBlockNode(node);
        Value local = node.getLocal();
        decideCaseExprOrRef(local);
        normalRetrieving(node);
        outASTSynchronizedBlockNode(node);
    }

    public void inASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        if(verbose)
            System.out.println("inASTLabeledBlockNode");
    }

    public void outASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        if(verbose)
            System.out.println("outASTLabeledBlockNode");
    }

    public void caseASTLabeledBlockNode(ASTLabeledBlockNode node)
    {
        inASTLabeledBlockNode(node);
        normalRetrieving(node);
        outASTLabeledBlockNode(node);
    }

    public void inASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        if(verbose)
            System.out.println("inASTUnconditionalWhileNode");
    }

    public void outASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        if(verbose)
            System.out.println("outASTUnconditionalWhileNode");
    }

    public void caseASTUnconditionalLoopNode(ASTUnconditionalLoopNode node)
    {
        inASTUnconditionalLoopNode(node);
        normalRetrieving(node);
        outASTUnconditionalLoopNode(node);
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        if(verbose)
            System.out.println("inASTSwitchNode");
    }

    public void outASTSwitchNode(ASTSwitchNode node)
    {
        if(verbose)
            System.out.println("outASTSwitchNode");
    }

    public void caseASTSwitchNode(ASTSwitchNode node)
    {
        inASTSwitchNode(node);
        caseExprOrRefValueBox(node.getKeyBox());
        normalRetrieving(node);
        outASTSwitchNode(node);
    }

    public void inASTIfNode(ASTIfNode node)
    {
        if(verbose)
            System.out.println("inASTIfNode");
    }

    public void outASTIfNode(ASTIfNode node)
    {
        if(verbose)
            System.out.println("outASTIfNode");
    }

    public void caseASTIfNode(ASTIfNode node)
    {
        inASTIfNode(node);
        ASTCondition condition = node.get_Condition();
        condition.apply(this);
        normalRetrieving(node);
        outASTIfNode(node);
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        if(verbose)
            System.out.println("inASTIfElseNode");
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        if(verbose)
            System.out.println("outASTIfElseNode");
    }

    public void caseASTIfElseNode(ASTIfElseNode node)
    {
        inASTIfElseNode(node);
        ASTCondition condition = node.get_Condition();
        condition.apply(this);
        normalRetrieving(node);
        outASTIfElseNode(node);
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        if(verbose)
            System.out.println("inASTWhileNode");
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        if(verbose)
            System.out.println("outASTWhileNode");
    }

    public void caseASTWhileNode(ASTWhileNode node)
    {
        inASTWhileNode(node);
        ASTCondition condition = node.get_Condition();
        condition.apply(this);
        normalRetrieving(node);
        outASTWhileNode(node);
    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        if(verbose)
            System.out.println("inASTForLoopNode");
    }

    public void outASTForLoopNode(ASTForLoopNode node)
    {
        if(verbose)
            System.out.println("outASTForLoopNode");
    }

    public void caseASTForLoopNode(ASTForLoopNode node)
    {
        inASTForLoopNode(node);
        for(Iterator iterator = node.getInit().iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DefinitionStmt)
                caseDefinitionStmt((DefinitionStmt)s);
            else
            if(s instanceof ReturnStmt)
                caseReturnStmt((ReturnStmt)s);
            else
            if(s instanceof InvokeStmt)
                caseInvokeStmt((InvokeStmt)s);
            else
            if(s instanceof ThrowStmt)
                caseThrowStmt((ThrowStmt)s);
            else
                caseStmt(s);
        }

        ASTCondition condition = node.get_Condition();
        condition.apply(this);
        for(Iterator iterator1 = node.getUpdate().iterator(); iterator1.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator1.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DefinitionStmt)
                caseDefinitionStmt((DefinitionStmt)s);
            else
            if(s instanceof ReturnStmt)
                caseReturnStmt((ReturnStmt)s);
            else
            if(s instanceof InvokeStmt)
                caseInvokeStmt((InvokeStmt)s);
            else
            if(s instanceof ThrowStmt)
                caseThrowStmt((ThrowStmt)s);
            else
                caseStmt(s);
        }

        normalRetrieving(node);
        outASTForLoopNode(node);
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        if(verbose)
            System.out.println("inASTDoWhileNode");
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        if(verbose)
            System.out.println("outASTDoWhileNode");
    }

    public void caseASTDoWhileNode(ASTDoWhileNode node)
    {
        inASTDoWhileNode(node);
        ASTCondition condition = node.get_Condition();
        condition.apply(this);
        normalRetrieving(node);
        outASTDoWhileNode(node);
    }

    public void inASTTryNode(ASTTryNode node)
    {
        if(verbose)
            System.out.println("inASTTryNode");
    }

    public void outASTTryNode(ASTTryNode node)
    {
        if(verbose)
            System.out.println("outASTTryNode");
    }

    public void caseASTTryNode(ASTTryNode node)
    {
        inASTTryNode(node);
        List tryBody = node.get_TryBody();
        for(Iterator it = tryBody.iterator(); it.hasNext(); ((ASTNode)it.next()).apply(this));
        Map exceptionMap = node.get_ExceptionMap();
        Map paramMap = node.get_ParamMap();
        List catchList = node.get_CatchList();
        Iterator itBody = null;
        for(Iterator it = catchList.iterator(); it.hasNext();)
        {
            soot.dava.internal.AST.ASTTryNode.container catchBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
            SootClass sootClass = (SootClass)exceptionMap.get(catchBody);
            Type type = sootClass.getType();
            caseType(type);
            Local local = (Local)paramMap.get(catchBody);
            decideCaseExprOrRef(local);
            List body = (List)catchBody.o;
            itBody = body.iterator();
            while(itBody.hasNext()) 
                ((ASTNode)itBody.next()).apply(this);
        }

        outASTTryNode(node);
    }

    public void inASTUnaryCondition(ASTUnaryCondition uc)
    {
        if(verbose)
            System.out.println("inASTUnaryCondition");
    }

    public void outASTUnaryCondition(ASTUnaryCondition uc)
    {
        if(verbose)
            System.out.println("outASTUnaryCondition");
    }

    public void caseASTUnaryCondition(ASTUnaryCondition uc)
    {
        inASTUnaryCondition(uc);
        decideCaseExprOrRef(uc.getValue());
        outASTUnaryCondition(uc);
    }

    public void inASTBinaryCondition(ASTBinaryCondition bc)
    {
        if(verbose)
            System.out.println("inASTBinaryCondition");
    }

    public void outASTBinaryCondition(ASTBinaryCondition bc)
    {
        if(verbose)
            System.out.println("outASTBinaryCondition");
    }

    public void caseASTBinaryCondition(ASTBinaryCondition bc)
    {
        inASTBinaryCondition(bc);
        soot.jimple.ConditionExpr condition = bc.getConditionExpr();
        decideCaseExprOrRef(condition);
        outASTBinaryCondition(bc);
    }

    public void inASTAndCondition(ASTAndCondition ac)
    {
        if(verbose)
            System.out.println("inASTAndCondition");
    }

    public void outASTAndCondition(ASTAndCondition ac)
    {
        if(verbose)
            System.out.println("outASTAndCondition");
    }

    public void caseASTAndCondition(ASTAndCondition ac)
    {
        inASTAndCondition(ac);
        ac.getLeftOp().apply(this);
        ac.getRightOp().apply(this);
        outASTAndCondition(ac);
    }

    public void inASTOrCondition(ASTOrCondition oc)
    {
        if(verbose)
            System.out.println("inASTOrCondition");
    }

    public void outASTOrCondition(ASTOrCondition oc)
    {
        if(verbose)
            System.out.println("outASTOrCondition");
    }

    public void caseASTOrCondition(ASTOrCondition oc)
    {
        inASTOrCondition(oc);
        oc.getLeftOp().apply(this);
        oc.getRightOp().apply(this);
        outASTOrCondition(oc);
    }

    public void inType(Type t)
    {
        if(verbose)
            System.out.println("inType");
    }

    public void outType(Type t)
    {
        if(verbose)
            System.out.println("outType");
    }

    public void caseType(Type t)
    {
        inType(t);
        outType(t);
    }

    public void normalRetrieving(ASTNode node)
    {
        for(Iterator sbit = node.get_SubBodies().iterator(); sbit.hasNext();)
        {
            Object subBody = sbit.next();
            Iterator it = ((List)subBody).iterator();
            while(it.hasNext()) 
            {
                ASTNode temp = (ASTNode)it.next();
                temp.apply(this);
            }
        }

    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        if(verbose)
            System.out.println("inASTStatementSequenceNode");
    }

    public void outASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        if(verbose)
            System.out.println("outASTStatementSequenceNode");
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        inASTStatementSequenceNode(node);
        for(Iterator iterator = node.getStatements().iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DefinitionStmt)
                caseDefinitionStmt((DefinitionStmt)s);
            else
            if(s instanceof ReturnStmt)
                caseReturnStmt((ReturnStmt)s);
            else
            if(s instanceof InvokeStmt)
                caseInvokeStmt((InvokeStmt)s);
            else
            if(s instanceof ThrowStmt)
                caseThrowStmt((ThrowStmt)s);
            else
            if(s instanceof DVariableDeclarationStmt)
                caseDVariableDeclarationStmt((DVariableDeclarationStmt)s);
            else
                caseStmt(s);
        }

        outASTStatementSequenceNode(node);
    }

    public void inDefinitionStmt(DefinitionStmt s)
    {
        if(verbose)
            System.out.println((new StringBuilder()).append("inDefinitionStmt").append(s).toString());
    }

    public void outDefinitionStmt(DefinitionStmt s)
    {
        if(verbose)
            System.out.println("outDefinitionStmt");
    }

    public void caseDefinitionStmt(DefinitionStmt s)
    {
        inDefinitionStmt(s);
        caseExprOrRefValueBox(s.getRightOpBox());
        caseExprOrRefValueBox(s.getLeftOpBox());
        outDefinitionStmt(s);
    }

    public void inReturnStmt(ReturnStmt s)
    {
        if(verbose)
            System.out.println("inReturnStmt");
    }

    public void outReturnStmt(ReturnStmt s)
    {
        if(verbose)
            System.out.println("outReturnStmt");
    }

    public void caseReturnStmt(ReturnStmt s)
    {
        inReturnStmt(s);
        caseExprOrRefValueBox(s.getOpBox());
        outReturnStmt(s);
    }

    public void inInvokeStmt(InvokeStmt s)
    {
        if(verbose)
            System.out.println("inInvokeStmt");
    }

    public void outInvokeStmt(InvokeStmt s)
    {
        if(verbose)
            System.out.println("outInvokeStmt");
    }

    public void caseInvokeStmt(InvokeStmt s)
    {
        inInvokeStmt(s);
        caseExprOrRefValueBox(s.getInvokeExprBox());
        outInvokeStmt(s);
    }

    public void inThrowStmt(ThrowStmt s)
    {
        if(verbose)
            System.out.println("\n\ninThrowStmt\n\n");
    }

    public void outThrowStmt(ThrowStmt s)
    {
        if(verbose)
            System.out.println("outThrowStmt");
    }

    public void caseThrowStmt(ThrowStmt s)
    {
        inThrowStmt(s);
        caseExprOrRefValueBox(s.getOpBox());
        outThrowStmt(s);
    }

    public void inDVariableDeclarationStmt(DVariableDeclarationStmt s)
    {
        if(verbose)
            System.out.println((new StringBuilder()).append("\n\ninDVariableDeclarationStmt\n\n").append(s).toString());
    }

    public void outDVariableDeclarationStmt(DVariableDeclarationStmt s)
    {
        if(verbose)
            System.out.println("outDVariableDeclarationStmt");
    }

    public void caseDVariableDeclarationStmt(DVariableDeclarationStmt s)
    {
        inDVariableDeclarationStmt(s);
        Type type = s.getType();
        caseType(type);
        List listDeclared = s.getDeclarations();
        Local declared;
        for(Iterator it = listDeclared.iterator(); it.hasNext(); decideCaseExprOrRef(declared))
            declared = (Local)it.next();

        outDVariableDeclarationStmt(s);
    }

    public void inStmt(Stmt s)
    {
        if(verbose)
            System.out.println((new StringBuilder()).append("inStmt: ").append(s).toString());
    }

    public void outStmt(Stmt s)
    {
        if(verbose)
            System.out.println("outStmt");
    }

    public void caseStmt(Stmt s)
    {
        inStmt(s);
        outStmt(s);
    }

    public void caseExprOrRefValueBox(ValueBox vb)
    {
        inExprOrRefValueBox(vb);
        decideCaseExprOrRef(vb.getValue());
        outExprOrRefValueBox(vb);
    }

    public void inExprOrRefValueBox(ValueBox vb)
    {
        if(verbose)
            System.out.println((new StringBuilder()).append("inExprOrRefValueBox").append(vb).toString());
    }

    public void outExprOrRefValueBox(ValueBox vb)
    {
        if(verbose)
            System.out.println((new StringBuilder()).append("outExprOrRefValueBox").append(vb).toString());
    }

    public void decideCaseExprOrRef(Value v)
    {
        if(v instanceof Expr)
            caseExpr((Expr)v);
        else
        if(v instanceof Ref)
            caseRef((Ref)v);
        else
            caseValue(v);
    }

    public void inValue(Value v)
    {
        if(verbose)
        {
            System.out.println((new StringBuilder()).append("inValue").append(v).toString());
            if(v instanceof DThisRef)
                System.out.println("DTHISREF.................");
            else
            if(v instanceof Immediate)
            {
                System.out.println("\tIMMEDIATE");
                if(v instanceof JimpleLocal)
                    System.out.println((new StringBuilder()).append("\t\tJimpleLocal....................").append(v).toString());
                else
                if(v instanceof Constant)
                {
                    System.out.println("\t\tconstant....................");
                    if(v instanceof IntConstant)
                        System.out.println("\t\t INTconstant....................");
                } else
                if(v instanceof BafLocal)
                    System.out.println("\t\tBafLocal....................");
                else
                    System.out.println("\t\telse!!!!!!!!!!!!");
            } else
            {
                System.out.println("NEITHER................");
            }
        }
    }

    public void outValue(Value v)
    {
        if(verbose)
            System.out.println("outValue");
    }

    public void caseValue(Value v)
    {
        inValue(v);
        outValue(v);
    }

    public void inExpr(Expr e)
    {
        if(verbose)
            System.out.println("inExpr");
    }

    public void outExpr(Expr e)
    {
        if(verbose)
            System.out.println("outExpr");
    }

    public void caseExpr(Expr e)
    {
        inExpr(e);
        decideCaseExpr(e);
        outExpr(e);
    }

    public void inRef(Ref r)
    {
        if(verbose)
            System.out.println("inRef");
    }

    public void outRef(Ref r)
    {
        if(verbose)
            System.out.println("outRef");
    }

    public void caseRef(Ref r)
    {
        inRef(r);
        decideCaseRef(r);
        outRef(r);
    }

    public void decideCaseExpr(Expr e)
    {
        if(e instanceof BinopExpr)
            caseBinopExpr((BinopExpr)e);
        else
        if(e instanceof UnopExpr)
            caseUnopExpr((UnopExpr)e);
        else
        if(e instanceof NewArrayExpr)
            caseNewArrayExpr((NewArrayExpr)e);
        else
        if(e instanceof NewMultiArrayExpr)
            caseNewMultiArrayExpr((NewMultiArrayExpr)e);
        else
        if(e instanceof InstanceOfExpr)
            caseInstanceOfExpr((InstanceOfExpr)e);
        else
        if(e instanceof InvokeExpr)
            caseInvokeExpr((InvokeExpr)e);
        else
        if(e instanceof CastExpr)
            caseCastExpr((CastExpr)e);
    }

    public void inBinopExpr(BinopExpr be)
    {
        if(verbose)
            System.out.println("inBinopExpr");
    }

    public void outBinopExpr(BinopExpr be)
    {
        if(verbose)
            System.out.println("outBinopExpr");
    }

    public void caseBinopExpr(BinopExpr be)
    {
        inBinopExpr(be);
        caseExprOrRefValueBox(be.getOp1Box());
        caseExprOrRefValueBox(be.getOp2Box());
        outBinopExpr(be);
    }

    public void inUnopExpr(UnopExpr ue)
    {
        if(verbose)
            System.out.println("inUnopExpr");
    }

    public void outUnopExpr(UnopExpr ue)
    {
        if(verbose)
            System.out.println("outUnopExpr");
    }

    public void caseUnopExpr(UnopExpr ue)
    {
        inUnopExpr(ue);
        caseExprOrRefValueBox(ue.getOpBox());
        outUnopExpr(ue);
    }

    public void inNewArrayExpr(NewArrayExpr nae)
    {
        if(verbose)
            System.out.println("inNewArrayExpr");
    }

    public void outNewArrayExpr(NewArrayExpr nae)
    {
        if(verbose)
            System.out.println("outNewArrayExpr");
    }

    public void caseNewArrayExpr(NewArrayExpr nae)
    {
        inNewArrayExpr(nae);
        caseExprOrRefValueBox(nae.getSizeBox());
        outNewArrayExpr(nae);
    }

    public void inNewMultiArrayExpr(NewMultiArrayExpr nmae)
    {
        if(verbose)
            System.out.println("inNewMultiArrayExpr");
    }

    public void outNewMultiArrayExpr(NewMultiArrayExpr nmae)
    {
        if(verbose)
            System.out.println("outNewMultiArrayExpr");
    }

    public void caseNewMultiArrayExpr(NewMultiArrayExpr nmae)
    {
        inNewMultiArrayExpr(nmae);
        for(int i = 0; i < nmae.getSizeCount(); i++)
            caseExprOrRefValueBox(nmae.getSizeBox(i));

        outNewMultiArrayExpr(nmae);
    }

    public void inInstanceOfExpr(InstanceOfExpr ioe)
    {
        if(verbose)
            System.out.println("inInstanceOfExpr");
    }

    public void outInstanceOfExpr(InstanceOfExpr ioe)
    {
        if(verbose)
            System.out.println("outInstanceOfExpr");
    }

    public void caseInstanceOfExpr(InstanceOfExpr ioe)
    {
        inInstanceOfExpr(ioe);
        caseExprOrRefValueBox(ioe.getOpBox());
        outInstanceOfExpr(ioe);
    }

    public void inInvokeExpr(InvokeExpr ie)
    {
        if(verbose)
            System.out.println("inInvokeExpr");
    }

    public void outInvokeExpr(InvokeExpr ie)
    {
        if(verbose)
            System.out.println("outInvokeExpr");
    }

    public void caseInvokeExpr(InvokeExpr ie)
    {
        inInvokeExpr(ie);
        for(int i = 0; i < ie.getArgCount(); i++)
            caseExprOrRefValueBox(ie.getArgBox(i));

        if(ie instanceof InstanceInvokeExpr)
            caseInstanceInvokeExpr((InstanceInvokeExpr)ie);
        outInvokeExpr(ie);
    }

    public void inInstanceInvokeExpr(InstanceInvokeExpr iie)
    {
        if(verbose)
            System.out.println("inInstanceInvokeExpr");
    }

    public void outInstanceInvokeExpr(InstanceInvokeExpr iie)
    {
        if(verbose)
            System.out.println("outInstanceInvokeExpr");
    }

    public void caseInstanceInvokeExpr(InstanceInvokeExpr iie)
    {
        inInstanceInvokeExpr(iie);
        caseExprOrRefValueBox(iie.getBaseBox());
        outInstanceInvokeExpr(iie);
    }

    public void inCastExpr(CastExpr ce)
    {
        if(verbose)
            System.out.println("inCastExpr");
    }

    public void outCastExpr(CastExpr ce)
    {
        if(verbose)
            System.out.println("outCastExpr");
    }

    public void caseCastExpr(CastExpr ce)
    {
        inCastExpr(ce);
        Type type = ce.getCastType();
        caseType(type);
        caseExprOrRefValueBox(ce.getOpBox());
        outCastExpr(ce);
    }

    public void decideCaseRef(Ref r)
    {
        if(r instanceof ArrayRef)
            caseArrayRef((ArrayRef)r);
        else
        if(r instanceof InstanceFieldRef)
            caseInstanceFieldRef((InstanceFieldRef)r);
        else
        if(r instanceof StaticFieldRef)
            caseStaticFieldRef((StaticFieldRef)r);
    }

    public void inArrayRef(ArrayRef ar)
    {
        if(verbose)
            System.out.println("inArrayRef");
    }

    public void outArrayRef(ArrayRef ar)
    {
        if(verbose)
            System.out.println("outArrayRef");
    }

    public void caseArrayRef(ArrayRef ar)
    {
        inArrayRef(ar);
        caseExprOrRefValueBox(ar.getBaseBox());
        caseExprOrRefValueBox(ar.getIndexBox());
        outArrayRef(ar);
    }

    public void inInstanceFieldRef(InstanceFieldRef ifr)
    {
        if(verbose)
        {
            System.out.println("inInstanceFieldRef");
            if(ifr instanceof DInstanceFieldRef)
                System.out.println("...........DINSTANCEFIELDREF");
        }
    }

    public void outInstanceFieldRef(InstanceFieldRef ifr)
    {
        if(verbose)
            System.out.println("outInstanceFieldRef");
    }

    public void caseInstanceFieldRef(InstanceFieldRef ifr)
    {
        inInstanceFieldRef(ifr);
        caseExprOrRefValueBox(ifr.getBaseBox());
        outInstanceFieldRef(ifr);
    }

    public void inStaticFieldRef(StaticFieldRef sfr)
    {
        if(verbose)
            System.out.println("inStaticFieldRef");
    }

    public void outStaticFieldRef(StaticFieldRef sfr)
    {
        if(verbose)
            System.out.println("outStaticFieldRef");
    }

    public void caseStaticFieldRef(StaticFieldRef sfr)
    {
        inStaticFieldRef(sfr);
        outStaticFieldRef(sfr);
    }

    public void debug(String className, String methodName, String debug)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Analysis").append(className).append("..Method:").append(methodName).append("    DEBUG: ").append(debug).toString());
    }

    public boolean DEBUG;
    boolean verbose;
}
