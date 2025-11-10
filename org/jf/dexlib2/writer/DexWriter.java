// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexWriter.java

package org.jf.dexlib2.writer;

import com.google.common.collect.*;
import com.google.common.primitives.Ints;
import java.io.*;
import java.nio.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.zip.Adler32;
import org.jf.dexlib2.*;
import org.jf.dexlib2.base.BaseAnnotation;
import org.jf.dexlib2.base.BaseAnnotationElement;
import org.jf.dexlib2.builder.MutableMethodImplementation;
import org.jf.dexlib2.builder.instruction.BuilderInstruction31c;
import org.jf.dexlib2.dexbacked.raw.*;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.debug.DebugItem;
import org.jf.dexlib2.iface.debug.LineNumber;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.util.InstructionUtil;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.dexlib2.writer.io.DeferredOutputStream;
import org.jf.dexlib2.writer.io.DeferredOutputStreamFactory;
import org.jf.dexlib2.writer.io.DexDataStore;
import org.jf.dexlib2.writer.io.MemoryDeferredOutputStream;
import org.jf.dexlib2.writer.util.TryListBuilder;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer:
//            IndexSection, DexDataWriter, DebugWriter, InstructionWriter, 
//            StringSection, TypeSection, ProtoSection, FieldSection, 
//            MethodSection, ClassSection, CallSiteSection, MethodHandleSection, 
//            TypeListSection, EncodedArraySection, AnnotationSection, AnnotationSetSection, 
//            EncodedValueWriter

public abstract class DexWriter
{
    public abstract class SectionProvider
    {

        public abstract StringSection getStringSection();

        public abstract TypeSection getTypeSection();

        public abstract ProtoSection getProtoSection();

        public abstract FieldSection getFieldSection();

        public abstract MethodSection getMethodSection();

        public abstract ClassSection getClassSection();

        public abstract CallSiteSection getCallSiteSection();

        public abstract MethodHandleSection getMethodHandleSection();

        public abstract TypeListSection getTypeListSection();

        public abstract AnnotationSection getAnnotationSection();

        public abstract AnnotationSetSection getAnnotationSetSection();

        public abstract EncodedArraySection getEncodedArraySection();

        final DexWriter this$0;

        public SectionProvider()
        {
            this.this$0 = DexWriter.this;
            super();
        }
    }

    private static class CodeItemOffset
    {

        Object method;
        int codeOffset;

        private CodeItemOffset(Object method, int codeOffset)
        {
            this.codeOffset = codeOffset;
            this.method = method;
        }

    }

    private static class RestrictionsWriter
    {

        public void finishClass()
            throws IOException
        {
            if(!writeRestrictionsForClass)
                offsetsWriter.writeInt(0);
            writeRestrictionsForClass = false;
            pendingBlankEntries = 0;
        }

        private void addBlankEntry()
            throws IOException
        {
            if(writeRestrictionsForClass)
                restrictionsWriter.writeUleb128(HiddenApiRestriction.WHITELIST.getValue());
            else
                pendingBlankEntries++;
        }

        public void writeRestriction(Set hiddenApiRestrictions)
            throws IOException
        {
            if(hiddenApiRestrictions.isEmpty())
            {
                addBlankEntry();
                return;
            }
            if(!writeRestrictionsForClass)
            {
                writeRestrictionsForClass = true;
                offsetsWriter.writeInt(restrictionsWriter.getPosition() - startOffset);
                for(int i = 0; i < pendingBlankEntries; i++)
                    restrictionsWriter.writeUleb128(HiddenApiRestriction.WHITELIST.getValue());

                pendingBlankEntries = 0;
            }
            restrictionsWriter.writeUleb128(HiddenApiRestriction.combineFlags(hiddenApiRestrictions));
        }

        public void close()
            throws IOException
        {
            DexDataWriter writer;
            writer = null;
            offsetsWriter.close();
            writer = DexWriter.outputAt(dataStore, startOffset);
            writer.writeInt(restrictionsWriter.getPosition() - startOffset);
            if(writer != null)
                writer.close();
            break MISSING_BLOCK_LABEL_59;
            Exception exception;
            exception;
            if(writer != null)
                writer.close();
            throw exception;
        }

        private final int startOffset;
        private final DexDataStore dataStore;
        private final DexDataWriter offsetsWriter;
        private final DexDataWriter restrictionsWriter;
        private boolean writeRestrictionsForClass;
        private int pendingBlankEntries;

        public RestrictionsWriter(DexDataStore dataStore, DexDataWriter offsetWriter, int numClasses)
            throws IOException
        {
            writeRestrictionsForClass = false;
            pendingBlankEntries = 0;
            startOffset = offsetWriter.getPosition();
            this.dataStore = dataStore;
            restrictionsWriter = offsetWriter;
            int offsetsSize = numClasses * 4;
            restrictionsWriter.writeInt(0);
            offsetsWriter = DexWriter.outputAt(dataStore, restrictionsWriter.getPosition());
            for(int i = 0; i < offsetsSize; i++)
                restrictionsWriter.write(0);

            restrictionsWriter.flush();
        }
    }

    protected class InternalEncodedValueWriter extends EncodedValueWriter
    {

        protected void writeEncodedValue(Object encodedValue)
            throws IOException
        {
            DexWriter.this.writeEncodedValue(this, encodedValue);
        }

        final DexWriter this$0;

        private InternalEncodedValueWriter(DexDataWriter writer)
        {
            this.this$0 = DexWriter.this;
            super(writer, stringSection, typeSection, fieldSection, methodSection, protoSection, methodHandleSection, annotationSection);
        }

    }


    protected DexWriter(Opcodes opcodes)
    {
        stringIndexSectionOffset = 0;
        typeSectionOffset = 0;
        protoSectionOffset = 0;
        fieldSectionOffset = 0;
        methodSectionOffset = 0;
        classIndexSectionOffset = 0;
        callSiteSectionOffset = 0;
        methodHandleSectionOffset = 0;
        stringDataSectionOffset = 0;
        classDataSectionOffset = 0;
        typeListSectionOffset = 0;
        encodedArraySectionOffset = 0;
        annotationSectionOffset = 0;
        annotationSetSectionOffset = 0;
        annotationSetRefSectionOffset = 0;
        annotationDirectorySectionOffset = 0;
        debugSectionOffset = 0;
        codeSectionOffset = 0;
        hiddenApiRestrictionsOffset = 0;
        mapSectionOffset = 0;
        hasHiddenApiRestrictions = false;
        numAnnotationSetRefItems = 0;
        numAnnotationDirectoryItems = 0;
        numDebugInfoItems = 0;
        numCodeItemItems = 0;
        numClassDataItems = 0;
        callSiteComparator = new Comparator() {

            public int compare(java.util.Map.Entry o1, java.util.Map.Entry o2)
            {
                int offset1 = encodedArraySection.getItemOffset(callSiteSection.getEncodedCallSite((CallSiteReference)o1.getKey()));
                int offset2 = encodedArraySection.getItemOffset(callSiteSection.getEncodedCallSite((CallSiteReference)o2.getKey()));
                return Ints.compare(offset1, offset2);
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((java.util.Map.Entry)obj, (java.util.Map.Entry)obj1);
            }

            final DexWriter this$0;

            
            {
                this.this$0 = DexWriter.this;
                super();
            }
        }
;
        this.opcodes = opcodes;
        SectionProvider sectionProvider = getSectionProvider();
        stringSection = sectionProvider.getStringSection();
        typeSection = sectionProvider.getTypeSection();
        protoSection = sectionProvider.getProtoSection();
        fieldSection = sectionProvider.getFieldSection();
        methodSection = sectionProvider.getMethodSection();
        classSection = sectionProvider.getClassSection();
        callSiteSection = sectionProvider.getCallSiteSection();
        methodHandleSection = sectionProvider.getMethodHandleSection();
        typeListSection = sectionProvider.getTypeListSection();
        annotationSection = sectionProvider.getAnnotationSection();
        annotationSetSection = sectionProvider.getAnnotationSetSection();
        encodedArraySection = sectionProvider.getEncodedArraySection();
        overflowableSections = (new IndexSection[] {
            typeSection, protoSection, fieldSection, methodSection, callSiteSection, methodHandleSection
        });
    }

