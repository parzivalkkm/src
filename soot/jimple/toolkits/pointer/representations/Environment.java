// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Environment.java

package soot.jimple.toolkits.pointer.representations;

import soot.G;
import soot.Singletons;

// Referenced classes of package soot.jimple.toolkits.pointer.representations:
//            GeneralConstObject, TypeConstants, ConstantObject, AbstractObject

public class Environment
{

    public Environment(soot.Singletons.Global g)
    {
        clsloaders = new GeneralConstObject(TypeConstants.v().CLASSLOADERCLASS, "classloader");
        processes = new GeneralConstObject(TypeConstants.v().PROCESSCLASS, "process");
        threads = new GeneralConstObject(TypeConstants.v().THREADCLASS, "thread");
        filesystem = new GeneralConstObject(TypeConstants.v().FILESYSTEMCLASS, "filesystem");
        classobject = new GeneralConstObject(TypeConstants.v().CLASSCLASS, "unknownclass");
        stringobject = new GeneralConstObject(TypeConstants.v().STRINGCLASS, "unknownstring");
        fieldobject = new GeneralConstObject(TypeConstants.v().FIELDCLASS, "field");
        methodobject = new GeneralConstObject(TypeConstants.v().METHODCLASS, "method");
        constructorobject = new GeneralConstObject(TypeConstants.v().CONSTRUCTORCLASS, "constructor");
        privilegedActionException = new GeneralConstObject(TypeConstants.v().PRIVILEGEDACTIONEXCEPTION, "constructor");
        accessControlContext = new GeneralConstObject(TypeConstants.v().ACCESSCONTROLCONTEXT, "exception");
        arrayFields = new GeneralConstObject(TypeConstants.v().ARRAYFIELDS, "field");
        arrayMethods = new GeneralConstObject(TypeConstants.v().ARRAYMETHODS, "method");
        arrayConstructors = new GeneralConstObject(TypeConstants.v().ARRAYCONSTRUCTORS, "ctor");
        arrayClasses = new GeneralConstObject(TypeConstants.v().ARRAYCLASSES, "classes");
    }

    public static Environment v()
    {
        return G.v().soot_jimple_toolkits_pointer_representations_Environment();
    }

    public ConstantObject getClassLoaderObject()
    {
        return clsloaders;
    }

    public ConstantObject getProcessObject()
    {
        return processes;
    }

    public ConstantObject getThreadObject()
    {
        return threads;
    }

    public ConstantObject getClassObject()
    {
        return classobject;
    }

    public ConstantObject getStringObject()
    {
        return stringobject;
    }

    public ConstantObject getFieldObject()
    {
        return fieldobject;
    }

    public ConstantObject getMethodObject()
    {
        return methodobject;
    }

    public ConstantObject getConstructorObject()
    {
        return constructorobject;
    }

    public ConstantObject getFileSystemObject()
    {
        return filesystem;
    }

    public ConstantObject getPrivilegedActionExceptionObject()
    {
        return privilegedActionException;
    }

    public ConstantObject getAccessControlContext()
    {
        return accessControlContext;
    }

    public ConstantObject getArrayConstructor()
    {
        return arrayConstructors;
    }

    public AbstractObject getArrayFields()
    {
        return arrayFields;
    }

    public AbstractObject getArrayMethods()
    {
        return arrayMethods;
    }

    public AbstractObject getArrayClasses()
    {
        return arrayClasses;
    }

    private final ConstantObject clsloaders;
    private final ConstantObject processes;
    private final ConstantObject threads;
    private final ConstantObject filesystem;
    private final ConstantObject classobject;
    private final ConstantObject stringobject;
    private final ConstantObject fieldobject;
    private final ConstantObject methodobject;
    private final ConstantObject constructorobject;
    private final ConstantObject privilegedActionException;
    private final ConstantObject accessControlContext;
    private final ConstantObject arrayFields;
    private final ConstantObject arrayMethods;
    private final ConstantObject arrayConstructors;
    private final ConstantObject arrayClasses;
}
