// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OutputPass.java

package polyglot.frontend;

import polyglot.util.InternalCompilerError;
import polyglot.visit.Translator;

// Referenced classes of package polyglot.frontend:
//            AbstractPass, Job, Pass

public class OutputPass extends AbstractPass
{

    public OutputPass(Pass.ID id, Job job, Translator translator)
    {
        super(id);
        this.job = job;
        this.translator = translator;
    }

    public boolean run()
    {
        polyglot.ast.Node ast = job.ast();
        if(ast == null)
            throw new InternalCompilerError("AST is null");
        else
            return translator.translate(ast);
    }

    protected Job job;
    protected Translator translator;
}
