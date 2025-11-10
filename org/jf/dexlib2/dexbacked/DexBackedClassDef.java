// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedClassDef.java

package org.jf.dexlib2.dexbacked;

import com.google.common.collect.*;
import java.util.*;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.dexbacked.raw.ClassDefItem;
import org.jf.dexlib2.dexbacked.util.AnnotationsDirectory;
import org.jf.dexlib2.dexbacked.util.EncodedArrayItemIterator;
import org.jf.dexlib2.dexbacked.util.VariableSizeListIterator;
import org.jf.dexlib2.dexbacked.util.VariableSizeLookaheadIterator;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.immutable.reference.ImmutableFieldReference;
import org.jf.dexlib2.immutable.reference.ImmutableMethodReference;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedField, DexBackedMethod, DexBackedDexFile, DexReader, 
//            DexBuffer

public class DexBackedClassDef extends BaseTypeReference
    implements ClassDef
{
    private class HiddenApiRestrictionsReader
    {

        private VariableSizeListIterator getRestrictionsForStaticFields()
        {
            return new VariableSizeListIterator(dexFile.getDataBuffer(), startOffset, staticFieldCount) {

                protected Integer readNextItem(DexReader reader, int index)
                {
                    return Integer.valueOf(reader.readSmallUleb128());
                }

                public Integer next()
                {
                    if(nextIndex() == staticFieldCount)
                        instanceFieldsStartOffset = getReaderOffset();
                    return (Integer)super.next();
                }

                public volatile Object next()
                {
                    return next();
                }

                protected volatile Object readNextItem(DexReader dexreader, int i)
                {
                    return readNextItem(dexreader, i);
                }

                final HiddenApiRestrictionsReader this$1;

                
                {
                    this.this$1 = HiddenApiRestrictionsReader.this;
                    super(buffer, offset, size);
                }
            }
;
        }

        private int getInstanceFieldsStartOffset()
        {
            if(instanceFieldsStartOffset == 0)
            {
                DexReader reader = dexFile.getDataBuffer().readerAt(startOffset);
                for(int i = 0; i < staticFieldCount; i++)
                    reader.readSmallUleb128();

                instanceFieldsStartOffset = reader.getOffset();
            }
            return instanceFieldsStartOffset;
        }

        private Iterator getRestrictionsForInstanceFields()
        {
            return new VariableSizeListIterator(dexFile.getDataBuffer(), getInstanceFieldsStartOffset(), instanceFieldCount) {

                protected Integer readNextItem(DexReader reader, int index)
                {
                    return Integer.valueOf(reader.readSmallUleb128());
                }

                public Integer next()
                {
                    if(nextIndex() == instanceFieldCount)
                        directMethodsStartOffset = getReaderOffset();
                    return (Integer)super.next();
                }

                public volatile Object next()
                {
                    return next();
                }

                protected volatile Object readNextItem(DexReader dexreader, int i)
                {
                    return readNextItem(dexreader, i);
                }

                final HiddenApiRestrictionsReader this$1;

                
                {
                    this.this$1 = HiddenApiRestrictionsReader.this;
                    super(buffer, offset, size);
                }
            }
;
        }

        private int getDirectMethodsStartOffset()
        {
            if(directMethodsStartOffset == 0)
            {
                DexReader reader = dexFile.getDataBuffer().readerAt(getInstanceFieldsStartOffset());
                for(int i = 0; i < instanceFieldCount; i++)
                    reader.readSmallUleb128();

                directMethodsStartOffset = reader.getOffset();
            }
            return directMethodsStartOffset;
        }

        private Iterator getRestrictionsForDirectMethods()
        {
            return new VariableSizeListIterator(dexFile.getDataBuffer(), getDirectMethodsStartOffset(), directMethodCount) {

                protected Integer readNextItem(DexReader reader, int index)
                {
                    return Integer.valueOf(reader.readSmallUleb128());
                }

                public Integer next()
                {
                    if(nextIndex() == directMethodCount)
                        virtualMethodsStartOffset = getReaderOffset();
                    return (Integer)super.next();
                }

                public volatile Object next()
                {
                    return next();
                }

                protected volatile Object readNextItem(DexReader dexreader, int i)
                {
                    return readNextItem(dexreader, i);
                }

                final HiddenApiRestrictionsReader this$1;

                
                {
                    this.this$1 = HiddenApiRestrictionsReader.this;
                    super(buffer, offset, size);
                }
            }
;
        }

        private int getVirtualMethodsStartOffset()
        {
            if(virtualMethodsStartOffset == 0)
            {
                DexReader reader = dexFile.getDataBuffer().readerAt(getDirectMethodsStartOffset());
                for(int i = 0; i < directMethodCount; i++)
                    reader.readSmallUleb128();

                virtualMethodsStartOffset = reader.getOffset();
            }
            return virtualMethodsStartOffset;
        }

        private Iterator getRestrictionsForVirtualMethods()
        {
            return new VariableSizeListIterator(dexFile.getDataBuffer(), getVirtualMethodsStartOffset(), virtualMethodCount) {

                protected Integer readNextItem(DexReader reader, int index)
                {
                    return Integer.valueOf(reader.readSmallUleb128());
                }

                protected volatile Object readNextItem(DexReader dexreader, int i)
                {
                    return readNextItem(dexreader, i);
                }

                final HiddenApiRestrictionsReader this$1;

                
                {
                    this.this$1 = HiddenApiRestrictionsReader.this;
                    super(buffer, offset, size);
                }
            }
;
        }

        private final int startOffset;
        private int instanceFieldsStartOffset;
        private int directMethodsStartOffset;
        private int virtualMethodsStartOffset;
        final DexBackedClassDef this$0;








        public HiddenApiRestrictionsReader(int startOffset)
        {
            this$0 = DexBackedClassDef.this;
            super();
            this.startOffset = startOffset;
        }
    }


    public DexBackedClassDef(DexBackedDexFile dexFile, int classDefOffset, int hiddenApiRestrictionsOffset)
    {
        instanceFieldsOffset = 0;
        directMethodsOffset = 0;
        virtualMethodsOffset = 0;
        this.dexFile = dexFile;
        this.classDefOffset = classDefOffset;
        int classDataOffset = dexFile.getBuffer().readSmallUint(classDefOffset + 24);
        if(classDataOffset == 0)
        {
            staticFieldsOffset = -1;
            staticFieldCount = 0;
            instanceFieldCount = 0;
            directMethodCount = 0;
            virtualMethodCount = 0;
        } else
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(classDataOffset);
            staticFieldCount = reader.readSmallUleb128();
            instanceFieldCount = reader.readSmallUleb128();
            directMethodCount = reader.readSmallUleb128();
            virtualMethodCount = reader.readSmallUleb128();
            staticFieldsOffset = reader.getOffset();
        }
        if(hiddenApiRestrictionsOffset != 0)
            hiddenApiRestrictionsReader = new HiddenApiRestrictionsReader(hiddenApiRestrictionsOffset);
        else
            hiddenApiRestrictionsReader = null;
    }

    public String getType()
    {
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readSmallUint(classDefOffset + 0));
    }

    public String getSuperclass()
    {
        return (String)dexFile.getTypeSection().getOptional(dexFile.getBuffer().readOptionalUint(classDefOffset + 8));
    }

    public int getAccessFlags()
    {
        return dexFile.getBuffer().readSmallUint(classDefOffset + 4);
    }

    public String getSourceFile()
    {
        return (String)dexFile.getStringSection().getOptional(dexFile.getBuffer().readOptionalUint(classDefOffset + 16));
    }

    public List getInterfaces()
    {
        final int interfacesOffset = dexFile.getBuffer().readSmallUint(classDefOffset + 12);
        if(interfacesOffset > 0)
        {
            final int size = dexFile.getDataBuffer().readSmallUint(interfacesOffset);
            return new AbstractList() {

                public String get(int index)
                {
                    return (String)dexFile.getTypeSection().get(dexFile.getDataBuffer().readUshort(interfacesOffset + 4 + 2 * index));
                }

                public int size()
                {
                    return size;
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final int val$interfacesOffset;
                final int val$size;
                final DexBackedClassDef this$0;

            
            {
                this.this$0 = DexBackedClassDef.this;
                interfacesOffset = i;
                size = j;
                super();
            }
            }
;
        } else
        {
            return ImmutableList.of();
        }
    }

    public Set getAnnotations()
    {
        return getAnnotationsDirectory().getClassAnnotations();
    }

    public Iterable getStaticFields()
    {
        return getStaticFields(true);
    }

    public Iterable getStaticFields(final boolean skipDuplicates)
    {
        if(staticFieldCount > 0)
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(staticFieldsOffset);
            final AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
            final int staticInitialValuesOffset = dexFile.getBuffer().readSmallUint(classDefOffset + 28);
            final int fieldsStartOffset = reader.getOffset();
            final Iterator hiddenApiRestrictionIterator = hiddenApiRestrictionsReader != null ? ((Iterator) (hiddenApiRestrictionsReader.getRestrictionsForStaticFields())) : null;
            return new Iterable() {

                public Iterator iterator()
                {
                    org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator annotationIterator = annotationsDirectory.getFieldAnnotationIterator();
                    EncodedArrayItemIterator staticInitialValueIterator = EncodedArrayItemIterator.newOrEmpty(dexFile, staticInitialValuesOffset);
                    return new VariableSizeLookaheadIterator(staticInitialValueIterator, annotationIterator) {

                        protected DexBackedField readNextItem(DexReader reader)
                        {
                            DexBackedField item;
                            FieldReference currentField;
                            FieldReference nextField;
                            do
                            {
                                if(++count > staticFieldCount)
                                {
                                    instanceFieldsOffset = reader.getOffset();
                                    return (DexBackedField)endOfData();
                                }
                                int hiddenApiRestrictions = 7;
                                if(hiddenApiRestrictionIterator != null)
                                    hiddenApiRestrictions = ((Integer)hiddenApiRestrictionIterator.next()).intValue();
                                item = new DexBackedField(dexFile, reader, _fld0, previousIndex, staticInitialValueIterator, annotationIterator, hiddenApiRestrictions);
                                currentField = previousField;
                                nextField = ImmutableFieldReference.of(item);
                                previousField = nextField;
                                previousIndex = item.fieldIndex;
                            } while(skipDuplicates && currentField != null && currentField.equals(nextField));
                            return item;
                        }

                        protected volatile Object readNextItem(DexReader dexreader)
                        {
                            return readNextItem(dexreader);
                        }

                        private int count;
                        private FieldReference previousField;
                        private int previousIndex;
                        final EncodedArrayItemIterator val$staticInitialValueIterator;
                        final org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator val$annotationIterator;
                        final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        staticInitialValueIterator = encodedarrayitemiterator;
                        annotationIterator = annotationiterator;
                        super(buffer, offset);
                    }
                    }
;
                }

                final AnnotationsDirectory val$annotationsDirectory;
                final int val$staticInitialValuesOffset;
                final int val$fieldsStartOffset;
                final Iterator val$hiddenApiRestrictionIterator;
                final boolean val$skipDuplicates;
                final DexBackedClassDef this$0;

            
            {
                this.this$0 = DexBackedClassDef.this;
                annotationsDirectory = annotationsdirectory;
                staticInitialValuesOffset = i;
                fieldsStartOffset = j;
                hiddenApiRestrictionIterator = iterator1;
                skipDuplicates = flag;
                super();
            }
            }
;
        } else
        {
            instanceFieldsOffset = staticFieldsOffset;
            return ImmutableSet.of();
        }
    }

    public Iterable getInstanceFields()
    {
        return getInstanceFields(true);
    }

    public Iterable getInstanceFields(final boolean skipDuplicates)
    {
        if(instanceFieldCount > 0)
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(getInstanceFieldsOffset());
            final AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
            final int fieldsStartOffset = reader.getOffset();
            final Iterator hiddenApiRestrictionIterator = hiddenApiRestrictionsReader != null ? hiddenApiRestrictionsReader.getRestrictionsForInstanceFields() : null;
            return new Iterable() {

                public Iterator iterator()
                {
                    org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator annotationIterator = annotationsDirectory.getFieldAnnotationIterator();
                    return new VariableSizeLookaheadIterator(fieldsStartOffset, annotationIterator) {

                        protected DexBackedField readNextItem(DexReader reader)
                        {
                            DexBackedField item;
                            FieldReference currentField;
                            FieldReference nextField;
                            do
                            {
                                if(++count > instanceFieldCount)
                                {
                                    directMethodsOffset = reader.getOffset();
                                    return (DexBackedField)endOfData();
                                }
                                int hiddenApiRestrictions = 7;
                                if(hiddenApiRestrictionIterator != null)
                                    hiddenApiRestrictions = ((Integer)hiddenApiRestrictionIterator.next()).intValue();
                                item = new DexBackedField(dexFile, reader, _fld0, previousIndex, annotationIterator, hiddenApiRestrictions);
                                currentField = previousField;
                                nextField = ImmutableFieldReference.of(item);
                                previousField = nextField;
                                previousIndex = item.fieldIndex;
                            } while(skipDuplicates && currentField != null && currentField.equals(nextField));
                            return item;
                        }

                        protected volatile Object readNextItem(DexReader dexreader)
                        {
                            return readNextItem(dexreader);
                        }

                        private int count;
                        private FieldReference previousField;
                        private int previousIndex;
                        final org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator val$annotationIterator;
                        final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        annotationIterator = annotationiterator;
                        super(buffer, offset);
                    }
                    }
;
                }

                final AnnotationsDirectory val$annotationsDirectory;
                final int val$fieldsStartOffset;
                final Iterator val$hiddenApiRestrictionIterator;
                final boolean val$skipDuplicates;
                final DexBackedClassDef this$0;

            
            {
                this.this$0 = DexBackedClassDef.this;
                annotationsDirectory = annotationsdirectory;
                fieldsStartOffset = i;
                hiddenApiRestrictionIterator = iterator1;
                skipDuplicates = flag;
                super();
            }
            }