    protected abstract SectionProvider getSectionProvider();

    protected abstract void writeEncodedValue(InternalEncodedValueWriter internalencodedvaluewriter, Object obj)
        throws IOException;

    private static Comparator comparableKeyComparator()
    {
        return new Comparator() {

            public int compare(java.util.Map.Entry o1, java.util.Map.Entry o2)
            {
                return ((Comparable)o1.getKey()).compareTo(o2.getKey());
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((java.util.Map.Entry)obj, (java.util.Map.Entry)obj1);
            }

        }
;
    }

    private int getDataSectionOffset()
    {
        return 112 + stringSection.getItemCount() * 4 + typeSection.getItemCount() * 4 + protoSection.getItemCount() * 12 + fieldSection.getItemCount() * 8 + methodSection.getItemCount() * 8 + classSection.getItemCount() * 32 + callSiteSection.getItemCount() * 4 + methodHandleSection.getItemCount() * 8;
    }

    public List getMethodReferences()
    {
        List methodReferences = Lists.newArrayList();
        java.util.Map.Entry methodReference;
        for(Iterator iterator = methodSection.getItems().iterator(); iterator.hasNext(); methodReferences.add(DexFormatter.INSTANCE.getMethodDescriptor((MethodReference)methodReference.getKey())))
            methodReference = (java.util.Map.Entry)iterator.next();

        return methodReferences;
    }

    public List getFieldReferences()
    {
        List fieldReferences = Lists.newArrayList();
        java.util.Map.Entry fieldReference;
        for(Iterator iterator = fieldSection.getItems().iterator(); iterator.hasNext(); fieldReferences.add(DexFormatter.INSTANCE.getFieldDescriptor((FieldReference)fieldReference.getKey())))
            fieldReference = (java.util.Map.Entry)iterator.next();

        return fieldReferences;
    }

    public List getTypeReferences()
    {
        List classReferences = Lists.newArrayList();
        java.util.Map.Entry typeReference;
        for(Iterator iterator = typeSection.getItems().iterator(); iterator.hasNext(); classReferences.add(((CharSequence)typeReference.getKey()).toString()))
            typeReference = (java.util.Map.Entry)iterator.next();

        return classReferences;
    }

    public boolean hasOverflowed()
    {
        return hasOverflowed(0x10000);
    }

    public boolean hasOverflowed(int maxPoolSize)
    {
        IndexSection aindexsection[] = overflowableSections;
        int i = aindexsection.length;
        for(int j = 0; j < i; j++)
        {
            IndexSection section = aindexsection[j];
            if(section.getItemCount() > maxPoolSize)
                return true;
        }

        return false;
    }

    public void writeTo(DexDataStore dest)
        throws IOException
    {
        writeTo(dest, MemoryDeferredOutputStream.getFactory());
    }

    public void writeTo(DexDataStore dest, DeferredOutputStreamFactory tempFactory)
        throws IOException
    {
        int dataSectionOffset;
        DexDataWriter headerWriter;
        DexDataWriter indexWriter;
        DexDataWriter offsetWriter;
        dataSectionOffset = getDataSectionOffset();
        headerWriter = outputAt(dest, 0);
        indexWriter = outputAt(dest, 112);
        offsetWriter = outputAt(dest, dataSectionOffset);
        DexDataWriter methodHandleWriter;
        writeStrings(indexWriter, offsetWriter);
        writeTypes(indexWriter);
        writeTypeLists(offsetWriter);
        writeProtos(indexWriter);
        writeFields(indexWriter);
        writeMethods(indexWriter);
        methodHandleWriter = outputAt(dest, indexWriter.getPosition() + classSection.getItemCount() * 32 + callSiteSection.getItemCount() * 4);
        writeMethodHandles(methodHandleWriter);
        methodHandleWriter.close();
        break MISSING_BLOCK_LABEL_125;
        Exception exception;
        exception;
        methodHandleWriter.close();
        throw exception;
        DexDataWriter callSiteWriter;
        writeEncodedArrays(offsetWriter);
        callSiteWriter = outputAt(dest, indexWriter.getPosition() + classSection.getItemCount() * 32);
        writeCallSites(callSiteWriter);
        callSiteWriter.close();
        break MISSING_BLOCK_LABEL_179;
        Exception exception1;
        exception1;
        callSiteWriter.close();
        throw exception1;
        writeAnnotations(offsetWriter);
        writeAnnotationSets(offsetWriter);
        writeAnnotationSetRefs(offsetWriter);
        writeAnnotationDirectories(offsetWriter);
        writeDebugAndCodeItems(offsetWriter, tempFactory.makeDeferredOutputStream());
        writeClasses(dest, indexWriter, offsetWriter);
        writeMapItem(offsetWriter);
        writeHeader(headerWriter, dataSectionOffset, offsetWriter.getPosition());
        headerWriter.close();
        indexWriter.close();
        offsetWriter.close();
        break MISSING_BLOCK_LABEL_280;
        Exception exception2;
        exception2;
        headerWriter.close();
        indexWriter.close();
        offsetWriter.close();
        throw exception2;
        updateSignature(dest);
        updateChecksum(dest);
        dest.close();
        break MISSING_BLOCK_LABEL_310;
        Exception exception3;
        exception3;
        dest.close();
        throw exception3;
    }

    private void updateSignature(DexDataStore dataStore)
        throws IOException
    {
        MessageDigest md;
        try
        {
            md = MessageDigest.getInstance("SHA-1");
        }
        catch(NoSuchAlgorithmException ex)
        {
            throw new RuntimeException(ex);
        }
        byte buffer[] = new byte[4096];
        InputStream input = dataStore.readAt(32);
        for(int bytesRead = input.read(buffer); bytesRead >= 0; bytesRead = input.read(buffer))
            md.update(buffer, 0, bytesRead);

        byte signature[] = md.digest();
        if(signature.length != 20)
        {
            throw new RuntimeException((new StringBuilder()).append("unexpected digest write: ").append(signature.length).append(" bytes").toString());
        } else
        {
            OutputStream output = dataStore.outputAt(12);
            output.write(signature);
            output.close();
            return;
        }
    }

    private void updateChecksum(DexDataStore dataStore)
        throws IOException
    {
        Adler32 a32 = new Adler32();
        byte buffer[] = new byte[4096];
        InputStream input = dataStore.readAt(12);
        for(int bytesRead = input.read(buffer); bytesRead >= 0; bytesRead = input.read(buffer))
            a32.update(buffer, 0, bytesRead);

        OutputStream output = dataStore.outputAt(8);
        DexDataWriter.writeInt(output, (int)a32.getValue());
        output.close();
    }

    private static DexDataWriter outputAt(DexDataStore dataStore, int filePosition)
        throws IOException
    {
        return new DexDataWriter(dataStore.outputAt(filePosition), filePosition);
    }

