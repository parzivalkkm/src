// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexRewriter.java

package org.jf.dexlib2.rewriter;


// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriters, RewriterModule, Rewriter

public class DexRewriter
    implements Rewriters
{

    public DexRewriter(RewriterModule module)
    {
        dexFileRewriter = module.getDexFileRewriter(this);
        classDefRewriter = module.getClassDefRewriter(this);
        fieldRewriter = module.getFieldRewriter(this);
        methodRewriter = module.getMethodRewriter(this);
        methodParameterRewriter = module.getMethodParameterRewriter(this);
        methodImplementationRewriter = module.getMethodImplementationRewriter(this);
        instructionRewriter = module.getInstructionRewriter(this);
        tryBlockRewriter = module.getTryBlockRewriter(this);
        exceptionHandlerRewriter = module.getExceptionHandlerRewriter(this);
        debugItemRewriter = module.getDebugItemRewriter(this);
        typeRewriter = module.getTypeRewriter(this);
        fieldReferenceRewriter = module.getFieldReferenceRewriter(this);
        methodReferenceRewriter = module.getMethodReferenceRewriter(this);
        annotationRewriter = module.getAnnotationRewriter(this);
        annotationElementRewriter = module.getAnnotationElementRewriter(this);
        encodedValueRewriter = module.getEncodedValueRewriter(this);
    }

    public Rewriter getDexFileRewriter()
    {
        return dexFileRewriter;
    }

    public Rewriter getClassDefRewriter()
    {
        return classDefRewriter;
    }

    public Rewriter getFieldRewriter()
    {
        return fieldRewriter;
    }

    public Rewriter getMethodRewriter()
    {
        return methodRewriter;
    }

    public Rewriter getMethodParameterRewriter()
    {
        return methodParameterRewriter;
    }

    public Rewriter getMethodImplementationRewriter()
    {
        return methodImplementationRewriter;
    }

    public Rewriter getInstructionRewriter()
    {
        return instructionRewriter;
    }

    public Rewriter getTryBlockRewriter()
    {
        return tryBlockRewriter;
    }

    public Rewriter getExceptionHandlerRewriter()
    {
        return exceptionHandlerRewriter;
    }

    public Rewriter getDebugItemRewriter()
    {
        return debugItemRewriter;
    }

    public Rewriter getTypeRewriter()
    {
        return typeRewriter;
    }

    public Rewriter getFieldReferenceRewriter()
    {
        return fieldReferenceRewriter;
    }

    public Rewriter getMethodReferenceRewriter()
    {
        return methodReferenceRewriter;
    }

    public Rewriter getAnnotationRewriter()
    {
        return annotationRewriter;
    }

    public Rewriter getAnnotationElementRewriter()
    {
        return annotationElementRewriter;
    }

    public Rewriter getEncodedValueRewriter()
    {
        return encodedValueRewriter;
    }

    private final Rewriter dexFileRewriter;
    private final Rewriter classDefRewriter;
    private final Rewriter fieldRewriter;
    private final Rewriter methodRewriter;
    private final Rewriter methodParameterRewriter;
    private final Rewriter methodImplementationRewriter;
    private final Rewriter instructionRewriter;
    private final Rewriter tryBlockRewriter;
    private final Rewriter exceptionHandlerRewriter;
    private final Rewriter debugItemRewriter;
    private final Rewriter typeRewriter;
    private final Rewriter fieldReferenceRewriter;
    private final Rewriter methodReferenceRewriter;
    private final Rewriter annotationRewriter;
    private final Rewriter annotationElementRewriter;
    private final Rewriter encodedValueRewriter;
}
