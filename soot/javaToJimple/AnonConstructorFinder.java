// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnonConstructorFinder.java

package soot.javaToJimple;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;
import polyglot.visit.ContextVisitor;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.javaToJimple:
//            InitialResolver

public class AnonConstructorFinder extends ContextVisitor
{

    public AnonConstructorFinder(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if((n instanceof New) && ((New)n).anonType() != null)
            try
            {
                List argTypes = new ArrayList();
                for(Iterator it = ((New)n).arguments().iterator(); it.hasNext(); argTypes.add(((Expr)it.next()).type()));
                polyglot.types.ConstructorInstance ci = typeSystem().findConstructor(((New)n).anonType().superType().toClass(), argTypes, ((New)n).anonType().superType().toClass());
                InitialResolver.v().addToAnonConstructorMap((New)n, ci);
            }
            catch(SemanticException e)
            {
                System.out.println(e.getMessage());
                logger.error(e.getMessage(), e);
            }
        return this;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/javaToJimple/AnonConstructorFinder);

}
