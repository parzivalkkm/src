// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HeaderTranslator.java

package polyglot.visit;

import polyglot.ast.NodeFactory;
import polyglot.frontend.Job;
import polyglot.frontend.TargetFactory;
import polyglot.types.TypeSystem;

// Referenced classes of package polyglot.visit:
//            Translator

public class HeaderTranslator extends Translator
{

    public HeaderTranslator(Job job, TypeSystem ts, NodeFactory nf, TargetFactory tf)
    {
        super(job, ts, nf, tf);
    }

    public HeaderTranslator(Translator t)
    {
        super(t.job(), t.typeSystem(), t.nodeFactory(), t.targetFactory());
        context = t.context;
        appendSemicolon = t.appendSemicolon();
    }
}
