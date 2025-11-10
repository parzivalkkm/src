// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceFile_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Source;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public class SourceFile_c extends Node_c
    implements SourceFile
{

    public SourceFile_c(Position pos, PackageNode package_, List imports, List decls)
    {
        super(pos);
        this.package_ = package_;
        this.imports = TypedList.copyAndCheck(imports, polyglot.ast.Import.class, true);
        this.decls = TypedList.copyAndCheck(decls, polyglot.ast.TopLevelDecl.class, true);
    }

    public Source source()
    {
        return source;
    }

    public SourceFile source(Source source)
    {
        SourceFile_c n = (SourceFile_c)copy();
        n.source = source;
        return n;
    }

    public PackageNode package_()
    {
        return package_;
    }

    public SourceFile package_(PackageNode package_)
    {
        SourceFile_c n = (SourceFile_c)copy();
        n.package_ = package_;
        return n;
    }

    public List imports()
    {
        return Collections.unmodifiableList(imports);
    }

    public SourceFile imports(List imports)
    {
        SourceFile_c n = (SourceFile_c)copy();
        n.imports = TypedList.copyAndCheck(imports, polyglot.ast.Import.class, true);
        return n;
    }

    public List decls()
    {
        return Collections.unmodifiableList(decls);
    }

    public SourceFile decls(List decls)
    {
        SourceFile_c n = (SourceFile_c)copy();
        n.decls = TypedList.copyAndCheck(decls, polyglot.ast.TopLevelDecl.class, true);
        return n;
    }

    public ImportTable importTable()
    {
        return importTable;
    }

    public SourceFile importTable(ImportTable importTable)
    {
        SourceFile_c n = (SourceFile_c)copy();
        n.importTable = importTable;
        return n;
    }

    protected SourceFile_c reconstruct(PackageNode package_, List imports, List decls)
    {
        if(package_ != this.package_ || !CollectionUtil.equals(imports, this.imports) || !CollectionUtil.equals(decls, this.decls))
        {
            SourceFile_c n = (SourceFile_c)copy();
            n.package_ = package_;
            n.imports = TypedList.copyAndCheck(imports, polyglot.ast.Import.class, true);
            n.decls = TypedList.copyAndCheck(decls, polyglot.ast.TopLevelDecl.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        PackageNode package_ = (PackageNode)visitChild(this.package_, v);
        List imports = visitList(this.imports, v);
        List decls = visitList(this.decls, v);
        return reconstruct(package_, imports, decls);
    }

    public NodeVisitor buildTypesEnter(TypeBuilder tb)
        throws SemanticException
    {
        TypeSystem ts = tb.typeSystem();
        ImportTable it;
        if(package_ != null)
            it = ts.importTable(source.name(), package_.package_());
        else
            it = ts.importTable(source.name(), null);
        tb.setImportTable(it);
        return tb;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        ImportTable it = tb.importTable();
        tb.setImportTable(null);
        return importTable(it);
    }

    public Context enterScope(Context c)
    {
        c = c.pushSource(importTable);
        c = c.pushBlock();
        polyglot.types.Named n;
        for(Iterator i = decls.iterator(); i.hasNext(); c.addNamed(n))
        {
            TopLevelDecl d = (TopLevelDecl)i.next();
            n = d.declaration();
        }

        return c;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        Set names = new HashSet();
        boolean hasPublic = false;
        Iterator i = decls.iterator();
        do
        {
            if(!i.hasNext())
                break;
            TopLevelDecl d = (TopLevelDecl)i.next();
            String s = d.name();
            if(names.contains(s))
                throw new SemanticException("Duplicate declaration: \"" + s + "\".", d.position());
            names.add(s);
            if(d.flags().isPublic())
            {
                if(hasPublic)
                    throw new SemanticException("The source contains more than one public declaration.", d.position());
                hasPublic = true;
            }
        } while(true);
        return this;
    }

    public String toString()
    {
        return "<<<< " + source + " >>>>";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("<<<< " + source + " >>>>");
        w.newline(0);
        if(package_ != null)
        {
            w.write("package ");
            print(package_, w, tr);
            w.write(";");
            w.newline(0);
            w.newline(0);
        }
        Import im;
        for(Iterator i = imports.iterator(); i.hasNext(); print(im, w, tr))
            im = (Import)i.next();

        if(!imports.isEmpty())
            w.newline(0);
        TopLevelDecl d;
        for(Iterator i = decls.iterator(); i.hasNext(); print(d, w, tr))
            d = (TopLevelDecl)i.next();

    }

    protected PackageNode package_;
    protected List imports;
    protected List decls;
    protected ImportTable importTable;
    protected Source source;
}
