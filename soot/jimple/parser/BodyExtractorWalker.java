// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BodyExtractorWalker.java

package soot.jimple.parser;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.JimpleBody;
import soot.jimple.parser.node.AFieldMember;
import soot.jimple.parser.node.AFile;
import soot.jimple.parser.node.AFullMethodBody;
import soot.jimple.parser.node.AMethodMember;
import soot.jimple.parser.node.PClassName;
import soot.jimple.parser.node.PExtendsClause;
import soot.jimple.parser.node.PFileBody;
import soot.jimple.parser.node.PFileType;
import soot.jimple.parser.node.PImplementsClause;
import soot.jimple.parser.node.PModifier;
import soot.options.Options;

// Referenced classes of package soot.jimple.parser:
//            Walker

public class BodyExtractorWalker extends Walker
{

    public BodyExtractorWalker(SootClass sc, SootResolver resolver, Map methodToParsedBodyMap)
    {
        super(sc, resolver);
        this.methodToParsedBodyMap = methodToParsedBodyMap;
    }

    public void caseAFile(AFile node)
    {
        inAFile(node);
        Object temp[] = node.getModifier().toArray();
        Object aobj[] = temp;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object element = aobj[j];
            ((PModifier)element).apply(this);
        }

        if(node.getFileType() != null)
            node.getFileType().apply(this);
        if(node.getClassName() != null)
            node.getClassName().apply(this);
        String className = (String)mProductions.removeLast();
        if(!className.equals(mSootClass.getName()))
            throw new RuntimeException((new StringBuilder()).append("expected:  ").append(className).append(", but got: ").append(mSootClass.getName()).toString());
        if(node.getExtendsClause() != null)
            node.getExtendsClause().apply(this);
        if(node.getImplementsClause() != null)
            node.getImplementsClause().apply(this);
        if(node.getFileBody() != null)
            node.getFileBody().apply(this);
        outAFile(node);
    }

    public void outAFile(AFile node)
    {
        if(node.getImplementsClause() != null)
            mProductions.removeLast();
        if(node.getExtendsClause() != null)
            mProductions.removeLast();
        mProductions.removeLast();
        mProductions.addLast(mSootClass);
    }

    public void outAFieldMember(AFieldMember node)
    {
        mProductions.removeLast();
        mProductions.removeLast();
    }

    public void outAMethodMember(AMethodMember node)
    {
        List parameterList = new ArrayList();
        List throwsClause = null;
        JimpleBody methodBody = null;
        if(node.getMethodBody() instanceof AFullMethodBody)
            methodBody = (JimpleBody)mProductions.removeLast();
        if(node.getThrowsClause() != null)
            throwsClause = (List)mProductions.removeLast();
        if(node.getParameterList() != null)
            parameterList = (List)mProductions.removeLast();
        String name = (String)mProductions.removeLast();
        Type type = (Type)mProductions.removeLast();
        SootMethod sm = mSootClass.getMethodUnsafe(SootMethod.getSubSignature(name, parameterList, type));
        if(sm != null)
        {
            if(Options.v().verbose())
                logger.debug((new StringBuilder()).append("[Jimple parser] ").append(SootMethod.getSubSignature(name, parameterList, type)).toString());
        } else
        {
            logger.debug((new StringBuilder()).append("[!!! Couldn't parse !!] ").append(SootMethod.getSubSignature(name, parameterList, type)).toString());
            logger.debug("[!] Methods in class are:");
            SootMethod next;
            for(Iterator iterator = mSootClass.getMethods().iterator(); iterator.hasNext(); logger.debug((new StringBuilder()).append("").append(next.getSubSignature()).toString()))
                next = (SootMethod)iterator.next();

        }
        if(sm.isConcrete() && methodBody != null)
        {
            if(Options.v().verbose())
                logger.debug((new StringBuilder()).append("[Parsed] ").append(sm.getDeclaration()).toString());
            methodBody.setMethod(sm);
            methodToParsedBodyMap.put(sm, methodBody);
        } else
        if(node.getMethodBody() instanceof AFullMethodBody)
        {
            if(sm.isPhantom() && Options.v().verbose())
                logger.debug("[jimple parser] phantom method!");
            throw new RuntimeException((new StringBuilder()).append("Impossible: !concrete => ! instanceof ").append(sm.getName()).toString());
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/parser/BodyExtractorWalker);
    Map methodToParsedBodyMap;

}
