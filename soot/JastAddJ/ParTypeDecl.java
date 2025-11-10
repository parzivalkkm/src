// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParTypeDecl.java

package soot.JastAddJ;

import java.util.ArrayList;
import java.util.HashMap;

// Referenced classes of package soot.JastAddJ:
//            Parameterization, Access, SimpleSet, TypeVariable, 
//            TypeDecl

public interface ParTypeDecl
    extends Parameterization
{

    public abstract int getNumArgument();

    public abstract Access getArgument(int i);

    public abstract String typeName();

    public abstract SimpleSet localFields(String s);

    public abstract HashMap localMethodsSignatureMap();

    public abstract TypeDecl substitute(TypeVariable typevariable);

    public abstract int numTypeParameter();

    public abstract TypeVariable typeParameter(int i);

    public abstract Access substitute(Parameterization parameterization);

    public abstract Access createQualifiedAccess();

    public abstract void transformation();

    public abstract boolean isParameterizedType();

    public abstract boolean isRawType();

    public abstract boolean sameArgument(ParTypeDecl partypedecl);

    public abstract boolean sameSignature(Access access);

    public abstract boolean sameSignature(ArrayList arraylist);

    public abstract String nameWithArgs();

    public abstract TypeDecl genericDecl();
}
