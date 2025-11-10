// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NativeHelper.java

package soot.jimple.toolkits.pointer.util;

import soot.SootMethod;
import soot.jimple.toolkits.pointer.representations.AbstractObject;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;

public abstract class NativeHelper
{

    public NativeHelper()
    {
    }

    public void assign(ReferenceVariable lhs, ReferenceVariable rhs)
    {
        assignImpl(lhs, rhs);
    }

    public void assignObjectTo(ReferenceVariable lhs, AbstractObject obj)
    {
        assignObjectToImpl(lhs, obj);
    }

    public void throwException(AbstractObject obj)
    {
        throwExceptionImpl(obj);
    }

    public ReferenceVariable arrayElementOf(ReferenceVariable base)
    {
        return arrayElementOfImpl(base);
    }

    public ReferenceVariable cloneObject(ReferenceVariable source)
    {
        return cloneObjectImpl(source);
    }

    public ReferenceVariable newInstanceOf(ReferenceVariable cls)
    {
        return newInstanceOfImpl(cls);
    }

    public ReferenceVariable staticField(String className, String fieldName)
    {
        return staticFieldImpl(className, fieldName);
    }

    public ReferenceVariable tempField(String fieldsig)
    {
        return tempFieldImpl(fieldsig);
    }

    public ReferenceVariable tempVariable()
    {
        return tempVariableImpl();
    }

    public ReferenceVariable tempLocalVariable(SootMethod method)
    {
        return tempLocalVariableImpl(method);
    }

    protected abstract void assignImpl(ReferenceVariable referencevariable, ReferenceVariable referencevariable1);

    protected abstract void assignObjectToImpl(ReferenceVariable referencevariable, AbstractObject abstractobject);

    protected abstract void throwExceptionImpl(AbstractObject abstractobject);

    protected abstract ReferenceVariable arrayElementOfImpl(ReferenceVariable referencevariable);

    protected abstract ReferenceVariable cloneObjectImpl(ReferenceVariable referencevariable);

    protected abstract ReferenceVariable newInstanceOfImpl(ReferenceVariable referencevariable);

    protected abstract ReferenceVariable staticFieldImpl(String s, String s1);

    protected abstract ReferenceVariable tempFieldImpl(String s);

    protected abstract ReferenceVariable tempVariableImpl();

    protected abstract ReferenceVariable tempLocalVariableImpl(SootMethod sootmethod);
}
