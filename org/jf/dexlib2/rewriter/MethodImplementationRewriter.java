// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodImplementationRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.List;
import org.jf.dexlib2.iface.MethodImplementation;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class MethodImplementationRewriter
    implements Rewriter
{
    protected class RewrittenMethodImplementation
        implements MethodImplementation
    {

        public int getRegisterCount()
        {
            return methodImplementation.getRegisterCount();
        }

        public Iterable getInstructions()
        {
            return RewriterUtils.rewriteIterable(rewriters.getInstructionRewriter(), methodImplementation.getInstructions());
        }

        public List getTryBlocks()
        {
            return RewriterUtils.rewriteList(rewriters.getTryBlockRewriter(), methodImplementation.getTryBlocks());
        }

        public Iterable getDebugItems()
        {
            return RewriterUtils.rewriteIterable(rewriters.getDebugItemRewriter(), methodImplementation.getDebugItems());
        }

        protected MethodImplementation methodImplementation;
        final MethodImplementationRewriter this$0;

        public RewrittenMethodImplementation(MethodImplementation methodImplementation)
        {
            this.this$0 = MethodImplementationRewriter.this;
            super();
            this.methodImplementation = methodImplementation;
        }
    }


    public MethodImplementationRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public MethodImplementation rewrite(MethodImplementation methodImplementation)
    {
        return new RewrittenMethodImplementation(methodImplementation);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((MethodImplementation)obj);
    }

    protected final Rewriters rewriters;
}
