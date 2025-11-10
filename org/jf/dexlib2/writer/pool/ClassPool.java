// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassPool.java

package org.jf.dexlib2.writer.pool;

import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.*;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.MutableMethodImplementation;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.debug.*;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.writer.ClassSection;
import org.jf.dexlib2.writer.DebugWriter;
import org.jf.dexlib2.writer.util.StaticInitializerUtil;
import org.jf.util.AbstractForwardSequentialList;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BasePool, PoolClassDef, TypePool, TypeListPool, 
//            StringPool, FieldPool, AnnotationSetPool, EncodedArrayPool, 
//            PoolMethod, MethodPool, CallSitePool, DexPool

public class ClassPool extends BasePool
    implements ClassSection
{

    public ClassPool(DexPool dexPool)
    {
        super(dexPool);
        sortedClasses = null;
    }

    public void intern(ClassDef classDef)
    {
        PoolClassDef poolClassDef = new PoolClassDef(classDef);
        PoolClassDef prev = (PoolClassDef)internedItems.put(poolClassDef.getType(), poolClassDef);
        if(prev != null)
            throw new ExceptionWithContext("Class %s has already been interned", new Object[] {
                poolClassDef.getType()
            });
        ((TypePool)dexPool.typeSection).intern(poolClassDef.getType());
        ((TypePool)dexPool.typeSection).internNullable(poolClassDef.getSuperclass());
        ((TypeListPool)dexPool.typeListSection).intern(poolClassDef.getInterfaces());
        ((StringPool)dexPool.stringSection).internNullable(poolClassDef.getSourceFile());
        HashSet fields = new HashSet();
        HashSet methods = poolClassDef.getFields().iterator();
        do
        {
            if(!methods.hasNext())
                break;
            Field field = (Field)methods.next();
            String fieldDescriptor = DexFormatter.INSTANCE.getShortFieldDescriptor(field);
            if(!fields.add(fieldDescriptor))
                throw new ExceptionWithContext("Multiple definitions for field %s->%s", new Object[] {
                    poolClassDef.getType(), fieldDescriptor
                });
            ((FieldPool)dexPool.fieldSection).intern(field);
            EncodedValue initialValue = field.getInitialValue();
            if(initialValue != null)
                dexPool.internEncodedValue(initialValue);
            ((AnnotationSetPool)dexPool.annotationSetSection).intern(field.getAnnotations());
            ArrayEncodedValue staticInitializers = getStaticInitializers(poolClassDef);
            if(staticInitializers != null)
                ((EncodedArrayPool)dexPool.encodedArraySection).intern(staticInitializers);
        } while(true);
        methods = new HashSet();
        for(Iterator iterator = poolClassDef.getMethods().iterator(); iterator.hasNext();)
        {
            PoolMethod method = (PoolMethod)iterator.next();
            String methodDescriptor = DexFormatter.INSTANCE.getShortMethodDescriptor(method);
            if(!methods.add(methodDescriptor))
                throw new ExceptionWithContext("Multiple definitions for method %s->%s", new Object[] {
                    poolClassDef.getType(), methodDescriptor
                });
            ((MethodPool)dexPool.methodSection).intern(method);
            internCode(method);
            internDebug(method);
            ((AnnotationSetPool)dexPool.annotationSetSection).intern(method.getAnnotations());
            Iterator iterator1 = method.getParameters().iterator();
            while(iterator1.hasNext()) 
            {
                MethodParameter parameter = (MethodParameter)iterator1.next();
                ((AnnotationSetPool)dexPool.annotationSetSection).intern(parameter.getAnnotations());
            }
        }

        ((AnnotationSetPool)dexPool.annotationSetSection).intern(poolClassDef.getAnnotations());
    }

    private void internCode(Method method)
    {
        boolean hasInstruction = false;
        MethodImplementation methodImpl = method.getImplementation();
        if(methodImpl != null)
        {
            List tryBlocks = methodImpl.getInstructions().iterator();
label0:
            do
            {
                Instruction instruction;
                do
                {
                    if(!tryBlocks.hasNext())
                        break label0;
                    instruction = (Instruction)tryBlocks.next();
                    hasInstruction = true;
                } while(!(instruction instanceof ReferenceInstruction));
                Reference reference = ((ReferenceInstruction)instruction).getReference();
                switch(instruction.getOpcode().referenceType)
                {
                case 0: // '\0'
                    ((StringPool)dexPool.stringSection).intern((StringReference)reference);
                    break;

                case 1: // '\001'
                    ((TypePool)dexPool.typeSection).intern(((TypeReference)reference).getType());
                    break;

                case 2: // '\002'
                    ((FieldPool)dexPool.fieldSection).intern((FieldReference)reference);
                    break;

                case 3: // '\003'
                    ((MethodPool)dexPool.methodSection).intern((MethodReference)reference);
                    break;

                case 5: // '\005'
                    ((CallSitePool)dexPool.callSiteSection).intern((CallSiteReference)reference);
                    break;

                case 4: // '\004'
                default:
                    throw new ExceptionWithContext("Unrecognized reference type: %d", new Object[] {
                        Integer.valueOf(instruction.getOpcode().referenceType)
                    });
                }
            } while(true);
            tryBlocks = methodImpl.getTryBlocks();
            if(!hasInstruction && tryBlocks.size() > 0)
                throw new ExceptionWithContext("Method %s has no instructions, but has try blocks.", new Object[] {
                    method
                });
            for(Iterator iterator = methodImpl.getTryBlocks().iterator(); iterator.hasNext();)
            {
                TryBlock tryBlock = (TryBlock)iterator.next();
                Iterator iterator1 = tryBlock.getExceptionHandlers().iterator();
                while(iterator1.hasNext()) 
                {
                    ExceptionHandler handler = (ExceptionHandler)iterator1.next();
                    ((TypePool)dexPool.typeSection).internNullable(handler.getExceptionType());
                }
            }

        }
    }

    private void internDebug(Method method)
    {
        MethodImplementation methodImpl = method.getParameters().iterator();
        do
        {
            if(!methodImpl.hasNext())
                break;
            MethodParameter param = (MethodParameter)methodImpl.next();
            String paramName = param.getName();
            if(paramName != null)
                ((StringPool)dexPool.stringSection).intern(paramName);
        } while(true);
        methodImpl = method.getImplementation();
        if(methodImpl != null)
        {
            Iterator iterator = methodImpl.getDebugItems().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                DebugItem debugItem = (DebugItem)iterator.next();
                switch(debugItem.getDebugItemType())
                {
                case 3: // '\003'
                    StartLocal startLocal = (StartLocal)debugItem;
                    ((StringPool)dexPool.stringSection).internNullable(startLocal.getName());
                    ((TypePool)dexPool.typeSection).internNullable(startLocal.getType());
                    ((StringPool)dexPool.stringSection).internNullable(startLocal.getSignature());
                    break;

                case 9: // '\t'
                    ((StringPool)dexPool.stringSection).internNullable(((SetSourceFile)debugItem).getSourceFile());
                    break;
                }
            } while(true);
        }
    }

    public Collection getSortedClasses()
    {
        if(sortedClasses == null)
            sortedClasses = Ordering.natural().immutableSortedCopy(internedItems.values());
        return sortedClasses;
    }

    public java.util.Map.Entry getClassEntryByType(CharSequence name)
    {
        if(name == null)
            return null;
        final PoolClassDef classDef = (PoolClassDef)internedItems.get(name.toString());
        if(classDef == null)
            return null;
        else
            return new java.util.Map.Entry() {

                public PoolClassDef getKey()
                {
                    return classDef;
                }

                public Integer getValue()
                {
                    return Integer.valueOf(classDef.classDefIndex);
                }

                public Integer setValue(Integer value)
                {
                    return Integer.valueOf(classDef.classDefIndex = value.intValue());
                }

                public volatile Object setValue(Object obj)
                {
                    return setValue((Integer)obj);
                }

                public volatile Object getValue()
                {
                    return getValue();
                }

                public volatile Object getKey()
                {
                    return getKey();
                }

                final PoolClassDef val$classDef;
                final ClassPool this$0;

            
            {
                this.this$0 = ClassPool.this;
                classDef = poolclassdef;
                super();
            }
            }
;
    }

    public CharSequence getType(PoolClassDef classDef)
    {
        return classDef.getType();
    }

    public int getAccessFlags(PoolClassDef classDef)
    {
        return classDef.getAccessFlags();
    }

    public CharSequence getSuperclass(PoolClassDef classDef)
    {
        return classDef.getSuperclass();
    }

    public TypeListPool.Key getInterfaces(PoolClassDef classDef)
    {
        return classDef.interfaces;
    }

    public CharSequence getSourceFile(PoolClassDef classDef)
    {
        return classDef.getSourceFile();
    }

    public ArrayEncodedValue getStaticInitializers(PoolClassDef classDef)
    {
        return StaticInitializerUtil.getStaticInitializers(classDef.getStaticFields());
    }

    public Collection getSortedStaticFields(PoolClassDef classDef)
    {
        return classDef.getStaticFields();
    }

    public Collection getSortedInstanceFields(PoolClassDef classDef)
    {
        return classDef.getInstanceFields();
    }

    public Collection getSortedFields(PoolClassDef classDef)
    {
        return classDef.getFields();
    }

    public Collection getSortedDirectMethods(PoolClassDef classDef)
    {
        return classDef.getDirectMethods();
    }

    public Collection getSortedVirtualMethods(PoolClassDef classDef)
    {
        return classDef.getVirtualMethods();
    }

    public Collection getSortedMethods(PoolClassDef classDef)
    {
        return classDef.getMethods();
    }

    public int getFieldAccessFlags(Field field)
    {
        return field.getAccessFlags();
    }

    public int getMethodAccessFlags(PoolMethod method)
    {
        return method.getAccessFlags();
    }

    public Set getFieldHiddenApiRestrictions(Field field)
    {
        return field.getHiddenApiRestrictions();
    }

    public Set getMethodHiddenApiRestrictions(PoolMethod poolMethod)
    {
        return poolMethod.getHiddenApiRestrictions();
    }

    public Set getClassAnnotations(PoolClassDef classDef)
    {
        Set annotations = classDef.getAnnotations();
        if(annotations.size() == 0)
            return null;
        else
            return annotations;
    }

    public Set getFieldAnnotations(Field field)
    {
        Set annotations = field.getAnnotations();
        if(annotations.size() == 0)
            return null;
        else
            return annotations;
    }

    public Set getMethodAnnotations(PoolMethod method)
    {
        Set annotations = method.getAnnotations();
        if(annotations.size() == 0)
            return null;
        else
            return annotations;
    }

    public List getParameterAnnotations(PoolMethod method)
    {
        final List parameters = method.getParameters();
        boolean hasParameterAnnotations = Iterables.any(parameters, HAS_PARAMETER_ANNOTATIONS);
        if(hasParameterAnnotations)
            return new AbstractForwardSequentialList() {

                public Iterator iterator()
                {
                    return FluentIterable.from(parameters).transform(ClassPool.PARAMETER_ANNOTATIONS).iterator();
                }

                public int size()
                {
                    return parameters.size();
                }

                final List val$parameters;
                final ClassPool this$0;

            
            {
                this.this$0 = ClassPool.this;
                parameters = list;
                super();
            }
            }
;
        else
            return null;
    }

    public Iterable getDebugItems(PoolMethod method)
    {
        MethodImplementation impl = method.getImplementation();
        if(impl != null)
            return impl.getDebugItems();
        else
            return null;
    }

    public Iterable getParameterNames(PoolMethod method)
    {
        return Iterables.transform(method.getParameters(), new Function() {

            public CharSequence apply(MethodParameter input)
            {
                return input.getName();
            }

            public volatile Object apply(Object obj)
            {
                return apply((MethodParameter)obj);
            }

            final ClassPool this$0;

            
            {
                this.this$0 = ClassPool.this;
                super();
            }
        }
);
    }

    public int getRegisterCount(PoolMethod method)
    {
        MethodImplementation impl = method.getImplementation();
        if(impl != null)
            return impl.getRegisterCount();
        else
            return 0;
    }

    public Iterable getInstructions(PoolMethod method)
    {
        MethodImplementation impl = method.getImplementation();
        if(impl != null)
            return impl.getInstructions();
        else
            return null;
    }

    public List getTryBlocks(PoolMethod method)
    {
        MethodImplementation impl = method.getImplementation();
        if(impl != null)
            return impl.getTryBlocks();
        else
            return ImmutableList.of();
    }

    public CharSequence getExceptionType(ExceptionHandler handler)
    {
        return handler.getExceptionType();
    }

    public MutableMethodImplementation makeMutableMethodImplementation(PoolMethod poolMethod)
    {
        return new MutableMethodImplementation(poolMethod.getImplementation());
    }

    public void setAnnotationDirectoryOffset(PoolClassDef classDef, int offset)
    {
        classDef.annotationDirectoryOffset = offset;
    }

    public int getAnnotationDirectoryOffset(PoolClassDef classDef)
    {
        return classDef.annotationDirectoryOffset;
    }

    public void setAnnotationSetRefListOffset(PoolMethod method, int offset)
    {
        method.annotationSetRefListOffset = offset;
    }

    public int getAnnotationSetRefListOffset(PoolMethod method)
    {
        return method.annotationSetRefListOffset;
    }

    public void setCodeItemOffset(PoolMethod method, int offset)
    {
        method.codeItemOffset = offset;
    }

    public int getCodeItemOffset(PoolMethod method)
    {
        return method.codeItemOffset;
    }

    public void writeDebugItem(DebugWriter writer, DebugItem debugItem)
        throws IOException
    {
        switch(debugItem.getDebugItemType())
        {
        case 3: // '\003'
            StartLocal startLocal = (StartLocal)debugItem;
            writer.writeStartLocal(startLocal.getCodeAddress(), startLocal.getRegister(), startLocal.getName(), startLocal.getType(), startLocal.getSignature());
            break;

        case 5: // '\005'
            EndLocal endLocal = (EndLocal)debugItem;
            writer.writeEndLocal(endLocal.getCodeAddress(), endLocal.getRegister());
            break;

        case 6: // '\006'
            RestartLocal restartLocal = (RestartLocal)debugItem;
            writer.writeRestartLocal(restartLocal.getCodeAddress(), restartLocal.getRegister());
            break;

        case 7: // '\007'
            writer.writePrologueEnd(debugItem.getCodeAddress());
            break;

        case 8: // '\b'
            writer.writeEpilogueBegin(debugItem.getCodeAddress());
            break;

        case 10: // '\n'
            LineNumber lineNumber = (LineNumber)debugItem;
            writer.writeLineNumber(lineNumber.getCodeAddress(), lineNumber.getLineNumber());
            break;

        case 9: // '\t'
            SetSourceFile setSourceFile = (SetSourceFile)debugItem;
            writer.writeSetSourceFile(setSourceFile.getCodeAddress(), setSourceFile.getSourceFile());
            // fall through

        case 4: // '\004'
        default:
            throw new ExceptionWithContext("Unexpected debug item type: %d", new Object[] {
                Integer.valueOf(debugItem.getDebugItemType())
            });
        }
    }

    public int getItemIndex(PoolClassDef classDef)
    {
        return classDef.classDefIndex;
    }

    public Collection getItems()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return iter.hasNext();
                    }

                    public java.util.Map.Entry next()
                    {
                        class _cls1MapEntry
                            implements java.util.Map.Entry
                        {

                            public PoolClassDef getKey()
                            {
                                return classDef;
                            }

                            public Integer getValue()
                            {
                                return Integer.valueOf(classDef.classDefIndex);
                            }

                            public Integer setValue(Integer value)
                            {
                                int prev = classDef.classDefIndex;
                                classDef.classDefIndex = value.intValue();
                                return Integer.valueOf(prev);
                            }

                            public volatile Object setValue(Object obj)
                            {
                                return setValue((Integer)obj);
                            }

                            public volatile Object getValue()
                            {
                                return getValue();
                            }

                            public volatile Object getKey()
                            {
                                return getKey();
                            }

                            private final PoolClassDef classDef;
                            final ClassPool this$0;

            public _cls1MapEntry(PoolClassDef classDef)
            {
                this.this$0 = ClassPool.this;
                super();
                this.classDef = classDef;
            }
                        }

                        return new _cls1MapEntry((PoolClassDef)iter.next());
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    Iterator iter;
                    final _cls6 this$1;

                    
                    {
                        this.this$1 = _cls6.this;
                        super();
                        iter = internedItems.values().iterator();
                    }
                }
