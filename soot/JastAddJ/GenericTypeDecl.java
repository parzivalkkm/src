// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericTypeDecl.java

package soot.JastAddJ;

import java.util.ArrayList;

// Referenced classes of package soot.JastAddJ:
//            Signatures, TypeDecl, TypeVariable, List, 
//            SimpleSet, ParTypeAccess

public interface GenericTypeDecl
{

    public abstract TypeDecl original();

    public abstract int getNumTypeParameter();

    public abstract TypeVariable getTypeParameter(int i);

    public abstract List getTypeParameterList();

    public abstract String fullName();

    public abstract String typeName();

    public abstract TypeDecl makeGeneric(Signatures.ClassSignature classsignature);

    public abstract SimpleSet addTypeVariables(SimpleSet simpleset, String s);

    public abstract List createArgumentList(ArrayList arraylist);

    public abstract boolean isGenericType();

    public abstract TypeDecl rawType();

    public abstract TypeDecl lookupParTypeDecl(ParTypeAccess partypeaccess);

    public abstract TypeDecl lookupParTypeDecl(ArrayList arraylist);
}
