// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Context.java

package polyglot.types;

import java.util.List;
import polyglot.util.Copy;

// Referenced classes of package polyglot.types:
//            Resolver, SemanticException, TypeSystem, VarInstance, 
//            MethodInstance, Named, LocalInstance, FieldInstance, 
//            ClassType, ImportTable, ParsedClassType, CodeInstance, 
//            Package

public interface Context
    extends Resolver, Copy
{

    public abstract TypeSystem typeSystem();

    public abstract void addVariable(VarInstance varinstance);

    public abstract void addMethod(MethodInstance methodinstance);

    public abstract void addNamed(Named named);

    public abstract MethodInstance findMethod(String s, List list)
        throws SemanticException;

    public abstract VarInstance findVariable(String s)
        throws SemanticException;

    public abstract VarInstance findVariableSilent(String s);

    public abstract LocalInstance findLocal(String s)
        throws SemanticException;

    public abstract FieldInstance findField(String s)
        throws SemanticException;

    public abstract ClassType findFieldScope(String s)
        throws SemanticException;

    public abstract ClassType findMethodScope(String s)
        throws SemanticException;

    public abstract ImportTable importTable();

    public abstract Resolver outerResolver();

    public abstract Context pushSource(ImportTable importtable);

    public abstract Context pushClass(ParsedClassType parsedclasstype, ClassType classtype);

    public abstract Context pushCode(CodeInstance codeinstance);

    public abstract Context pushBlock();

    public abstract Context pushStatic();

    public abstract Context pop();

    public abstract boolean inCode();

    public abstract boolean isLocal(String s);

    public abstract boolean inStaticContext();

    public abstract ClassType currentClass();

    public abstract ParsedClassType currentClassScope();

    public abstract CodeInstance currentCode();

    public abstract Package package_();
}
