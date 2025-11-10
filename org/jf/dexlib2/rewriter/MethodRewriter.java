// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.List;
import java.util.Set;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.iface.reference.MethodReference;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class MethodRewriter
    implements Rewriter
{
    protected class RewrittenMethod extends BaseMethodReference
        implements Method
    {

        public String getDefiningClass()
        {
            return ((MethodReference)rewriters.getMethodReferenceRewriter().rewrite(method)).getDefiningClass();
        }

        public String getName()
        {
            return ((MethodReference)rewriters.getMethodReferenceRewriter().rewrite(method)).getName();
        }

        public List getParameterTypes()
        {
            return ((MethodReference)rewriters.getMethodReferenceRewriter().rewrite(method)).getParameterTypes();
        }

        public List getParameters()
        {
            return RewriterUtils.rewriteList(rewriters.getMethodParameterRewriter(), method.getParameters());
        }

        public String getReturnType()
        {
            return ((MethodReference)rewriters.getMethodReferenceRewriter().rewrite(method)).getReturnType();
        }

        public int getAccessFlags()
        {
            return method.getAccessFlags();
        }

        public Set getAnnotations()
        {
            return RewriterUtils.rewriteSet(rewriters.getAnnotationRewriter(), method.getAnnotations());
        }

        public Set getHiddenApiRestrictions()
        {
            return method.getHiddenApiRestrictions();
        }

        public MethodImplementation getImplementation()
        {
            return (MethodImplementation)RewriterUtils.rewriteNullable(rewriters.getMethodImplementationRewriter(), method.getImplementation());
        }

        protected Method method;
        final MethodRewriter this$0;

        public RewrittenMethod(Method method)
        {
            this.this$0 = MethodRewriter.this;
            super();
            this.method = method;
        }
    }


    public MethodRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public Method rewrite(Method value)
    {
        return new RewrittenMethod(value);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((Method)obj);
    }

    protected final Rewriters rewriters;
}
