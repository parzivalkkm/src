// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleAST.java

package soot.jimple.parser;

import java.io.*;
import java.util.HashMap;
import java.util.Set;
import soot.*;
import soot.jimple.parser.lexer.Lexer;
import soot.jimple.parser.lexer.LexerException;
import soot.jimple.parser.node.Start;
import soot.jimple.parser.parser.Parser;
import soot.jimple.parser.parser.ParserException;

// Referenced classes of package soot.jimple.parser:
//            Walker, SkeletonExtractorWalker, CstPoolExtractor, BodyExtractorWalker

public class JimpleAST
{

    public JimpleAST(InputStream aJIS)
        throws ParserException, LexerException, IOException
    {
        mTree = null;
        methodToParsedBodyMap = null;
        Parser p = new Parser(new Lexer(new PushbackReader(new BufferedReader(new InputStreamReader(aJIS)), 1024)));
        mTree = p.parse();
    }

    public SootClass createSootClass()
    {
        Walker w = new Walker(SootResolver.v());
        mTree.apply(w);
        return w.getSootClass();
    }

    public void getSkeleton(SootClass sc)
    {
        Walker w = new SkeletonExtractorWalker(SootResolver.v(), sc);
        mTree.apply(w);
    }

    public Body getBody(SootMethod m)
    {
        if(methodToParsedBodyMap == null)
            synchronized(this)
            {
                if(methodToParsedBodyMap == null)
                    stashBodiesForClass(m.getDeclaringClass());
            }
        return (Body)methodToParsedBodyMap.get(m);
    }

    public Set getCstPool()
    {
        CstPoolExtractor cpe = new CstPoolExtractor(mTree);
        return cpe.getCstPool();
    }

    public SootResolver getResolver()
    {
        return SootResolver.v();
    }

    private void stashBodiesForClass(SootClass sc)
    {
        HashMap methodToBodyMap = new HashMap();
        Walker w = new BodyExtractorWalker(sc, SootResolver.v(), methodToBodyMap);
        boolean oldPhantomValue = Scene.v().getPhantomRefs();
        Scene.v().setPhantomRefs(true);
        mTree.apply(w);
        Scene.v().setPhantomRefs(oldPhantomValue);
        methodToParsedBodyMap = methodToBodyMap;
    }

    private Start mTree;
    private HashMap methodToParsedBodyMap;
}
