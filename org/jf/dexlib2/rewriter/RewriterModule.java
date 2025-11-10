// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RewriterModule.java

package org.jf.dexlib2.rewriter;


// Referenced classes of package org.jf.dexlib2.rewriter:
//            DexFileRewriter, ClassDefRewriter, FieldRewriter, MethodRewriter, 
//            MethodParameterRewriter, MethodImplementationRewriter, InstructionRewriter, TryBlockRewriter, 
//            ExceptionHandlerRewriter, DebugItemRewriter, TypeRewriter, FieldReferenceRewriter, 
//            MethodReferenceRewriter, AnnotationRewriter, AnnotationElementRewriter, EncodedValueRewriter, 
//            Rewriters, Rewriter

public class RewriterModule
{

    public RewriterModule()
    {
    }

    public Rewriter getDexFileRewriter(Rewriters rewriters)
    {
        return new DexFileRewriter(rewriters);
    }

    public Rewriter getClassDefRewriter(Rewriters rewriters)
    {
        return new ClassDefRewriter(rewriters);
    }

    public Rewriter getFieldRewriter(Rewriters rewriters)
    {
        return new FieldRewriter(rewriters);
    }

    public Rewriter getMethodRewriter(Rewriters rewriters)
    {
        return new MethodRewriter(rewriters);
    }

    public Rewriter getMethodParameterRewriter(Rewriters rewriters)
    {
        return new MethodParameterRewriter(rewriters);
    }

    public Rewriter getMethodImplementationRewriter(Rewriters rewriters)
    {
        return new MethodImplementationRewriter(rewriters);
    }

    public Rewriter getInstructionRewriter(Rewriters rewriters)
    {
        return new InstructionRewriter(rewriters);
    }

    public Rewriter getTryBlockRewriter(Rewriters rewriters)
    {
        return new TryBlockRewriter(rewriters);
    }

    public Rewriter getExceptionHandlerRewriter(Rewriters rewriters)
    {
        return new ExceptionHandlerRewriter(rewriters);
    }

    public Rewriter getDebugItemRewriter(Rewriters rewriters)
    {
        return new DebugItemRewriter(rewriters);
    }

    public Rewriter getTypeRewriter(Rewriters rewriters)
    {
        return new TypeRewriter();
    }

    public Rewriter getFieldReferenceRewriter(Rewriters rewriters)
    {
        return new FieldReferenceRewriter(rewriters);
    }

    public Rewriter getMethodReferenceRewriter(Rewriters rewriters)
    {
        return new MethodReferenceRewriter(rewriters);
    }

    public Rewriter getAnnotationRewriter(Rewriters rewriters)
    {
        return new AnnotationRewriter(rewriters);
    }

    public Rewriter getAnnotationElementRewriter(Rewriters rewriters)
    {
        return new AnnotationElementRewriter(rewriters);
    }

    public Rewriter getEncodedValueRewriter(Rewriters rewriters)
    {
        return new EncodedValueRewriter(rewriters);
    }
}
