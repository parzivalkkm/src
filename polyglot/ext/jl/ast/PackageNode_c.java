// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageNode_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.PackageNode;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.Translator;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public class PackageNode_c extends Node_c
    implements PackageNode
{

    public PackageNode_c(Position pos, Package package_)
    {
        super(pos);
        this.package_ = package_;
    }

    public Qualifier qualifier()
    {
        return package_;
    }

    public Package package_()
    {
        return package_;
    }

    public PackageNode package_(Package package_)
    {
        PackageNode_c n = (PackageNode_c)copy();
        n.package_ = package_;
        return n;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(package_ == null)
            w.write("<unknown-package>");
        else
            w.write(package_.toString());
    }

    public void translate(CodeWriter w, Translator tr)
    {
        w.write(tr.typeSystem().translatePackage(tr.context(), package_));
    }

    public String toString()
    {
        return package_.toString();
    }

    protected Package package_;
}
