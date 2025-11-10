// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemberSubstitutor.java

package soot.JastAddJ;

import java.util.Collection;
import java.util.HashMap;

// Referenced classes of package soot.JastAddJ:
//            Parameterization, TypeDecl, BodyDecl, TypeVariable, 
//            SimpleSet

public interface MemberSubstitutor
    extends Parameterization
{

    public abstract TypeDecl original();

    public abstract void addBodyDecl(BodyDecl bodydecl);

    public abstract TypeDecl substitute(TypeVariable typevariable);

    public abstract HashMap localMethodsSignatureMap();

    public abstract SimpleSet localFields(String s);

    public abstract SimpleSet localTypeDecls(String s);

    public abstract Collection constructors();
}