    private void writeStrings(DexDataWriter indexWriter, DexDataWriter offsetWriter)
        throws IOException
    {
        stringIndexSectionOffset = indexWriter.getPosition();
        stringDataSectionOffset = offsetWriter.getPosition();
        int index = 0;
        List stringEntries = Lists.newArrayList(stringSection.getItems());
        Collections.sort(stringEntries, toStringKeyComparator);
        for(Iterator iterator = stringEntries.iterator(); iterator.hasNext(); offsetWriter.write(0))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(index++));
            indexWriter.writeInt(offsetWriter.getPosition());
            String stringValue = ((CharSequence)entry.getKey()).toString();
            offsetWriter.writeUleb128(stringValue.length());
            offsetWriter.writeString(stringValue);
        }

    }

    private void writeTypes(DexDataWriter writer)
        throws IOException
    {
        typeSectionOffset = writer.getPosition();
        int index = 0;
        List typeEntries = Lists.newArrayList(typeSection.getItems());
        Collections.sort(typeEntries, toStringKeyComparator);
        java.util.Map.Entry entry;
        for(Iterator iterator = typeEntries.iterator(); iterator.hasNext(); writer.writeInt(stringSection.getItemIndex((CharSequence)typeSection.getString((CharSequence)entry.getKey()))))
        {
            entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(index++));
        }

    }

    private void writeProtos(DexDataWriter writer)
        throws IOException
    {
        protoSectionOffset = writer.getPosition();
        int index = 0;
        List protoEntries = Lists.newArrayList(protoSection.getItems());
        Collections.sort(protoEntries, comparableKeyComparator());
        MethodProtoReference key;
        for(Iterator iterator = protoEntries.iterator(); iterator.hasNext(); writer.writeInt(typeListSection.getNullableItemOffset(protoSection.getParameters(key))))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(index++));
            key = (MethodProtoReference)entry.getKey();
            writer.writeInt(stringSection.getItemIndex((CharSequence)protoSection.getShorty(key)));
            writer.writeInt(typeSection.getItemIndex((CharSequence)protoSection.getReturnType(key)));
        }

    }

    private void writeFields(DexDataWriter writer)
        throws IOException
    {
        fieldSectionOffset = writer.getPosition();
        int index = 0;
        List fieldEntries = Lists.newArrayList(fieldSection.getItems());
        Collections.sort(fieldEntries, comparableKeyComparator());
        FieldReference key;
        for(Iterator iterator = fieldEntries.iterator(); iterator.hasNext(); writer.writeInt(stringSection.getItemIndex((CharSequence)fieldSection.getName(key))))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(index++));
            key = (FieldReference)entry.getKey();
            writer.writeUshort(typeSection.getItemIndex((CharSequence)fieldSection.getDefiningClass(key)));
            writer.writeUshort(typeSection.getItemIndex((CharSequence)fieldSection.getFieldType(key)));
        }

    }

    private void writeMethods(DexDataWriter writer)
        throws IOException
    {
        methodSectionOffset = writer.getPosition();
        int index = 0;
        List methodEntries = Lists.newArrayList(methodSection.getItems());
        Collections.sort(methodEntries, comparableKeyComparator());
        MethodReference key;
        for(Iterator iterator = methodEntries.iterator(); iterator.hasNext(); writer.writeInt(stringSection.getItemIndex((CharSequence)methodSection.getName(key))))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(index++));
            key = (MethodReference)entry.getKey();
            writer.writeUshort(typeSection.getItemIndex((CharSequence)methodSection.getDefiningClass(key)));
            writer.writeUshort(protoSection.getItemIndex(methodSection.getPrototype(key)));
        }

    }

    private void writeClasses(DexDataStore dataStore, DexDataWriter indexWriter, DexDataWriter offsetWriter)
        throws IOException
    {
        List classEntries;
        RestrictionsWriter restrictionsWriter;
        classIndexSectionOffset = indexWriter.getPosition();
        classDataSectionOffset = offsetWriter.getPosition();
        classEntries = Lists.newArrayList(classSection.getItems());
        Collections.sort(classEntries, comparableKeyComparator());
        int index = 0;
        for(Iterator iterator = classEntries.iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry key = (java.util.Map.Entry)iterator.next();
            index = writeClass(indexWriter, offsetWriter, index, key);
        }

        if(!shouldWriteHiddenApiRestrictions())
            return;
        hiddenApiRestrictionsOffset = offsetWriter.getPosition();
        restrictionsWriter = new RestrictionsWriter(dataStore, offsetWriter, classEntries.size());
        for(Iterator iterator1 = classEntries.iterator(); iterator1.hasNext(); restrictionsWriter.finishClass())
        {
            java.util.Map.Entry key = (java.util.Map.Entry)iterator1.next();
            Object fieldKey;
            for(Iterator iterator2 = classSection.getSortedStaticFields((Comparable)key.getKey()).iterator(); iterator2.hasNext(); restrictionsWriter.writeRestriction(classSection.getFieldHiddenApiRestrictions(fieldKey)))
                fieldKey = iterator2.next();

            Object fieldKey;
            for(Iterator iterator3 = classSection.getSortedInstanceFields((Comparable)key.getKey()).iterator(); iterator3.hasNext(); restrictionsWriter.writeRestriction(classSection.getFieldHiddenApiRestrictions(fieldKey)))
                fieldKey = iterator3.next();

            Object methodKey;
            for(Iterator iterator4 = classSection.getSortedDirectMethods((Comparable)key.getKey()).iterator(); iterator4.hasNext(); restrictionsWriter.writeRestriction(classSection.getMethodHiddenApiRestrictions(methodKey)))
                methodKey = iterator4.next();

            Object methodKey;
            for(Iterator iterator5 = classSection.getSortedVirtualMethods((Comparable)key.getKey()).iterator(); iterator5.hasNext(); restrictionsWriter.writeRestriction(classSection.getMethodHiddenApiRestrictions(methodKey)))
                methodKey = iterator5.next();

        }

        restrictionsWriter.close();
        break MISSING_BLOCK_LABEL_434;
        Exception exception;
        exception;
        restrictionsWriter.close();
        throw exception;
    }

    private boolean shouldWriteHiddenApiRestrictions()
    {
        return hasHiddenApiRestrictions && opcodes.api >= 29;
    }

    private int writeClass(DexDataWriter indexWriter, DexDataWriter offsetWriter, int nextIndex, java.util.Map.Entry entry)
        throws IOException
    {
        if(entry == null)
            return nextIndex;
        if(((Integer)entry.getValue()).intValue() != -1)
            return nextIndex;
        Comparable key = (Comparable)entry.getKey();
        entry.setValue(Integer.valueOf(0));
        java.util.Map.Entry superEntry = classSection.getClassEntryByType(classSection.getSuperclass(key));
        nextIndex = writeClass(indexWriter, offsetWriter, nextIndex, superEntry);
        for(Iterator iterator = typeListSection.getTypes(classSection.getInterfaces(key)).iterator(); iterator.hasNext();)
        {
            CharSequence interfaceTypeKey = (CharSequence)iterator.next();
            java.util.Map.Entry interfaceEntry = classSection.getClassEntryByType(interfaceTypeKey);
            nextIndex = writeClass(indexWriter, offsetWriter, nextIndex, interfaceEntry);
        }

        entry.setValue(Integer.valueOf(nextIndex++));
        indexWriter.writeInt(typeSection.getItemIndex(classSection.getType(key)));
        indexWriter.writeInt(classSection.getAccessFlags(key));
        indexWriter.writeInt(typeSection.getNullableItemIndex(classSection.getSuperclass(key)));
        indexWriter.writeInt(typeListSection.getNullableItemOffset(classSection.getInterfaces(key)));
        indexWriter.writeInt(stringSection.getNullableItemIndex(classSection.getSourceFile(key)));
        indexWriter.writeInt(classSection.getAnnotationDirectoryOffset(key));
        Collection staticFields = classSection.getSortedStaticFields(key);
        Collection instanceFields = classSection.getSortedInstanceFields(key);
        Collection directMethods = classSection.getSortedDirectMethods(key);
        Collection virtualMethods = classSection.getSortedVirtualMethods(key);
        boolean classHasData = staticFields.size() > 0 || instanceFields.size() > 0 || directMethods.size() > 0 || virtualMethods.size() > 0;
        if(classHasData)
            indexWriter.writeInt(offsetWriter.getPosition());
        else
            indexWriter.writeInt(0);
        Object staticInitializers = classSection.getStaticInitializers(key);
        if(staticInitializers != null)
            indexWriter.writeInt(encodedArraySection.getItemOffset(staticInitializers));
        else
            indexWriter.writeInt(0);
        if(classHasData)
        {
            numClassDataItems++;
            offsetWriter.writeUleb128(staticFields.size());
            offsetWriter.writeUleb128(instanceFields.size());
            offsetWriter.writeUleb128(directMethods.size());
            offsetWriter.writeUleb128(virtualMethods.size());
            writeEncodedFields(offsetWriter, staticFields);
            writeEncodedFields(offsetWriter, instanceFields);
            writeEncodedMethods(offsetWriter, directMethods);
            writeEncodedMethods(offsetWriter, virtualMethods);
        }
        return nextIndex;
    }

    private void writeCallSites(DexDataWriter writer)
        throws IOException
    {
        callSiteSectionOffset = writer.getPosition();
        List callSiteEntries = Lists.newArrayList(callSiteSection.getItems());
        Collections.sort(callSiteEntries, callSiteComparator);
        int index = 0;
        java.util.Map.Entry callSite;
        for(Iterator iterator = callSiteEntries.iterator(); iterator.hasNext(); writer.writeInt(encodedArraySection.getItemOffset(callSiteSection.getEncodedCallSite((CallSiteReference)callSite.getKey()))))
        {
            callSite = (java.util.Map.Entry)iterator.next();
            callSite.setValue(Integer.valueOf(index++));
        }

    }

    private void writeMethodHandles(DexDataWriter writer)
        throws IOException
    {
        methodHandleSectionOffset = writer.getPosition();
        int index = 0;
        for(Iterator iterator = methodHandleSection.getItems().iterator(); iterator.hasNext(); writer.writeUshort(0))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(index++));
            MethodHandleReference methodHandleReference = (MethodHandleReference)entry.getKey();
            writer.writeUshort(methodHandleReference.getMethodHandleType());
            writer.writeUshort(0);
            int memberIndex;
            switch(methodHandleReference.getMethodHandleType())
            {
            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                memberIndex = fieldSection.getItemIndex(methodHandleSection.getFieldReference(methodHandleReference));
                break;

            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
                memberIndex = methodSection.getItemIndex(methodHandleSection.getMethodReference(methodHandleReference));
                break;

            default:
                throw new ExceptionWithContext("Invalid method handle type: %d", new Object[] {
                    Integer.valueOf(methodHandleReference.getMethodHandleType())
                });
            }
            writer.writeUshort(memberIndex);
        }

    }

    private void writeEncodedFields(DexDataWriter writer, Collection fields)
        throws IOException
    {
        int prevIndex = 0;
        for(Iterator iterator = fields.iterator(); iterator.hasNext();)
        {
            Object key = iterator.next();
            int index = fieldSection.getFieldIndex(key);
            if(!classSection.getFieldHiddenApiRestrictions(key).isEmpty())
                hasHiddenApiRestrictions = true;
            writer.writeUleb128(index - prevIndex);
            writer.writeUleb128(classSection.getFieldAccessFlags(key));
            prevIndex = index;
        }

    }

    private void writeEncodedMethods(DexDataWriter writer, Collection methods)
        throws IOException
    {
        int prevIndex = 0;
        for(Iterator iterator = methods.iterator(); iterator.hasNext();)
        {
            Object key = iterator.next();
            int index = methodSection.getMethodIndex(key);
            if(!classSection.getMethodHiddenApiRestrictions(key).isEmpty())
                hasHiddenApiRestrictions = true;
            writer.writeUleb128(index - prevIndex);
            writer.writeUleb128(classSection.getMethodAccessFlags(key));
            writer.writeUleb128(classSection.getCodeItemOffset(key));
            prevIndex = index;
        }

    }

    private void writeTypeLists(DexDataWriter writer)
        throws IOException
    {
        writer.align();
        typeListSectionOffset = writer.getPosition();
        for(Iterator iterator = typeListSection.getItems().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            writer.align();
            entry.setValue(Integer.valueOf(writer.getPosition()));
            Collection types = typeListSection.getTypes(entry.getKey());
            writer.writeInt(types.size());
            Iterator iterator1 = types.iterator();
            while(iterator1.hasNext()) 
            {
                CharSequence typeKey = (CharSequence)iterator1.next();
                writer.writeUshort(typeSection.getItemIndex(typeKey));
            }
        }

    }

    private void writeEncodedArrays(DexDataWriter writer)
        throws IOException
    {
        InternalEncodedValueWriter encodedValueWriter = new InternalEncodedValueWriter(writer);
        encodedArraySectionOffset = writer.getPosition();
        for(Iterator iterator = encodedArraySection.getItems().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(writer.getPosition()));
            List encodedArray = encodedArraySection.getEncodedValueList(entry.getKey());
            writer.writeUleb128(encodedArray.size());
            Iterator iterator1 = encodedArray.iterator();
            while(iterator1.hasNext()) 
            {
                Object value = iterator1.next();
                writeEncodedValue(encodedValueWriter, value);
            }
        }

    }

    private void writeAnnotations(DexDataWriter writer)
        throws IOException
    {
        InternalEncodedValueWriter encodedValueWriter = new InternalEncodedValueWriter(writer);
        annotationSectionOffset = writer.getPosition();
        for(Iterator iterator = annotationSection.getItems().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            entry.setValue(Integer.valueOf(writer.getPosition()));
            Annotation key = (Annotation)entry.getKey();
            writer.writeUbyte(annotationSection.getVisibility(key));
            writer.writeUleb128(typeSection.getItemIndex((CharSequence)annotationSection.getType(key)));
            Collection elements = Ordering.from(BaseAnnotationElement.BY_NAME).immutableSortedCopy(annotationSection.getElements(key));
            writer.writeUleb128(elements.size());
            Iterator iterator1 = elements.iterator();
            while(iterator1.hasNext()) 
            {
                AnnotationElement element = (AnnotationElement)iterator1.next();
                writer.writeUleb128(stringSection.getItemIndex((CharSequence)annotationSection.getElementName(element)));
                writeEncodedValue(encodedValueWriter, annotationSection.getElementValue(element));
            }
        }

    }

    private void writeAnnotationSets(DexDataWriter writer)
        throws IOException
    {
        writer.align();
        annotationSetSectionOffset = writer.getPosition();
        if(shouldCreateEmptyAnnotationSet())
            writer.writeInt(0);
        for(Iterator iterator = annotationSetSection.getItems().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Collection annotations = Ordering.from(BaseAnnotation.BY_TYPE).immutableSortedCopy(annotationSetSection.getAnnotations(entry.getKey()));
            writer.align();
            entry.setValue(Integer.valueOf(writer.getPosition()));
            writer.writeInt(annotations.size());
            Iterator iterator1 = annotations.iterator();
            while(iterator1.hasNext()) 
            {
                Annotation annotationKey = (Annotation)iterator1.next();
                writer.writeInt(annotationSection.getItemOffset(annotationKey));
            }
        }

    }

    private void writeAnnotationSetRefs(DexDataWriter writer)
        throws IOException
    {
        writer.align();
        annotationSetRefSectionOffset = writer.getPosition();
        HashMap internedItems = Maps.newHashMap();
        for(Iterator iterator = classSection.getSortedClasses().iterator(); iterator.hasNext();)
        {
            Comparable classKey = (Comparable)iterator.next();
            Iterator iterator1 = classSection.getSortedMethods(classKey).iterator();
            while(iterator1.hasNext()) 
            {
                Object methodKey = iterator1.next();
                List parameterAnnotations = classSection.getParameterAnnotations(methodKey);
                if(parameterAnnotations != null)
                {
                    Integer prev = (Integer)internedItems.get(parameterAnnotations);
                    if(prev != null)
                    {
                        classSection.setAnnotationSetRefListOffset(methodKey, prev.intValue());
                    } else
                    {
                        writer.align();
                        int position = writer.getPosition();
                        classSection.setAnnotationSetRefListOffset(methodKey, position);
                        internedItems.put(parameterAnnotations, Integer.valueOf(position));
                        numAnnotationSetRefItems++;
                        writer.writeInt(parameterAnnotations.size());
                        Iterator iterator2 = parameterAnnotations.iterator();
                        while(iterator2.hasNext()) 
                        {
                            Object annotationSetKey = iterator2.next();
                            if(annotationSetSection.getAnnotations(annotationSetKey).size() > 0)
                                writer.writeInt(annotationSetSection.getItemOffset(annotationSetKey));
                            else
                            if(shouldCreateEmptyAnnotationSet())
                                writer.writeInt(annotationSetSectionOffset);
                            else
                                writer.writeInt(0);
                        }
                    }
                }
            }
        }

    }

    private void writeAnnotationDirectories(DexDataWriter writer)
        throws IOException
    {
        writer.align();
        annotationDirectorySectionOffset = writer.getPosition();
        HashMap internedItems = Maps.newHashMap();
        ByteBuffer tempBuffer = ByteBuffer.allocate(0x10000);
        tempBuffer.order(ByteOrder.LITTLE_ENDIAN);
        Iterator iterator = classSection.getSortedClasses().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Comparable key = (Comparable)iterator.next();
            Collection fields = classSection.getSortedFields(key);
            Collection methods = classSection.getSortedMethods(key);
            int maxSize = fields.size() * 8 + methods.size() * 16;
            if(maxSize > tempBuffer.capacity())
            {
                tempBuffer = ByteBuffer.allocate(maxSize);
                tempBuffer.order(ByteOrder.LITTLE_ENDIAN);
            }
            tempBuffer.clear();
            int fieldAnnotations = 0;
            int methodAnnotations = 0;
            int parameterAnnotations = 0;
            Object classAnnotationKey = fields.iterator();
            do
            {
                if(!((Iterator) (classAnnotationKey)).hasNext())
                    break;
                Object field = ((Iterator) (classAnnotationKey)).next();
                Object fieldAnnotationsKey = classSection.getFieldAnnotations(field);
                if(fieldAnnotationsKey != null)
                {
                    fieldAnnotations++;
                    tempBuffer.putInt(fieldSection.getFieldIndex(field));
                    tempBuffer.putInt(annotationSetSection.getItemOffset(fieldAnnotationsKey));
                }
            } while(true);
            classAnnotationKey = methods.iterator();
            do
            {
                if(!((Iterator) (classAnnotationKey)).hasNext())
                    break;
                Object method = ((Iterator) (classAnnotationKey)).next();
                Object methodAnnotationsKey = classSection.getMethodAnnotations(method);
                if(methodAnnotationsKey != null)
                {
                    methodAnnotations++;
                    tempBuffer.putInt(methodSection.getMethodIndex(method));
                    tempBuffer.putInt(annotationSetSection.getItemOffset(methodAnnotationsKey));
                }
            } while(true);
            classAnnotationKey = methods.iterator();
            do
            {
                if(!((Iterator) (classAnnotationKey)).hasNext())
                    break;
                Object method = ((Iterator) (classAnnotationKey)).next();
                int offset = classSection.getAnnotationSetRefListOffset(method);
                if(offset != 0)
                {
                    parameterAnnotations++;
                    tempBuffer.putInt(methodSection.getMethodIndex(method));
                    tempBuffer.putInt(offset);
                }
            } while(true);
            classAnnotationKey = classSection.getClassAnnotations(key);
            if(fieldAnnotations == 0 && methodAnnotations == 0 && parameterAnnotations == 0)
            {
                if(classAnnotationKey == null)
                    continue;
                Integer directoryOffset = (Integer)internedItems.get(classAnnotationKey);
                if(directoryOffset != null)
                {
                    classSection.setAnnotationDirectoryOffset(key, directoryOffset.intValue());
                    continue;
                }
                internedItems.put(classAnnotationKey, Integer.valueOf(writer.getPosition()));
            }
            numAnnotationDirectoryItems++;
            classSection.setAnnotationDirectoryOffset(key, writer.getPosition());
            writer.writeInt(annotationSetSection.getNullableItemOffset(classAnnotationKey));
            writer.writeInt(fieldAnnotations);
            writer.writeInt(methodAnnotations);
            writer.writeInt(parameterAnnotations);
            writer.write(tempBuffer.array(), 0, tempBuffer.position());
        } while(true);
    }

    private void writeDebugAndCodeItems(DexDataWriter offsetWriter, DeferredOutputStream temp)
        throws IOException
    {
        ByteArrayOutputStream ehBuf = new ByteArrayOutputStream();
        debugSectionOffset = offsetWriter.getPosition();
        DebugWriter debugWriter = new DebugWriter(stringSection, typeSection, offsetWriter);
        DexDataWriter codeWriter = new DexDataWriter(temp, 0);
        List codeOffsets = Lists.newArrayList();
        for(Iterator iterator = classSection.getSortedClasses().iterator(); iterator.hasNext();)
        {
            Comparable classKey = (Comparable)iterator.next();
            Collection directMethods = classSection.getSortedDirectMethods(classKey);
            Collection virtualMethods = classSection.getSortedVirtualMethods(classKey);
            Iterable methods = Iterables.concat(directMethods, virtualMethods);
            Iterator iterator2 = methods.iterator();
            while(iterator2.hasNext()) 
            {
                Object methodKey = iterator2.next();
                List tryBlocks = classSection.getTryBlocks(methodKey);
                Iterable instructions = classSection.getInstructions(methodKey);
                Iterable debugItems = classSection.getDebugItems(methodKey);
                if(instructions != null && stringSection.hasJumboIndexes())
                {
                    boolean needsFix = false;
                    Iterator iterator3 = instructions.iterator();
                    do
                    {
                        if(!iterator3.hasNext())
                            break;
                        Instruction instruction = (Instruction)iterator3.next();
                        if(instruction.getOpcode() != Opcode.CONST_STRING || stringSection.getItemIndex((StringReference)((ReferenceInstruction)instruction).getReference()) < 0x10000)
                            continue;
                        needsFix = true;
                        break;
                    } while(true);
                    if(needsFix)
                    {
                        MutableMethodImplementation mutableMethodImplementation = classSection.makeMutableMethodImplementation(methodKey);
                        fixInstructions(mutableMethodImplementation);
                        instructions = mutableMethodImplementation.getInstructions();
                        tryBlocks = mutableMethodImplementation.getTryBlocks();
                        debugItems = mutableMethodImplementation.getDebugItems();
                    }
                }
                int debugItemOffset = writeDebugItem(offsetWriter, debugWriter, classSection.getParameterNames(methodKey), debugItems);
                int codeItemOffset;
                try
                {
                    codeItemOffset = writeCodeItem(codeWriter, ehBuf, methodKey, tryBlocks, instructions, debugItemOffset);
                }
                catch(RuntimeException ex)
                {
                    throw new ExceptionWithContext(ex, "Exception occurred while writing code_item for method %s", new Object[] {
                        methodSection.getMethodReference(methodKey)
                    });
                }
                if(codeItemOffset != -1)
                    codeOffsets.add(new CodeItemOffset(methodKey, codeItemOffset));
            }
        }

        offsetWriter.align();
        codeSectionOffset = offsetWriter.getPosition();
        codeWriter.close();
        temp.writeTo(offsetWriter);
        temp.close();
        CodeItemOffset codeOffset;
        for(Iterator iterator1 = codeOffsets.iterator(); iterator1.hasNext(); classSection.setCodeItemOffset(codeOffset.method, codeSectionOffset + codeOffset.codeOffset))
            codeOffset = (CodeItemOffset)iterator1.next();

    }

    private void fixInstructions(MutableMethodImplementation methodImplementation)
    {
        List instructions = methodImplementation.getInstructions();
        for(int i = 0; i < instructions.size(); i++)
        {
            Instruction instruction = (Instruction)instructions.get(i);
            if(instruction.getOpcode() == Opcode.CONST_STRING && stringSection.getItemIndex((StringReference)((ReferenceInstruction)instruction).getReference()) >= 0x10000)
                methodImplementation.replaceInstruction(i, new BuilderInstruction31c(Opcode.CONST_STRING_JUMBO, ((OneRegisterInstruction)instruction).getRegisterA(), ((ReferenceInstruction)instruction).getReference()));
        }

    }

    private int writeDebugItem(DexDataWriter writer, DebugWriter debugWriter, Iterable parameterNames, Iterable debugItems)
        throws IOException
    {
        int parameterCount;
        int debugItemOffset;
        int startingLineNumber;
label0:
        {
            parameterCount = 0;
            int lastNamedParameterIndex = -1;
            if(parameterNames != null)
            {
                parameterCount = Iterables.size(parameterNames);
                int index = 0;
                for(Iterator iterator = parameterNames.iterator(); iterator.hasNext();)
                {
                    CharSequence parameterName = (CharSequence)iterator.next();
                    if(parameterName != null)
                        lastNamedParameterIndex = index;
                    index++;
                }

            }
            if(lastNamedParameterIndex == -1 && (debugItems == null || Iterables.isEmpty(debugItems)))
                return 0;
            numDebugInfoItems++;
            debugItemOffset = writer.getPosition();
            startingLineNumber = 0;
            if(debugItems == null)
                break label0;
            Iterator iterator1 = debugItems.iterator();
            DebugItem debugItem;
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                debugItem = (DebugItem)iterator1.next();
            } while(!(debugItem instanceof LineNumber));
            startingLineNumber = ((LineNumber)debugItem).getLineNumber();
        }
        writer.writeUleb128(startingLineNumber);
        writer.writeUleb128(parameterCount);
        if(parameterNames != null)
        {
            int index = 0;
            Iterator iterator3 = parameterNames.iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                CharSequence parameterName = (CharSequence)iterator3.next();
                if(index == parameterCount)
                    break;
                index++;
                writer.writeUleb128(stringSection.getNullableItemIndex(parameterName) + 1);
            } while(true);
        }
        if(debugItems != null)
        {
            debugWriter.reset(startingLineNumber);
            DebugItem debugItem;
            for(Iterator iterator2 = debugItems.iterator(); iterator2.hasNext(); classSection.writeDebugItem(debugWriter, debugItem))
                debugItem = (DebugItem)iterator2.next();

        }
        writer.write(0);
        return debugItemOffset;
    }

    private int writeCodeItem(DexDataWriter writer, ByteArrayOutputStream ehBuf, Object methodKey, List tryBlocks, Iterable instructions, int debugItemOffset)
        throws IOException
    {
        if(instructions == null && debugItemOffset == 0)
            return -1;
        numCodeItemItems++;
        writer.align();
        int codeItemOffset = writer.getPosition();
        writer.writeUshort(classSection.getRegisterCount(methodKey));
        boolean isStatic = AccessFlags.STATIC.isSet(classSection.getMethodAccessFlags(methodKey));
        Collection parameters = typeListSection.getTypes(protoSection.getParameters(methodSection.getPrototype(methodKey)));
        writer.writeUshort(MethodUtil.getParameterRegisterCount(parameters, isStatic));
        if(instructions != null)
        {
            tryBlocks = TryListBuilder.massageTryBlocks(tryBlocks);
            int outParamCount = 0;
            int codeUnitCount = 0;
            InstructionWriter instructionWriter = instructions.iterator();
            do
            {
                if(!instructionWriter.hasNext())
                    break;
                Instruction instruction = (Instruction)instructionWriter.next();
                codeUnitCount += instruction.getCodeUnits();
                if(instruction.getOpcode().referenceType == 3)
                {
                    ReferenceInstruction refInsn = (ReferenceInstruction)instruction;
                    MethodReference methodRef = (MethodReference)refInsn.getReference();
                    Opcode opcode = instruction.getOpcode();
                    int paramCount;
                    if(InstructionUtil.isInvokePolymorphic(opcode))
                        paramCount = ((VariableRegisterInstruction)instruction).getRegisterCount();
                    else
                        paramCount = MethodUtil.getParameterRegisterCount(methodRef, InstructionUtil.isInvokeStatic(opcode));
                    if(paramCount > outParamCount)
                        outParamCount = paramCount;
                }
            } while(true);
            writer.writeUshort(outParamCount);
            writer.writeUshort(tryBlocks.size());
            writer.writeInt(debugItemOffset);
            instructionWriter = InstructionWriter.makeInstructionWriter(opcodes, writer, stringSection, typeSection, fieldSection, methodSection, protoSection, methodHandleSection, callSiteSection);
            writer.writeInt(codeUnitCount);
            int codeOffset = 0;
            for(Iterator iterator = instructions.iterator(); iterator.hasNext();)
            {
                Instruction instruction = (Instruction)iterator.next();
                static class _cls4
                {

                    static final int $SwitchMap$org$jf$dexlib2$Format[];

                    static 
                    {
                        $SwitchMap$org$jf$dexlib2$Format = new int[Format.values().length];
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format10t.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format10x.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror1) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format11n.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError nosuchfielderror2) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format11x.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError nosuchfielderror3) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format12x.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError nosuchfielderror4) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format20bc.ordinal()] = 6;
                        }
                        catch(NoSuchFieldError nosuchfielderror5) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format20t.ordinal()] = 7;
                        }
                        catch(NoSuchFieldError nosuchfielderror6) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format21c.ordinal()] = 8;
                        }
                        catch(NoSuchFieldError nosuchfielderror7) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format21ih.ordinal()] = 9;
                        }
                        catch(NoSuchFieldError nosuchfielderror8) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format21lh.ordinal()] = 10;
                        }
                        catch(NoSuchFieldError nosuchfielderror9) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format21s.ordinal()] = 11;
                        }
                        catch(NoSuchFieldError nosuchfielderror10) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format21t.ordinal()] = 12;
                        }
                        catch(NoSuchFieldError nosuchfielderror11) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22b.ordinal()] = 13;
                        }
                        catch(NoSuchFieldError nosuchfielderror12) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22c.ordinal()] = 14;
                        }
                        catch(NoSuchFieldError nosuchfielderror13) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22cs.ordinal()] = 15;
                        }
                        catch(NoSuchFieldError nosuchfielderror14) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22s.ordinal()] = 16;
                        }
                        catch(NoSuchFieldError nosuchfielderror15) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22t.ordinal()] = 17;
                        }
                        catch(NoSuchFieldError nosuchfielderror16) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22x.ordinal()] = 18;
                        }
                        catch(NoSuchFieldError nosuchfielderror17) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format23x.ordinal()] = 19;
                        }
                        catch(NoSuchFieldError nosuchfielderror18) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format30t.ordinal()] = 20;
                        }
                        catch(NoSuchFieldError nosuchfielderror19) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format31c.ordinal()] = 21;
                        }
                        catch(NoSuchFieldError nosuchfielderror20) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format31i.ordinal()] = 22;
                        }
                        catch(NoSuchFieldError nosuchfielderror21) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format31t.ordinal()] = 23;
                        }
                        catch(NoSuchFieldError nosuchfielderror22) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format32x.ordinal()] = 24;
                        }
                        catch(NoSuchFieldError nosuchfielderror23) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format35c.ordinal()] = 25;
                        }
                        catch(NoSuchFieldError nosuchfielderror24) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format35mi.ordinal()] = 26;
                        }
                        catch(NoSuchFieldError nosuchfielderror25) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format35ms.ordinal()] = 27;
                        }
                        catch(NoSuchFieldError nosuchfielderror26) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format3rc.ordinal()] = 28;
                        }
                        catch(NoSuchFieldError nosuchfielderror27) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format3rmi.ordinal()] = 29;
                        }
                        catch(NoSuchFieldError nosuchfielderror28) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format3rms.ordinal()] = 30;
                        }
                        catch(NoSuchFieldError nosuchfielderror29) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format45cc.ordinal()] = 31;
                        }
                        catch(NoSuchFieldError nosuchfielderror30) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format4rcc.ordinal()] = 32;
                        }
                        catch(NoSuchFieldError nosuchfielderror31) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format51l.ordinal()] = 33;
                        }
                        catch(NoSuchFieldError nosuchfielderror32) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.ArrayPayload.ordinal()] = 34;
                        }
                        catch(NoSuchFieldError nosuchfielderror33) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.PackedSwitchPayload.ordinal()] = 35;
                        }
                        catch(NoSuchFieldError nosuchfielderror34) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.SparseSwitchPayload.ordinal()] = 36;
                        }
                        catch(NoSuchFieldError nosuchfielderror35) { }
                    }
                }

                try
                {
                    switch(_cls4..SwitchMap.org.jf.dexlib2.Format[instruction.getOpcode().format.ordinal()])
                    {
                    case 1: // '\001'
                        instructionWriter.write((Instruction10t)instruction);
                        break;

                    case 2: // '\002'
                        instructionWriter.write((Instruction10x)instruction);
                        break;

                    case 3: // '\003'
                        instructionWriter.write((Instruction11n)instruction);
                        break;

                    case 4: // '\004'
                        instructionWriter.write((Instruction11x)instruction);
                        break;

                    case 5: // '\005'
                        instructionWriter.write((Instruction12x)instruction);
                        break;

                    case 6: // '\006'
                        instructionWriter.write((Instruction20bc)instruction);
                        break;

                    case 7: // '\007'
                        instructionWriter.write((Instruction20t)instruction);
                        break;

                    case 8: // '\b'
                        instructionWriter.write((Instruction21c)instruction);
                        break;

                    case 9: // '\t'
                        instructionWriter.write((Instruction21ih)instruction);
                        break;

                    case 10: // '\n'
                        instructionWriter.write((Instruction21lh)instruction);
                        break;

                    case 11: // '\013'
                        instructionWriter.write((Instruction21s)instruction);
                        break;

                    case 12: // '\f'
                        instructionWriter.write((Instruction21t)instruction);
                        break;

                    case 13: // '\r'
                        instructionWriter.write((Instruction22b)instruction);
                        break;

                    case 14: // '\016'
                        instructionWriter.write((Instruction22c)instruction);
                        break;

                    case 15: // '\017'
                        instructionWriter.write((Instruction22cs)instruction);
                        break;

                    case 16: // '\020'
                        instructionWriter.write((Instruction22s)instruction);
                        break;

                    case 17: // '\021'
                        instructionWriter.write((Instruction22t)instruction);
                        break;

                    case 18: // '\022'
                        instructionWriter.write((Instruction22x)instruction);
                        break;

                    case 19: // '\023'
                        instructionWriter.write((Instruction23x)instruction);
                        break;

                    case 20: // '\024'
                        instructionWriter.write((Instruction30t)instruction);
                        break;

                    case 21: // '\025'
                        instructionWriter.write((Instruction31c)instruction);
                        break;

                    case 22: // '\026'
                        instructionWriter.write((Instruction31i)instruction);
                        break;

                    case 23: // '\027'
                        instructionWriter.write((Instruction31t)instruction);
                        break;

                    case 24: // '\030'
                        instructionWriter.write((Instruction32x)instruction);
                        break;

                    case 25: // '\031'
                        instructionWriter.write((Instruction35c)instruction);
                        break;

                    case 26: // '\032'
                        instructionWriter.write((Instruction35mi)instruction);
                        break;

                    case 27: // '\033'
                        instructionWriter.write((Instruction35ms)instruction);
                        break;

                    case 28: // '\034'
                        instructionWriter.write((Instruction3rc)instruction);
                        break;

                    case 29: // '\035'
                        instructionWriter.write((Instruction3rmi)instruction);
                        break;

                    case 30: // '\036'
                        instructionWriter.write((Instruction3rms)instruction);
                        break;

                    case 31: // '\037'
                        instructionWriter.write((Instruction45cc)instruction);
                        break;

                    case 32: // ' '
                        instructionWriter.write((Instruction4rcc)instruction);
                        break;

                    case 33: // '!'
                        instructionWriter.write((Instruction51l)instruction);
                        break;

                    case 34: // '"'
                        instructionWriter.write((ArrayPayload)instruction);
                        break;

                    case 35: // '#'
                        instructionWriter.write((PackedSwitchPayload)instruction);
                        break;

                    case 36: // '$'
                        instructionWriter.write((SparseSwitchPayload)instruction);
                        break;

                    default:
                        throw new ExceptionWithContext("Unsupported instruction format: %s", new Object[] {
                            instruction.getOpcode().format
                        });
                    }
                }
                catch(RuntimeException ex)
                {
                    throw new ExceptionWithContext(ex, "Error while writing instruction at code offset 0x%x", new Object[] {
                        Integer.valueOf(codeOffset)
                    });
                }
                codeOffset += instruction.getCodeUnits();
            }

            if(tryBlocks.size() > 0)
            {
                writer.align();
                Map exceptionHandlerOffsetMap = Maps.newHashMap();
                TryBlock tryBlock;
                for(Iterator iterator1 = tryBlocks.iterator(); iterator1.hasNext(); exceptionHandlerOffsetMap.put(tryBlock.getExceptionHandlers(), Integer.valueOf(0)))
                    tryBlock = (TryBlock)iterator1.next();

                DexDataWriter.writeUleb128(ehBuf, exceptionHandlerOffsetMap.size());
                for(Iterator iterator2 = tryBlocks.iterator(); iterator2.hasNext();)
                {
                    TryBlock tryBlock = (TryBlock)iterator2.next();
                    int startAddress = tryBlock.getStartCodeAddress();
                    int endAddress = startAddress + tryBlock.getCodeUnitCount();
                    int tbCodeUnitCount = endAddress - startAddress;
                    writer.writeInt(startAddress);
                    writer.writeUshort(tbCodeUnitCount);
                    if(tryBlock.getExceptionHandlers().size() == 0)
                        throw new ExceptionWithContext("No exception handlers for the try block!", new Object[0]);
                    Integer offset = (Integer)exceptionHandlerOffsetMap.get(tryBlock.getExceptionHandlers());
                    if(offset.intValue() != 0)
                    {
                        writer.writeUshort(offset.intValue());
                    } else
                    {
                        offset = Integer.valueOf(ehBuf.size());
                        writer.writeUshort(offset.intValue());
                        exceptionHandlerOffsetMap.put(tryBlock.getExceptionHandlers(), offset);
                        int ehSize = tryBlock.getExceptionHandlers().size();
                        ExceptionHandler ehLast = (ExceptionHandler)tryBlock.getExceptionHandlers().get(ehSize - 1);
                        if(ehLast.getExceptionType() == null)
                            ehSize = ehSize * -1 + 1;
                        DexDataWriter.writeSleb128(ehBuf, ehSize);
                        Iterator iterator3 = tryBlock.getExceptionHandlers().iterator();
                        while(iterator3.hasNext()) 
                        {
                            ExceptionHandler eh = (ExceptionHandler)iterator3.next();
                            CharSequence exceptionTypeKey = classSection.getExceptionType(eh);
                            int codeAddress = eh.getHandlerCodeAddress();
                            if(exceptionTypeKey != null)
                            {
                                DexDataWriter.writeUleb128(ehBuf, typeSection.getItemIndex(exceptionTypeKey));
                                DexDataWriter.writeUleb128(ehBuf, codeAddress);
                            } else
                            {
                                DexDataWriter.writeUleb128(ehBuf, codeAddress);
                            }
                        }
                    }
                }

                if(ehBuf.size() > 0)
                {
                    ehBuf.writeTo(writer);
                    ehBuf.reset();
                }
            }
        } else
        {
            writer.writeUshort(0);
            writer.writeUshort(0);
            writer.writeInt(debugItemOffset);
            writer.writeInt(0);
        }
        return codeItemOffset;
    }

    private int calcNumItems()
    {
        int numItems = 0;
        numItems++;
        if(stringSection.getItems().size() > 0)
            numItems += 2;
        if(typeSection.getItems().size() > 0)
            numItems++;
        if(protoSection.getItems().size() > 0)
            numItems++;
        if(fieldSection.getItems().size() > 0)
            numItems++;
        if(methodSection.getItems().size() > 0)
            numItems++;
        if(callSiteSection.getItems().size() > 0)
            numItems++;
        if(methodHandleSection.getItems().size() > 0)
            numItems++;
        if(typeListSection.getItems().size() > 0)
            numItems++;
        if(encodedArraySection.getItems().size() > 0)
            numItems++;
        if(annotationSection.getItems().size() > 0)
            numItems++;
        if(annotationSetSection.getItems().size() > 0 || shouldCreateEmptyAnnotationSet())
            numItems++;
        if(numAnnotationSetRefItems > 0)
            numItems++;
        if(numAnnotationDirectoryItems > 0)
            numItems++;
        if(numDebugInfoItems > 0)
            numItems++;
        if(numCodeItemItems > 0)
            numItems++;
        if(classSection.getItems().size() > 0)
            numItems++;
        if(numClassDataItems > 0)
            numItems++;
        if(shouldWriteHiddenApiRestrictions())
            numItems++;
        return ++numItems;
    }

    private void writeMapItem(DexDataWriter writer)
        throws IOException
    {
        writer.align();
        mapSectionOffset = writer.getPosition();
        int numItems = calcNumItems();
        writer.writeInt(numItems);
        writeMapItem(writer, 0, 1, 0);
        writeMapItem(writer, 1, stringSection.getItems().size(), stringIndexSectionOffset);
        writeMapItem(writer, 2, typeSection.getItems().size(), typeSectionOffset);
        writeMapItem(writer, 3, protoSection.getItems().size(), protoSectionOffset);
        writeMapItem(writer, 4, fieldSection.getItems().size(), fieldSectionOffset);
        writeMapItem(writer, 5, methodSection.getItems().size(), methodSectionOffset);
        writeMapItem(writer, 6, classSection.getItems().size(), classIndexSectionOffset);
        writeMapItem(writer, 7, callSiteSection.getItems().size(), callSiteSectionOffset);
        writeMapItem(writer, 8, methodHandleSection.getItems().size(), methodHandleSectionOffset);
        writeMapItem(writer, 8194, stringSection.getItems().size(), stringDataSectionOffset);
        writeMapItem(writer, 4097, typeListSection.getItems().size(), typeListSectionOffset);
        writeMapItem(writer, 8197, encodedArraySection.getItems().size(), encodedArraySectionOffset);
        writeMapItem(writer, 8196, annotationSection.getItems().size(), annotationSectionOffset);
        writeMapItem(writer, 4099, annotationSetSection.getItems().size() + (shouldCreateEmptyAnnotationSet() ? 1 : 0), annotationSetSectionOffset);
        writeMapItem(writer, 4098, numAnnotationSetRefItems, annotationSetRefSectionOffset);
        writeMapItem(writer, 8198, numAnnotationDirectoryItems, annotationDirectorySectionOffset);
        writeMapItem(writer, 8195, numDebugInfoItems, debugSectionOffset);
        writeMapItem(writer, 8193, numCodeItemItems, codeSectionOffset);
        writeMapItem(writer, 8192, numClassDataItems, classDataSectionOffset);
        if(shouldWriteHiddenApiRestrictions())
            writeMapItem(writer, 61440, 1, hiddenApiRestrictionsOffset);
        writeMapItem(writer, 4096, 1, mapSectionOffset);
    }

    private void writeMapItem(DexDataWriter writer, int type, int size, int offset)
        throws IOException
    {
        if(size > 0)
        {
            writer.writeUshort(type);
            writer.writeUshort(0);
            writer.writeInt(size);
            writer.writeInt(offset);
        }
    }

    private void writeHeader(DexDataWriter writer, int dataOffset, int fileSize)
        throws IOException
    {
        writer.write(HeaderItem.getMagicForApi(opcodes.api));
        writer.writeInt(0);
        writer.write(new byte[20]);
        writer.writeInt(fileSize);
        writer.writeInt(112);
        writer.writeInt(0x12345678);
        writer.writeInt(0);
        writer.writeInt(0);
        writer.writeInt(mapSectionOffset);
        writeSectionInfo(writer, stringSection.getItems().size(), stringIndexSectionOffset);
        writeSectionInfo(writer, typeSection.getItems().size(), typeSectionOffset);
        writeSectionInfo(writer, protoSection.getItems().size(), protoSectionOffset);
        writeSectionInfo(writer, fieldSection.getItems().size(), fieldSectionOffset);
        writeSectionInfo(writer, methodSection.getItems().size(), methodSectionOffset);
        writeSectionInfo(writer, classSection.getItems().size(), classIndexSectionOffset);
        writer.writeInt(fileSize - dataOffset);
        writer.writeInt(dataOffset);
    }

    private void writeSectionInfo(DexDataWriter writer, int numItems, int offset)
        throws IOException
    {
        writer.writeInt(numItems);
        if(numItems > 0)
            writer.writeInt(offset);
        else
            writer.writeInt(0);
    }

    private boolean shouldCreateEmptyAnnotationSet()
    {
        return opcodes.api < 17;
    }

    public static final int NO_INDEX = -1;
    public static final int NO_OFFSET = 0;
    public static final int MAX_POOL_SIZE = 0x10000;
    protected final Opcodes opcodes;
    protected int stringIndexSectionOffset;
    protected int typeSectionOffset;
    protected int protoSectionOffset;
    protected int fieldSectionOffset;
    protected int methodSectionOffset;
    protected int classIndexSectionOffset;
    protected int callSiteSectionOffset;
    protected int methodHandleSectionOffset;
    protected int stringDataSectionOffset;
    protected int classDataSectionOffset;
    protected int typeListSectionOffset;
    protected int encodedArraySectionOffset;
    protected int annotationSectionOffset;
    protected int annotationSetSectionOffset;
    protected int annotationSetRefSectionOffset;
    protected int annotationDirectorySectionOffset;
    protected int debugSectionOffset;
    protected int codeSectionOffset;
    protected int hiddenApiRestrictionsOffset;
    protected int mapSectionOffset;
    protected boolean hasHiddenApiRestrictions;
    protected int numAnnotationSetRefItems;
    protected int numAnnotationDirectoryItems;
    protected int numDebugInfoItems;
    protected int numCodeItemItems;
    protected int numClassDataItems;
    public final StringSection stringSection;
    public final TypeSection typeSection;
    public final ProtoSection protoSection;
    public final FieldSection fieldSection;
    public final MethodSection methodSection;
    public final ClassSection classSection;
    public final CallSiteSection callSiteSection;
    public final MethodHandleSection methodHandleSection;
    public final TypeListSection typeListSection;
    public final AnnotationSection annotationSection;
    public final AnnotationSetSection annotationSetSection;
    public final EncodedArraySection encodedArraySection;
    private final IndexSection overflowableSections[];
    private Comparator callSiteComparator;
    private static Comparator toStringKeyComparator = new Comparator() {

        public int compare(java.util.Map.Entry o1, java.util.Map.Entry o2)
        {
            return o1.getKey().toString().compareTo(o2.getKey().toString());
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((java.util.Map.Entry)obj, (java.util.Map.Entry)obj1);
        }

    }
;


}
