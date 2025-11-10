// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorCallChecker.java

package polyglot.visit;

import java.util.HashMap;
import java.util.Map;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.visit:
//            ContextVisitor, NodeVisitor

public class ConstructorCallChecker extends ContextVisitor
{

    public ConstructorCallChecker(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
        constructorInvocations = new HashMap();
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
label0:
        {
            if(!(n instanceof ConstructorCall))
                break label0;
            ConstructorCall cc = (ConstructorCall)n;
            if(cc.kind() != ConstructorCall.THIS)
                break label0;
            Context ctxt = context();
            if(!(ctxt.currentCode() instanceof ConstructorInstance))
                throw new InternalCompilerError("Constructor call occurring in a non-constructor.", cc.position());
            ConstructorInstance srcCI = (ConstructorInstance)ctxt.currentCode();
            ConstructorInstance destCI = cc.constructorInstance();
            constructorInvocations.put(srcCI, destCI);
            do
            {
                if(destCI == null)
                    break label0;
                destCI = (ConstructorInstance)constructorInvocations.get(destCI);
            } while(destCI == null || !srcCI.equals(destCI));
            throw new SemanticException("Recursive constructor invocation.", cc.position());
        }
        return this;
    }

    protected Map constructorInvocations;
}
