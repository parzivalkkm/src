// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DavaStaticBlockCleaner.java

package soot.dava;

import java.util.List;
import soot.*;
import soot.dava.internal.AST.ASTMethodNode;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTStatementSequenceNode;
import soot.util.Chain;

// Referenced classes of package soot.dava:
//            DavaBody, MethodCallFinder

public class DavaStaticBlockCleaner
{

    public DavaStaticBlockCleaner(soot.Singletons.Global g)
    {
    }

    public static DavaStaticBlockCleaner v()
    {
        return G.v().soot_dava_DavaStaticBlockCleaner();
    }

    public void staticBlockInlining(SootClass sootClass)
    {
        this.sootClass = sootClass;
        if(!sootClass.declaresMethod("void <clinit>()"))
            return;
        SootMethod clinit = sootClass.getMethod("void <clinit>()");
        if(!clinit.hasActiveBody())
            throw new RuntimeException((new StringBuilder()).append("method ").append(clinit.getName()).append(" has no active body!").toString());
        Body clinitBody = clinit.getActiveBody();
        Chain units = ((DavaBody)clinitBody).getUnits();
        if(units.size() != 1)
            throw new RuntimeException("DavaBody AST doesn't have single root.");
        ASTNode AST = (ASTNode)units.getFirst();
        if(!(AST instanceof ASTMethodNode))
        {
            throw new RuntimeException("Starting node of DavaBody AST is not an ASTMethodNode");
        } else
        {
            AST.apply(new MethodCallFinder(this));
            return;
        }
    }

    public ASTMethodNode inline(SootMethod maybeInline)
    {
        if(sootClass != null && sootClass.declaresMethod(maybeInline.getSubSignature()) && Modifier.isStatic(maybeInline.getModifiers()))
        {
            if(!maybeInline.hasActiveBody())
                throw new RuntimeException((new StringBuilder()).append("method ").append(maybeInline.getName()).append(" has no active body!").toString());
            Body bod = maybeInline.getActiveBody();
            Chain units = ((DavaBody)bod).getUnits();
            if(units.size() != 1)
                throw new RuntimeException("DavaBody AST doesn't have single root.");
            ASTNode ASTtemp = (ASTNode)units.getFirst();
            if(!(ASTtemp instanceof ASTMethodNode))
                throw new RuntimeException("Starting node of DavaBody AST is not an ASTMethodNode");
            ASTMethodNode toReturn = (ASTMethodNode)ASTtemp;
            ASTStatementSequenceNode declarations = toReturn.getDeclarations();
            if(declarations.getStatements().size() == 0)
                return toReturn;
        }
        return null;
    }

    SootClass sootClass;
}
