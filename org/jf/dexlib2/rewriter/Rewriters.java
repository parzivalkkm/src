// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rewriters.java

package org.jf.dexlib2.rewriter;


// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter

public interface Rewriters
{

    public abstract Rewriter getDexFileRewriter();

    public abstract Rewriter getClassDefRewriter();

    public abstract Rewriter getFieldRewriter();

    public abstract Rewriter getMethodRewriter();

    public abstract Rewriter getMethodParameterRewriter();

    public abstract Rewriter getMethodImplementationRewriter();

    public abstract Rewriter getInstructionRewriter();

    public abstract Rewriter getTryBlockRewriter();

    public abstract Rewriter getExceptionHandlerRewriter();

    public abstract Rewriter getDebugItemRewriter();

    public abstract Rewriter getTypeRewriter();

    public abstract Rewriter getFieldReferenceRewriter();

    public abstract Rewriter getMethodReferenceRewriter();

    public abstract Rewriter getAnnotationRewriter();

    public abstract Rewriter getAnnotationElementRewriter();

    public abstract Rewriter getEncodedValueRewriter();
}
