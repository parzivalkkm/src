// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Branch_c.java

package polyglot.ext.jl.ast;

import java.util.Collections;
import java.util.List;
import polyglot.ast.Branch;
import polyglot.ast.Term;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.CFGBuilder;
import polyglot.visit.PrettyPrinter;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Branch_c extends Stmt_c
    implements Branch
{

    public Branch_c(Position pos, polyglot.ast.Branch.Kind kind, String label)
    {
        super(pos);
        this.kind = kind;
        this.label = label;
    }

    public polyglot.ast.Branch.Kind kind()
    {
        return kind;
    }

    public Branch kind(polyglot.ast.Branch.Kind kind)
    {
        Branch_c n = (Branch_c)copy();
        n.kind = kind;
        return n;
    }

    public String label()
    {
        return label;
    }

    public Branch label(String label)
    {
        Branch_c n = (Branch_c)copy();
        n.label = label;
        return n;
    }

    public String toString()
    {
        return kind.toString() + (label == null ? "" : " " + label);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(kind.toString());
        if(label != null)
            w.write(" " + label);
        w.write(";");
    }

    public Term entry()
    {
        return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitBranchTarget(this);
        return Collections.EMPTY_LIST;
    }

    protected polyglot.ast.Branch.Kind kind;
    protected String label;
}
