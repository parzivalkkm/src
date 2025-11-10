// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SkeletonExtractorWalker.java

package soot.jimple.parser;

import java.util.*;
import soot.*;
import soot.jimple.parser.node.AFile;
import soot.jimple.parser.node.AMethodMember;
import soot.jimple.parser.node.AThrowsClause;
import soot.jimple.parser.node.PClassName;
import soot.jimple.parser.node.PExtendsClause;
import soot.jimple.parser.node.PFileBody;
import soot.jimple.parser.node.PFileType;
import soot.jimple.parser.node.PImplementsClause;
import soot.jimple.parser.node.PModifier;
import soot.jimple.parser.node.PName;
import soot.jimple.parser.node.PParameterList;
import soot.jimple.parser.node.PThrowsClause;
import soot.jimple.parser.node.PType;
import soot.jimple.parser.node.TLParen;
import soot.jimple.parser.node.TRParen;

// Referenced classes of package soot.jimple.parser:
//            Walker

public class SkeletonExtractorWalker extends Walker
{

    public SkeletonExtractorWalker(SootResolver aResolver, SootClass aSootClass)
    {
        super(aSootClass, aResolver);
    }

    public SkeletonExtractorWalker(SootResolver aResolver)
    {
        super(aResolver);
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
        if(mSootClass == null)
        {
            mSootClass = new SootClass(className);
            mSootClass.setResolvingLevel(2);
        } else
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
        List implementsList = null;
        String superClass = null;
        String classType = null;
        if(node.getImplementsClause() != null)
            implementsList = (List)mProductions.removeLast();
        if(node.getExtendsClause() != null)
            superClass = (String)mProductions.removeLast();
        classType = (String)mProductions.removeLast();
        int modifierFlags = processModifiers(node.getModifier());
        if(classType.equals("interface"))
            modifierFlags |= 0x200;
        mSootClass.setModifiers(modifierFlags);
        if(superClass != null)
            mSootClass.setSuperclass(mResolver.makeClassRef(superClass));
        if(implementsList != null)
        {
            SootClass interfaceClass;
            for(Iterator implIt = implementsList.iterator(); implIt.hasNext(); mSootClass.addInterface(interfaceClass))
                interfaceClass = mResolver.makeClassRef((String)implIt.next());

        }
        mProductions.addLast(mSootClass);
    }

    public void caseAMethodMember(AMethodMember node)
    {
        inAMethodMember(node);
        Object temp[] = node.getModifier().toArray();
        Object aobj[] = temp;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object element = aobj[j];
            ((PModifier)element).apply(this);
        }

        if(node.getType() != null)
            node.getType().apply(this);
        if(node.getName() != null)
            node.getName().apply(this);
        if(node.getLParen() != null)
            node.getLParen().apply(this);
        if(node.getParameterList() != null)
            node.getParameterList().apply(this);
        if(node.getRParen() != null)
            node.getRParen().apply(this);
        if(node.getThrowsClause() != null)
            node.getThrowsClause().apply(this);
        outAMethodMember(node);
    }

    public void outAMethodMember(AMethodMember node)
    {
        int modifier = 0;
        List parameterList = null;
        List throwsClause = null;
        if(node.getThrowsClause() != null)
            throwsClause = (List)mProductions.removeLast();
        if(node.getParameterList() != null)
            parameterList = (List)mProductions.removeLast();
        else
            parameterList = new ArrayList();
        Object o = mProductions.removeLast();
        String name = (String)o;
        Type type = (Type)mProductions.removeLast();
        modifier = processModifiers(node.getModifier());
        SootMethod method;
        if(throwsClause != null)
            method = Scene.v().makeSootMethod(name, parameterList, type, modifier, throwsClause);
        else
            method = Scene.v().makeSootMethod(name, parameterList, type, modifier);
        mSootClass.addMethod(method);
    }

    public void outAThrowsClause(AThrowsClause node)
    {
        List l = (List)mProductions.removeLast();
        Iterator it = l.iterator();
        List exceptionClasses = new ArrayList(l.size());
        String className;
        for(; it.hasNext(); exceptionClasses.add(mResolver.makeClassRef(className)))
            className = (String)it.next();

        mProductions.addLast(exceptionClasses);
    }
}