;
        }
        if(instanceFieldsOffset > 0)
            directMethodsOffset = instanceFieldsOffset;
        return ImmutableSet.of();
    }

    public Iterable getFields()
    {
        return Iterables.concat(getStaticFields(), getInstanceFields());
    }

    public Iterable getDirectMethods()
    {
        return getDirectMethods(true);
    }

    public Iterable getDirectMethods(final boolean skipDuplicates)
    {
        if(directMethodCount > 0)
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(getDirectMethodsOffset());
            final AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
            final int methodsStartOffset = reader.getOffset();
            final Iterator hiddenApiRestrictionIterator = hiddenApiRestrictionsReader != null ? hiddenApiRestrictionsReader.getRestrictionsForDirectMethods() : null;
            return new Iterable() {

                public Iterator iterator()
                {
                    org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator methodAnnotationIterator = annotationsDirectory.getMethodAnnotationIterator();
                    org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator parameterAnnotationIterator = annotationsDirectory.getParameterAnnotationIterator();
                    return new VariableSizeLookaheadIterator(methodAnnotationIterator, parameterAnnotationIterator) {

                        protected DexBackedMethod readNextItem(DexReader reader)
                        {
                            DexBackedMethod item;
                            MethodReference currentMethod;
                            MethodReference nextMethod;
                            do
                            {
                                if(++count > directMethodCount)
                                {
                                    virtualMethodsOffset = reader.getOffset();
                                    return (DexBackedMethod)endOfData();
                                }
                                int hiddenApiRestrictions = 7;
                                if(hiddenApiRestrictionIterator != null)
                                    hiddenApiRestrictions = ((Integer)hiddenApiRestrictionIterator.next()).intValue();
                                item = new DexBackedMethod(dexFile, reader, _fld0, previousIndex, methodAnnotationIterator, parameterAnnotationIterator, hiddenApiRestrictions);
                                currentMethod = previousMethod;
                                nextMethod = ImmutableMethodReference.of(item);
                                previousMethod = nextMethod;
                                previousIndex = item.methodIndex;
                            } while(skipDuplicates && currentMethod != null && currentMethod.equals(nextMethod));
                            return item;
                        }

                        protected volatile Object readNextItem(DexReader dexreader)
                        {
                            return readNextItem(dexreader);
                        }

                        private int count;
                        private MethodReference previousMethod;
                        private int previousIndex;
                        final org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator val$methodAnnotationIterator;
                        final org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator val$parameterAnnotationIterator;
                        final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        methodAnnotationIterator = annotationiterator;
                        parameterAnnotationIterator = annotationiterator1;
                        super(buffer, offset);
                    }
                    }
;
                }

                final AnnotationsDirectory val$annotationsDirectory;
                final int val$methodsStartOffset;
                final Iterator val$hiddenApiRestrictionIterator;
                final boolean val$skipDuplicates;
                final DexBackedClassDef this$0;

            
            {
                this.this$0 = DexBackedClassDef.this;
                annotationsDirectory = annotationsdirectory;
                methodsStartOffset = i;
                hiddenApiRestrictionIterator = iterator1;
                skipDuplicates = flag;
                super();
            }
            }
