// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassSection.java

package org.jf.dexlib2.writer;

import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.builder.MutableMethodImplementation;
import org.jf.dexlib2.iface.ExceptionHandler;
import org.jf.dexlib2.iface.debug.DebugItem;

// Referenced classes of package org.jf.dexlib2.writer:
//            IndexSection, DebugWriter

public interface ClassSection
    extends IndexSection
{

    public abstract Collection getSortedClasses();

    public abstract java.util.Map.Entry getClassEntryByType(CharSequence charsequence);

    public abstract CharSequence getType(Object obj);

    public abstract int getAccessFlags(Object obj);

    public abstract CharSequence getSuperclass(Object obj);

    public abstract Object getInterfaces(Object obj);

    public abstract CharSequence getSourceFile(Object obj);

    public abstract Object getStaticInitializers(Object obj);

    public abstract Collection getSortedStaticFields(Object obj);

    public abstract Collection getSortedInstanceFields(Object obj);

    public abstract Collection getSortedFields(Object obj);

    public abstract Collection getSortedDirectMethods(Object obj);

    public abstract Collection getSortedVirtualMethods(Object obj);

    public abstract Collection getSortedMethods(Object obj);

    public abstract int getFieldAccessFlags(Object obj);

    public abstract int getMethodAccessFlags(Object obj);

    public abstract Set getFieldHiddenApiRestrictions(Object obj);

    public abstract Set getMethodHiddenApiRestrictions(Object obj);

    public abstract Object getClassAnnotations(Object obj);

    public abstract Object getFieldAnnotations(Object obj);

    public abstract Object getMethodAnnotations(Object obj);

    public abstract List getParameterAnnotations(Object obj);

    public abstract Iterable getDebugItems(Object obj);

    public abstract Iterable getParameterNames(Object obj);

    public abstract int getRegisterCount(Object obj);

    public abstract Iterable getInstructions(Object obj);

    public abstract List getTryBlocks(Object obj);

    public abstract CharSequence getExceptionType(ExceptionHandler exceptionhandler);

    public abstract MutableMethodImplementation makeMutableMethodImplementation(Object obj);

    public abstract void setAnnotationDirectoryOffset(Object obj, int i);

    public abstract int getAnnotationDirectoryOffset(Object obj);

    public abstract void setAnnotationSetRefListOffset(Object obj, int i);

    public abstract int getAnnotationSetRefListOffset(Object obj);

    public abstract void setCodeItemOffset(Object obj, int i);

    public abstract int getCodeItemOffset(Object obj);

    public abstract void writeDebugItem(DebugWriter debugwriter, DebugItem debugitem)
        throws IOException;
}
