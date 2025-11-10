// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceFile.java

package polyglot.ast;

import java.util.List;
import polyglot.frontend.Source;
import polyglot.types.ImportTable;

// Referenced classes of package polyglot.ast:
//            Node, PackageNode

public interface SourceFile
    extends Node
{

    public abstract PackageNode package_();

    public abstract SourceFile package_(PackageNode packagenode);

    public abstract List imports();

    public abstract SourceFile imports(List list);

    public abstract List decls();

    public abstract SourceFile decls(List list);

    public abstract ImportTable importTable();

    public abstract SourceFile importTable(ImportTable importtable);

    public abstract Source source();

    public abstract SourceFile source(Source source1);
}
