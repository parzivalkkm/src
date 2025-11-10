// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrettyPrintPass.java

package polyglot.frontend;

import polyglot.util.CodeWriter;
import polyglot.visit.PrettyPrinter;

// Referenced classes of package polyglot.frontend:
//            AbstractPass, Job, Pass

public class PrettyPrintPass extends AbstractPass
{

    public PrettyPrintPass(Pass.ID id, Job job, CodeWriter w, PrettyPrinter pp)
    {
        super(id);
        this.job = job;
        this.pp = pp;
        this.w = w;
    }

    public boolean run()
    {
        polyglot.ast.Node ast = job.ast();
        if(ast == null)
            w.write("<<<< null AST >>>>");
        else
            pp.printAst(ast, w);
        return true;
    }

    protected Job job;
    protected PrettyPrinter pp;
    protected CodeWriter w;
}
