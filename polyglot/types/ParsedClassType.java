// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParsedClassType.java

package polyglot.types;

import polyglot.frontend.Source;
import polyglot.util.Position;

// Referenced classes of package polyglot.types:
//            ClassType, Package, Type, FieldInstance, 
//            MethodInstance, ConstructorInstance, Flags

public interface ParsedClassType
    extends ClassType
{

    public abstract void position(Position position1);

    public abstract Source fromSource();

    public abstract void package_(Package package1);

    public abstract void superType(Type type);

    public abstract void addInterface(Type type);

    public abstract void addField(FieldInstance fieldinstance);

    public abstract void addMethod(MethodInstance methodinstance);

    public abstract void addConstructor(ConstructorInstance constructorinstance);

    public abstract void addMemberClass(ClassType classtype);

    public abstract void flags(Flags flags1);

    public abstract void outer(ClassType classtype);

    public abstract void name(String s);

    public abstract void kind(ClassType.Kind kind1);

    public abstract void inStaticContext(boolean flag);
}