;
        }
        if(directMethodsOffset > 0)
            virtualMethodsOffset = directMethodsOffset;
        return ImmutableSet.of();
    }

    public Iterable getVirtualMethods(final boolean skipDuplicates)
    {
        if(virtualMethodCount > 0)
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(getVirtualMethodsOffset());
            final AnnotationsDirectory annotationsDirectory = getAnnotationsDirectory();
            final int methodsStartOffset = reader.getOffset();
            final Iterator hiddenApiRestrictionIterator = hiddenApiRestrictionsReader != null ? hiddenApiRestrictionsReader.getRestrictionsForVirtualMethods() : null;
            return new Iterable() {

                public Iterator iterator()
                {
                    return new VariableSizeLookaheadIterator(dexFile.getDataBuffer(), methodsStartOffset) {

                        protected DexBackedMethod readNextItem(DexReader reader)
                        {
                            DexBackedMethod item;
                            MethodReference currentMethod;
                            MethodReference nextMethod;
                            do
                            {
                                if(++count > virtualMethodCount)
                                    return (DexBackedMethod)endOfData();
                                int hiddenApiRestrictions = 7;
                                if(hiddenApiRestrictionIterator != null)
                                    hiddenApiRestrictions = ((Integer)hiddenApiRestrictionIterator.next()).intValue();
                                item = new DexBackedMethod(dexFile, reader, _fld0, previousIndex, methodAnnotationIterator, parameterAnnotationIterator, hiddenApiRestrictions);
                                currentMethod = previousMethod;
                                nextMethod = ImmutableMethodReference.of(item);
                                previousMethod = nextMethod;
                                previousIndex = item.methodIndex;
                            } while(skipDuplicates && currentMethod != null && currentMethod.equals(nextMethod));
                            return item;
                        }

                        protected volatile Object readNextItem(DexReader dexreader)
                        {
                            return readNextItem(dexreader);
                        }

                        private int count;
                        private MethodReference previousMethod;
                        private int previousIndex;
                        final _cls5 this$1;

                    
                    {
                        this.this$1 = _cls5.this;
                        super(buffer, offset);
                    }
                    }
;
                }

                final org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator methodAnnotationIterator;
                final org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator parameterAnnotationIterator;
                final AnnotationsDirectory val$annotationsDirectory;
                final int val$methodsStartOffset;
                final Iterator val$hiddenApiRestrictionIterator;
                final boolean val$skipDuplicates;
                final DexBackedClassDef this$0;

            
            {
                this.this$0 = DexBackedClassDef.this;
                annotationsDirectory = annotationsdirectory;
                methodsStartOffset = i;
                hiddenApiRestrictionIterator = iterator1;
                skipDuplicates = flag;
                super();
                methodAnnotationIterator = annotationsDirectory.getMethodAnnotationIterator();
                parameterAnnotationIterator = annotationsDirectory.getParameterAnnotationIterator();
            }
            }
;
        } else
        {
            return ImmutableSet.of();
        }
    }

    public Iterable getVirtualMethods()
    {
        return getVirtualMethods(true);
    }

    public Iterable getMethods()
    {
        return Iterables.concat(getDirectMethods(), getVirtualMethods());
    }

    private AnnotationsDirectory getAnnotationsDirectory()
    {
        if(annotationsDirectory == null)
        {
            int annotationsDirectoryOffset = dexFile.getBuffer().readSmallUint(classDefOffset + 20);
            annotationsDirectory = AnnotationsDirectory.newOrEmpty(dexFile, annotationsDirectoryOffset);
        }
        return annotationsDirectory;
    }

    private int getInstanceFieldsOffset()
    {
        if(instanceFieldsOffset > 0)
        {
            return instanceFieldsOffset;
        } else
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(staticFieldsOffset);
            DexBackedField.skipFields(reader, staticFieldCount);
            instanceFieldsOffset = reader.getOffset();
            return instanceFieldsOffset;
        }
    }

    private int getDirectMethodsOffset()
    {
        if(directMethodsOffset > 0)
        {
            return directMethodsOffset;
        } else
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(getInstanceFieldsOffset());
            DexBackedField.skipFields(reader, instanceFieldCount);
            directMethodsOffset = reader.getOffset();
            return directMethodsOffset;
        }
    }

    private int getVirtualMethodsOffset()
    {
        if(virtualMethodsOffset > 0)
        {
            return virtualMethodsOffset;
        } else
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(getDirectMethodsOffset());
            DexBackedMethod.skipMethods(reader, directMethodCount);
            virtualMethodsOffset = reader.getOffset();
            return virtualMethodsOffset;
        }
    }

    public int getSize()
    {
        int size = 32;
        size += 4;
        int interfacesLength = getInterfaces().size();
        if(interfacesLength > 0)
            size = (size += 4) + interfacesLength * 2;
        AnnotationsDirectory directory = getAnnotationsDirectory();
        if(!AnnotationsDirectory.EMPTY.equals(directory))
        {
            size += 16;
            Set classAnnotations = directory.getClassAnnotations();
            if(!classAnnotations.isEmpty())
                size = (size += 4) + classAnnotations.size() * 4;
        }
        int staticInitialValuesOffset = dexFile.getBuffer().readSmallUint(classDefOffset + 28);
        if(staticInitialValuesOffset != 0)
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(staticInitialValuesOffset);
            size += reader.peekSmallUleb128Size();
        }
        int classDataOffset = dexFile.getBuffer().readSmallUint(classDefOffset + 24);
        if(classDataOffset > 0)
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(classDataOffset);
            reader.readSmallUleb128();
            reader.readSmallUleb128();
            reader.readSmallUleb128();
            reader.readSmallUleb128();
            size += reader.getOffset() - classDataOffset;
        }
        for(Iterator iterator = getFields().iterator(); iterator.hasNext();)
        {
            DexBackedField dexBackedField = (DexBackedField)iterator.next();
            size += dexBackedField.getSize();
        }

        for(Iterator iterator1 = getMethods().iterator(); iterator1.hasNext();)
        {
            DexBackedMethod dexBackedMethod = (DexBackedMethod)iterator1.next();
            size += dexBackedMethod.getSize();
        }

        return size;
    }

    static final int NO_HIDDEN_API_RESTRICTIONS = 7;
    public final DexBackedDexFile dexFile;
    private final int classDefOffset;
    private final HiddenApiRestrictionsReader hiddenApiRestrictionsReader;
    private final int staticFieldsOffset;
    private int instanceFieldsOffset;
    private int directMethodsOffset;
    private int virtualMethodsOffset;
    private final int staticFieldCount;
    private final int instanceFieldCount;
    private final int directMethodCount;
    private final int virtualMethodCount;
    private AnnotationsDirectory annotationsDirectory;







}
