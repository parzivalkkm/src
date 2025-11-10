// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Import_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.Import;
import polyglot.ast.Node;
import polyglot.main.Options;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public class Import_c extends Node_c
    implements Import
{

    public Import_c(Position pos, polyglot.ast.Import.Kind kind, String name)
    {
        super(pos);
        this.name = name;
        this.kind = kind;
    }

    public String name()
    {
        return name;
    }

    public Import name(String name)
    {
        Import_c n = (Import_c)copy();
        n.name = name;
        return n;
    }

    public polyglot.ast.Import.Kind kind()
    {
        return kind;
    }

    public Import kind(polyglot.ast.Import.Kind kind)
    {
        Import_c n = (Import_c)copy();
        n.kind = kind;
        return n;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        ImportTable it = tb.importTable();
        if(kind == Import.CLASS)
            it.addClassImport(name);
        else
        if(kind == Import.PACKAGE)
            it.addPackageImport(name);
        return this;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        if(kind == Import.PACKAGE && tc.typeSystem().packageExists(name))
            return this;
        String pkgName = StringUtil.getFirstComponent(name);
        if(!tc.typeSystem().packageExists(pkgName))
            throw new SemanticException("Package \"" + pkgName + "\" not found.", position());
        polyglot.types.Named nt = tc.typeSystem().forName(name);
        if(nt instanceof Type)
        {
            Type t = (Type)nt;
            if(t.isClass())
                tc.typeSystem().classAccessibleFromPackage(t.toClass(), tc.context().package_());
        }
        return this;
    }

    public String toString()
    {
        return "import " + name + (kind != Import.PACKAGE ? "" : ".*");
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(!Options.global.fully_qualified_names)
        {
            w.write("import ");
            w.write(name);
            if(kind == Import.PACKAGE)
                w.write(".*");
            w.write(";");
            w.newline(0);
        }
    }

    protected polyglot.ast.Import.Kind kind;
    protected String name;
}
