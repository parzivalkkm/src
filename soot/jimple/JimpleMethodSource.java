// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleMethodSource.java

package soot.jimple;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.parser.JimpleAST;
import soot.options.Options;

// Referenced classes of package soot.jimple:
//            JimpleBody

public class JimpleMethodSource
    implements MethodSource
{

    public JimpleMethodSource(JimpleAST aJimpleAST)
    {
        mJimpleAST = aJimpleAST;
    }

    public Body getBody(SootMethod m, String phaseName)
    {
        JimpleBody jb = (JimpleBody)mJimpleAST.getBody(m);
        if(jb == null)
            throw new RuntimeException((new StringBuilder()).append("Could not load body for method ").append(m.getSignature()).toString());
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(m.getName()).append("] Retrieving JimpleBody from AST...").toString());
        PackManager.v().getPack("jb").apply(jb);
        return jb;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/JimpleMethodSource);
    JimpleAST mJimpleAST;

}
