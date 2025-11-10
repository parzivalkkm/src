// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionHandlerRewriter.java

package org.jf.dexlib2.rewriter;

import org.jf.dexlib2.base.BaseExceptionHandler;
import org.jf.dexlib2.iface.ExceptionHandler;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class ExceptionHandlerRewriter
    implements Rewriter
{
    protected class RewrittenExceptionHandler extends BaseExceptionHandler
    {

        public String getExceptionType()
        {
            return (String)RewriterUtils.rewriteNullable(rewriters.getTypeRewriter(), exceptionHandler.getExceptionType());
        }

        public int getHandlerCodeAddress()
        {
            return exceptionHandler.getHandlerCodeAddress();
        }

        protected ExceptionHandler exceptionHandler;
        final ExceptionHandlerRewriter this$0;

        public RewrittenExceptionHandler(ExceptionHandler exceptionHandler)
        {
            this.this$0 = ExceptionHandlerRewriter.this;
            super();
            this.exceptionHandler = exceptionHandler;
        }
    }


    public ExceptionHandlerRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public ExceptionHandler rewrite(ExceptionHandler value)
    {
        return new RewrittenExceptionHandler(value);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((ExceptionHandler)obj);
    }

    protected final Rewriters rewriters;
}