;
            }

            public int size()
            {
                return internedItems.size();
            }

            final ClassPool this$0;

            
            {
                this.this$0 = ClassPool.this;
                super();
            }
        }
;
    }

    public volatile int getCodeItemOffset(Object obj)
    {
        return getCodeItemOffset((PoolMethod)obj);
    }

    public volatile void setCodeItemOffset(Object obj, int i)
    {
        setCodeItemOffset((PoolMethod)obj, i);
    }

    public volatile int getAnnotationSetRefListOffset(Object obj)
    {
        return getAnnotationSetRefListOffset((PoolMethod)obj);
    }

    public volatile void setAnnotationSetRefListOffset(Object obj, int i)
    {
        setAnnotationSetRefListOffset((PoolMethod)obj, i);
    }

    public volatile int getAnnotationDirectoryOffset(Object obj)
    {
        return getAnnotationDirectoryOffset((PoolClassDef)obj);
    }

    public volatile void setAnnotationDirectoryOffset(Object obj, int i)
    {
        setAnnotationDirectoryOffset((PoolClassDef)obj, i);
    }

    public volatile MutableMethodImplementation makeMutableMethodImplementation(Object obj)
    {
        return makeMutableMethodImplementation((PoolMethod)obj);
    }

    public volatile List getTryBlocks(Object obj)
    {
        return getTryBlocks((PoolMethod)obj);
    }

    public volatile Iterable getInstructions(Object obj)
    {
        return getInstructions((PoolMethod)obj);
    }

    public volatile int getRegisterCount(Object obj)
    {
        return getRegisterCount((PoolMethod)obj);
    }

    public volatile Iterable getParameterNames(Object obj)
    {
        return getParameterNames((PoolMethod)obj);
    }

    public volatile Iterable getDebugItems(Object obj)
    {
        return getDebugItems((PoolMethod)obj);
    }

    public volatile List getParameterAnnotations(Object obj)
    {
        return getParameterAnnotations((PoolMethod)obj);
    }

    public volatile Object getMethodAnnotations(Object obj)
    {
        return getMethodAnnotations((PoolMethod)obj);
    }

    public volatile Object getFieldAnnotations(Object obj)
    {
        return getFieldAnnotations((Field)obj);
    }

    public volatile Object getClassAnnotations(Object obj)
    {
        return getClassAnnotations((PoolClassDef)obj);
    }

    public volatile Set getMethodHiddenApiRestrictions(Object obj)
    {
        return getMethodHiddenApiRestrictions((PoolMethod)obj);
    }

    public volatile Set getFieldHiddenApiRestrictions(Object obj)
    {
        return getFieldHiddenApiRestrictions((Field)obj);
    }

    public volatile int getMethodAccessFlags(Object obj)
    {
        return getMethodAccessFlags((PoolMethod)obj);
    }

    public volatile int getFieldAccessFlags(Object obj)
    {
        return getFieldAccessFlags((Field)obj);
    }

    public volatile Collection getSortedMethods(Object obj)
    {
        return getSortedMethods((PoolClassDef)obj);
    }

    public volatile Collection getSortedVirtualMethods(Object obj)
    {
        return getSortedVirtualMethods((PoolClassDef)obj);
    }

    public volatile Collection getSortedDirectMethods(Object obj)
    {
        return getSortedDirectMethods((PoolClassDef)obj);
    }

    public volatile Collection getSortedFields(Object obj)
    {
        return getSortedFields((PoolClassDef)obj);
    }

    public volatile Collection getSortedInstanceFields(Object obj)
    {
        return getSortedInstanceFields((PoolClassDef)obj);
    }

    public volatile Collection getSortedStaticFields(Object obj)
    {
        return getSortedStaticFields((PoolClassDef)obj);
    }

    public volatile Object getStaticInitializers(Object obj)
    {
        return getStaticInitializers((PoolClassDef)obj);
    }

    public volatile CharSequence getSourceFile(Object obj)
    {
        return getSourceFile((PoolClassDef)obj);
    }

    public volatile Object getInterfaces(Object obj)
    {
        return getInterfaces((PoolClassDef)obj);
    }

    public volatile CharSequence getSuperclass(Object obj)
    {
        return getSuperclass((PoolClassDef)obj);
    }

    public volatile int getAccessFlags(Object obj)
    {
        return getAccessFlags((PoolClassDef)obj);
    }

    public volatile CharSequence getType(Object obj)
    {
        return getType((PoolClassDef)obj);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((PoolClassDef)obj);
    }

    private ImmutableList sortedClasses;
    private static final Predicate HAS_PARAMETER_ANNOTATIONS = new Predicate() {

        public boolean apply(MethodParameter input)
        {
            return input.getAnnotations().size() > 0;
        }

        public volatile boolean apply(Object obj)
        {
            return apply((MethodParameter)obj);
        }

    }
;
    private static final Function PARAMETER_ANNOTATIONS = new Function() {

        public Set apply(MethodParameter input)
        {
            return input.getAnnotations();
        }

        public volatile Object apply(Object obj)
        {
            return apply((MethodParameter)obj);
        }

    }
;


}
