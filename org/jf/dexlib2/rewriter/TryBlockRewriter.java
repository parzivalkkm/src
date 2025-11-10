// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryBlockRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.List;
import org.jf.dexlib2.base.BaseTryBlock;
import org.jf.dexlib2.iface.TryBlock;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class TryBlockRewriter
    implements Rewriter
{
    protected class RewrittenTryBlock extends BaseTryBlock
    {

        public int getStartCodeAddress()
        {
            return tryBlock.getStartCodeAddress();
        }

        public int getCodeUnitCount()
        {
            return tryBlock.getCodeUnitCount();
        }

        public List getExceptionHandlers()
        {
            return RewriterUtils.rewriteList(rewriters.getExceptionHandlerRewriter(), tryBlock.getExceptionHandlers());
        }

        protected TryBlock tryBlock;
        final TryBlockRewriter this$0;

        public RewrittenTryBlock(TryBlock tryBlock)
        {
            this.this$0 = TryBlockRewriter.this;
            super();
            this.tryBlock = tryBlock;
        }
    }


    public TryBlockRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public TryBlock rewrite(TryBlock tryBlock)
    {
        return new RewrittenTryBlock(tryBlock);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((TryBlock)obj);
    }

    protected final Rewriters rewriters;
}
