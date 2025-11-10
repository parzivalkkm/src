// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Descriptors.java

package com.google.protobuf;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.*;
import java.util.logging.Logger;

// Referenced classes of package com.google.protobuf:
//            DescriptorProtos, Message, InvalidProtocolBufferException, ExtensionRegistry, 
//            ByteString, Internal, ProtocolStringList, TextFormat, 
//            FieldSet, WireFormat, MessageLite

public final class Descriptors
{
    private static interface NumberGetter
    {

        public abstract int getNumber(Object obj);
    }

    public static final class OneofDescriptor extends GenericDescriptor
    {

        public int getIndex()
        {
            return index;
        }

        public String getName()
        {
            return proto.getName();
        }

        public FileDescriptor getFile()
        {
            return file;
        }

        public String getFullName()
        {
            return fullName;
        }

        public Descriptor getContainingType()
        {
            return containingType;
        }

        public int getFieldCount()
        {
            return fieldCount;
        }

        public DescriptorProtos.OneofOptions getOptions()
        {
            return proto.getOptions();
        }

        public boolean isSynthetic()
        {
            return fields.length == 1 && fields[0].isProto3Optional;
        }

        public List getFields()
        {
            return Collections.unmodifiableList(Arrays.asList(fields));
        }

        public FieldDescriptor getField(int index)
        {
            return fields[index];
        }

        public DescriptorProtos.OneofDescriptorProto toProto()
        {
            return proto;
        }

        private void setProto(DescriptorProtos.OneofDescriptorProto proto)
        {
            this.proto = proto;
        }

        public volatile Message toProto()
        {
            return toProto();
        }

        private final int index;
        private DescriptorProtos.OneofDescriptorProto proto;
        private final String fullName;
        private final FileDescriptor file;
        private Descriptor containingType;
        private int fieldCount;
        private FieldDescriptor fields[];






        private OneofDescriptor(DescriptorProtos.OneofDescriptorProto proto, FileDescriptor file, Descriptor parent, int index)
        {
            this.proto = proto;
            fullName = Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            this.index = index;
            containingType = parent;
            fieldCount = 0;
        }

    }

    private static final class DescriptorPool
    {
        private static final class PackageDescriptor extends GenericDescriptor
        {

            public Message toProto()
            {
                return file.toProto();
            }

            public String getName()
            {
                return name;
            }

            public String getFullName()
            {
                return fullName;
            }

            public FileDescriptor getFile()
            {
                return file;
            }

            private final String name;
            private final String fullName;
            private final FileDescriptor file;

            PackageDescriptor(String name, String fullName, FileDescriptor file)
            {
                this.file = file;
                this.fullName = fullName;
                this.name = name;
            }
        }

        static final class SearchFilter extends Enum
        {

            public static SearchFilter[] values()
            {
                return (SearchFilter[])$VALUES.clone();
            }

            public static SearchFilter valueOf(String name)
            {
                return (SearchFilter)Enum.valueOf(com/google/protobuf/Descriptors$DescriptorPool$SearchFilter, name);
            }

            public static final SearchFilter TYPES_ONLY;
            public static final SearchFilter AGGREGATES_ONLY;
            public static final SearchFilter ALL_SYMBOLS;
            private static final SearchFilter $VALUES[];

            static 
            {
                TYPES_ONLY = new SearchFilter("TYPES_ONLY", 0);
                AGGREGATES_ONLY = new SearchFilter("AGGREGATES_ONLY", 1);
                ALL_SYMBOLS = new SearchFilter("ALL_SYMBOLS", 2);
                $VALUES = (new SearchFilter[] {
                    TYPES_ONLY, AGGREGATES_ONLY, ALL_SYMBOLS
                });
            }

            private SearchFilter(String s, int i)
            {
                super(s, i);
            }
        }


        private void importPublicDependencies(FileDescriptor file)
        {
            Iterator iterator = file.getPublicDependencies().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                FileDescriptor dependency = (FileDescriptor)iterator.next();
                if(dependencies.add(dependency))
                    importPublicDependencies(dependency);
            } while(true);
        }

        GenericDescriptor findSymbol(String fullName)
        {
            return findSymbol(fullName, SearchFilter.ALL_SYMBOLS);
        }

        GenericDescriptor findSymbol(String fullName, SearchFilter filter)
        {
            GenericDescriptor result = (GenericDescriptor)descriptorsByName.get(fullName);
            if(result != null && (filter == SearchFilter.ALL_SYMBOLS || filter == SearchFilter.TYPES_ONLY && isType(result) || filter == SearchFilter.AGGREGATES_ONLY && isAggregate(result)))
                return result;
            for(Iterator iterator = dependencies.iterator(); iterator.hasNext();)
            {
                FileDescriptor dependency = (FileDescriptor)iterator.next();
                result = (GenericDescriptor)dependency.pool.descriptorsByName.get(fullName);
                if(result != null && (filter == SearchFilter.ALL_SYMBOLS || filter == SearchFilter.TYPES_ONLY && isType(result) || filter == SearchFilter.AGGREGATES_ONLY && isAggregate(result)))
                    return result;
            }

            return null;
        }

        boolean isType(GenericDescriptor descriptor)
        {
            return (descriptor instanceof Descriptor) || (descriptor instanceof EnumDescriptor);
        }

        boolean isAggregate(GenericDescriptor descriptor)
        {
            return (descriptor instanceof Descriptor) || (descriptor instanceof EnumDescriptor) || (descriptor instanceof PackageDescriptor) || (descriptor instanceof ServiceDescriptor);
        }

        GenericDescriptor lookupSymbol(String name, GenericDescriptor relativeTo, SearchFilter filter)
            throws DescriptorValidationException
        {
            GenericDescriptor result;
            String fullname;
            if(name.startsWith("."))
            {
                fullname = name.substring(1);
                result = findSymbol(fullname, filter);
            } else
            {
                int firstPartLength = name.indexOf('.');
                String firstPart;
                if(firstPartLength == -1)
                    firstPart = name;
                else
                    firstPart = name.substring(0, firstPartLength);
                StringBuilder scopeToTry = new StringBuilder(relativeTo.getFullName());
                do
                {
                    int dotpos = scopeToTry.lastIndexOf(".");
                    if(dotpos == -1)
                    {
                        fullname = name;
                        result = findSymbol(name, filter);
                        break;
                    }
                    scopeToTry.setLength(dotpos + 1);
                    scopeToTry.append(firstPart);
                    result = findSymbol(scopeToTry.toString(), SearchFilter.AGGREGATES_ONLY);
                    if(result != null)
                    {
                        if(firstPartLength != -1)
                        {
                            scopeToTry.setLength(dotpos + 1);
                            scopeToTry.append(name);
                            result = findSymbol(scopeToTry.toString(), filter);
                        }
                        fullname = scopeToTry.toString();
                        break;
                    }
                    scopeToTry.setLength(dotpos);
                } while(true);
            }
            if(result == null)
            {
                if(allowUnknownDependencies && filter == SearchFilter.TYPES_ONLY)
                {
                    Descriptors.logger.warning((new StringBuilder()).append("The descriptor for message type \"").append(name).append("\" cannot be found and a placeholder is created for it").toString());
                    result = new Descriptor(fullname);
                    dependencies.add(result.getFile());
                    return result;
                } else
                {
                    throw new DescriptorValidationException(relativeTo, (new StringBuilder()).append('"').append(name).append("\" is not defined.").toString());
                }
            } else
            {
                return result;
            }
        }

        void addSymbol(GenericDescriptor descriptor)
            throws DescriptorValidationException
        {
            validateSymbolName(descriptor);
            String fullName = descriptor.getFullName();
            GenericDescriptor old = (GenericDescriptor)descriptorsByName.put(fullName, descriptor);
            if(old != null)
            {
                descriptorsByName.put(fullName, old);
                if(descriptor.getFile() == old.getFile())
                {
                    int dotpos = fullName.lastIndexOf('.');
                    if(dotpos == -1)
                        throw new DescriptorValidationException(descriptor, (new StringBuilder()).append('"').append(fullName).append("\" is already defined.").toString());
                    else
                        throw new DescriptorValidationException(descriptor, (new StringBuilder()).append('"').append(fullName.substring(dotpos + 1)).append("\" is already defined in \"").append(fullName.substring(0, dotpos)).append("\".").toString());
                } else
                {
                    throw new DescriptorValidationException(descriptor, (new StringBuilder()).append('"').append(fullName).append("\" is already defined in file \"").append(old.getFile().getName()).append("\".").toString());
                }
            } else
            {
                return;
            }
        }

        void addPackage(String fullName, FileDescriptor file)
            throws DescriptorValidationException
        {
            int dotpos = fullName.lastIndexOf('.');
            String name;
            if(dotpos == -1)
            {
                name = fullName;
            } else
            {
                addPackage(fullName.substring(0, dotpos), file);
                name = fullName.substring(dotpos + 1);
            }
            GenericDescriptor old = (GenericDescriptor)descriptorsByName.put(fullName, new PackageDescriptor(name, fullName, file));
            if(old != null)
            {
                descriptorsByName.put(fullName, old);
                if(!(old instanceof PackageDescriptor))
                    throw new DescriptorValidationException(file, (new StringBuilder()).append('"').append(name).append("\" is already defined (as something other than a package) in file \"").append(old.getFile().getName()).append("\".").toString());
            }
        }

        static void validateSymbolName(GenericDescriptor descriptor)
            throws DescriptorValidationException
        {
            String name = descriptor.getName();
            if(name.length() == 0)
                throw new DescriptorValidationException(descriptor, "Missing name.");
            for(int i = 0; i < name.length(); i++)
            {
                char c = name.charAt(i);
                if(('a' > c || c > 'z') && ('A' > c || c > 'Z') && c != '_' && ('0' > c || c > '9' || i <= 0))
                    throw new DescriptorValidationException(descriptor, (new StringBuilder()).append('"').append(name).append("\" is not a valid identifier.").toString());
            }

        }

        private final Set dependencies;
        private final boolean allowUnknownDependencies;
        private final Map descriptorsByName = new HashMap();

        DescriptorPool(FileDescriptor dependencies[], boolean allowUnknownDependencies)
        {
            this.dependencies = Collections.newSetFromMap(new IdentityHashMap(dependencies.length));
            this.allowUnknownDependencies = allowUnknownDependencies;
            FileDescriptor afiledescriptor[] = dependencies;
            int i = afiledescriptor.length;
            for(int j = 0; j < i; j++)
            {
                FileDescriptor dependency = afiledescriptor[j];
                this.dependencies.add(dependency);
                importPublicDependencies(dependency);
            }

            for(Iterator iterator = this.dependencies.iterator(); iterator.hasNext();)
            {
                FileDescriptor dependency = (FileDescriptor)iterator.next();
                try
                {
                    addPackage(dependency.getPackage(), dependency);
                }
                catch(DescriptorValidationException e)
                {
                    throw new AssertionError(e);
                }
            }

        }
    }

    public static class DescriptorValidationException extends Exception
    {

        public String getProblemSymbolName()
        {
            return name;
        }

        public Message getProblemProto()
        {
            return proto;
        }

        public String getDescription()
        {
            return description;
        }

        private static final long serialVersionUID = 0x4fccd5afd98283ccL;
        private final String name;
        private final Message proto;
        private final String description;

        private DescriptorValidationException(GenericDescriptor problemDescriptor, String description)
        {
            super((new StringBuilder()).append(problemDescriptor.getFullName()).append(": ").append(description).toString());
            name = problemDescriptor.getFullName();
            proto = problemDescriptor.toProto();
            this.description = description;
        }

        private DescriptorValidationException(GenericDescriptor problemDescriptor, String description, Throwable cause)
        {
            this(problemDescriptor, description);
            initCause(cause);
        }

        private DescriptorValidationException(FileDescriptor problemDescriptor, String description)
        {
            super((new StringBuilder()).append(problemDescriptor.getName()).append(": ").append(description).toString());
            name = problemDescriptor.getName();
            proto = problemDescriptor.toProto();
            this.description = description;
        }



    }

    public static abstract class GenericDescriptor
    {

        public abstract Message toProto();

        public abstract String getName();

        public abstract String getFullName();

        public abstract FileDescriptor getFile();

        private GenericDescriptor()
        {
        }

    }

    public static final class MethodDescriptor extends GenericDescriptor
    {

        public int getIndex()
        {
            return index;
        }

        public DescriptorProtos.MethodDescriptorProto toProto()
        {
            return proto;
        }

        public String getName()
        {
            return proto.getName();
        }

        public String getFullName()
        {
            return fullName;
        }

        public FileDescriptor getFile()
        {
            return file;
        }

        public ServiceDescriptor getService()
        {
            return service;
        }

        public Descriptor getInputType()
        {
            return inputType;
        }

        public Descriptor getOutputType()
        {
            return outputType;
        }

        public boolean isClientStreaming()
        {
            return proto.getClientStreaming();
        }

        public boolean isServerStreaming()
        {
            return proto.getServerStreaming();
        }

        public DescriptorProtos.MethodOptions getOptions()
        {
            return proto.getOptions();
        }

        private void crossLink()
            throws DescriptorValidationException
        {
            GenericDescriptor input = getFile().pool.lookupSymbol(proto.getInputType(), this, DescriptorPool.SearchFilter.TYPES_ONLY);
            if(!(input instanceof Descriptor))
                throw new DescriptorValidationException(this, (new StringBuilder()).append('"').append(proto.getInputType()).append("\" is not a message type.").toString());
            inputType = (Descriptor)input;
            GenericDescriptor output = getFile().pool.lookupSymbol(proto.getOutputType(), this, DescriptorPool.SearchFilter.TYPES_ONLY);
            if(!(output instanceof Descriptor))
            {
                throw new DescriptorValidationException(this, (new StringBuilder()).append('"').append(proto.getOutputType()).append("\" is not a message type.").toString());
            } else
            {
                outputType = (Descriptor)output;
                return;
            }
        }

        private void setProto(DescriptorProtos.MethodDescriptorProto proto)
        {
            this.proto = proto;
        }

        public volatile Message toProto()
        {
            return toProto();
        }

        private final int index;
        private DescriptorProtos.MethodDescriptorProto proto;
        private final String fullName;
        private final FileDescriptor file;
        private final ServiceDescriptor service;
        private Descriptor inputType;
        private Descriptor outputType;



        private MethodDescriptor(DescriptorProtos.MethodDescriptorProto proto, FileDescriptor file, ServiceDescriptor parent, int index)
            throws DescriptorValidationException
        {
            this.index = index;
            this.proto = proto;
            this.file = file;
            service = parent;
            fullName = (new StringBuilder()).append(parent.getFullName()).append('.').append(proto.getName()).toString();
            file.pool.addSymbol(this);
        }

    }

    public static final class ServiceDescriptor extends GenericDescriptor
    {

        public int getIndex()
        {
            return index;
        }

        public DescriptorProtos.ServiceDescriptorProto toProto()
        {
            return proto;
        }

        public String getName()
        {
            return proto.getName();
        }

        public String getFullName()
        {
            return fullName;
        }

        public FileDescriptor getFile()
        {
            return file;
        }

        public DescriptorProtos.ServiceOptions getOptions()
        {
            return proto.getOptions();
        }

        public List getMethods()
        {
            return Collections.unmodifiableList(Arrays.asList(methods));
        }

        public MethodDescriptor findMethodByName(String name)
        {
            GenericDescriptor result = file.pool.findSymbol((new StringBuilder()).append(fullName).append('.').append(name).toString());
            if(result instanceof MethodDescriptor)
                return (MethodDescriptor)result;
            else
                return null;
        }

        private void crossLink()
            throws DescriptorValidationException
        {
            MethodDescriptor amethoddescriptor[] = methods;
            int i = amethoddescriptor.length;
            for(int j = 0; j < i; j++)
            {
                MethodDescriptor method = amethoddescriptor[j];
                method.crossLink();
            }

        }

        private void setProto(DescriptorProtos.ServiceDescriptorProto proto)
        {
            this.proto = proto;
            for(int i = 0; i < methods.length; i++)
                methods[i].setProto(proto.getMethod(i));

        }

        public volatile Message toProto()
        {
            return toProto();
        }

        private final int index;
        private DescriptorProtos.ServiceDescriptorProto proto;
        private final String fullName;
        private final FileDescriptor file;
        private MethodDescriptor methods[];



        private ServiceDescriptor(DescriptorProtos.ServiceDescriptorProto proto, FileDescriptor file, int index)
            throws DescriptorValidationException
        {
            this.index = index;
            this.proto = proto;
            fullName = Descriptors.computeFullName(file, null, proto.getName());
            this.file = file;
            methods = new MethodDescriptor[proto.getMethodCount()];
            for(int i = 0; i < proto.getMethodCount(); i++)
                methods[i] = new MethodDescriptor(proto.getMethod(i), file, this, i);

            file.pool.addSymbol(this);
        }

    }

    public static final class EnumValueDescriptor extends GenericDescriptor
        implements Internal.EnumLite
    {

        public int getIndex()
        {
            return index;
        }

        public DescriptorProtos.EnumValueDescriptorProto toProto()
        {
            return proto;
        }

        public String getName()
        {
            return proto.getName();
        }

        public int getNumber()
        {
            return proto.getNumber();
        }

        public String toString()
        {
            return proto.getName();
        }

        public String getFullName()
        {
            return fullName;
        }

        public FileDescriptor getFile()
        {
            return type.file;
        }

        public EnumDescriptor getType()
        {
            return type;
        }

        public DescriptorProtos.EnumValueOptions getOptions()
        {
            return proto.getOptions();
        }

        private void setProto(DescriptorProtos.EnumValueDescriptorProto proto)
        {
            this.proto = proto;
        }

        public volatile Message toProto()
        {
            return toProto();
        }

        static final Comparator BY_NUMBER = new Comparator() {

            public int compare(EnumValueDescriptor o1, EnumValueDescriptor o2)
            {
                return Integer.valueOf(o1.getNumber()).compareTo(Integer.valueOf(o2.getNumber()));
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((EnumValueDescriptor)obj, (EnumValueDescriptor)obj1);
            }

        }
;
        static final NumberGetter NUMBER_GETTER = new NumberGetter() {

            public int getNumber(EnumValueDescriptor enumValueDescriptor)
            {
                return enumValueDescriptor.getNumber();
            }

            public volatile int getNumber(Object obj)
            {
                return getNumber((EnumValueDescriptor)obj);
            }

        }
;
        private final int index;
        private DescriptorProtos.EnumValueDescriptorProto proto;
        private final String fullName;
        private final EnumDescriptor type;



        private EnumValueDescriptor(DescriptorProtos.EnumValueDescriptorProto proto, FileDescriptor file, EnumDescriptor parent, int index)
            throws DescriptorValidationException
        {
            this.index = index;
            this.proto = proto;
            type = parent;
            fullName = (new StringBuilder()).append(parent.getFullName()).append('.').append(proto.getName()).toString();
            file.pool.addSymbol(this);
        }

        private EnumValueDescriptor(EnumDescriptor parent, Integer number)
        {
            String name = (new StringBuilder()).append("UNKNOWN_ENUM_VALUE_").append(parent.getName()).append("_").append(number).toString();
            DescriptorProtos.EnumValueDescriptorProto proto = DescriptorProtos.EnumValueDescriptorProto.newBuilder().setName(name).setNumber(number.intValue()).build();
            index = -1;
            this.proto = proto;
            type = parent;
            fullName = (new StringBuilder()).append(parent.getFullName()).append('.').append(proto.getName()).toString();
        }


    }

    public static final class EnumDescriptor extends GenericDescriptor
        implements Internal.EnumLiteMap
    {
        private static class UnknownEnumValueReference extends WeakReference
        {

            private final int number;


            private UnknownEnumValueReference(int number, EnumValueDescriptor descriptor)
            {
                super(descriptor);
                this.number = number;
            }

        }


        public int getIndex()
        {
            return index;
        }

        public DescriptorProtos.EnumDescriptorProto toProto()
        {
            return proto;
        }

        public String getName()
        {
            return proto.getName();
        }

        public String getFullName()
        {
            return fullName;
        }

        public FileDescriptor getFile()
        {
            return file;
        }

        public Descriptor getContainingType()
        {
            return containingType;
        }

        public DescriptorProtos.EnumOptions getOptions()
        {
            return proto.getOptions();
        }

        public List getValues()
        {
            return Collections.unmodifiableList(Arrays.asList(values));
        }

        public EnumValueDescriptor findValueByName(String name)
        {
            GenericDescriptor result = file.pool.findSymbol((new StringBuilder()).append(fullName).append('.').append(name).toString());
            if(result instanceof EnumValueDescriptor)
                return (EnumValueDescriptor)result;
            else
                return null;
        }

        public EnumValueDescriptor findValueByNumber(int number)
        {
            return (EnumValueDescriptor)Descriptors.binarySearch(valuesSortedByNumber, distinctNumbers, EnumValueDescriptor.NUMBER_GETTER, number);
        }

        public EnumValueDescriptor findValueByNumberCreatingIfUnknown(int number)
        {
            EnumValueDescriptor result = findValueByNumber(number);
            if(result != null)
                return result;
            synchronized(this)
            {
                if(cleanupQueue == null)
                {
                    cleanupQueue = new ReferenceQueue();
                    unknownValues = new HashMap();
                } else
                {
                    do
                    {
                        UnknownEnumValueReference toClean = (UnknownEnumValueReference)cleanupQueue.poll();
                        if(toClean == null)
                            break;
                        unknownValues.remove(Integer.valueOf(toClean.number));
                    } while(true);
                }
                WeakReference reference = (WeakReference)unknownValues.get(Integer.valueOf(number));
                result = reference != null ? (EnumValueDescriptor)reference.get() : null;
                if(result == null)
                {
                    result = new EnumValueDescriptor(this, Integer.valueOf(number));
                    unknownValues.put(Integer.valueOf(number), new UnknownEnumValueReference(number, result));
                }
            }
            return result;
        }

        int getUnknownEnumValueDescriptorCount()
        {
            return unknownValues.size();
        }

        private void setProto(DescriptorProtos.EnumDescriptorProto proto)
        {
            this.proto = proto;
            for(int i = 0; i < values.length; i++)
                values[i].setProto(proto.getValue(i));

        }

        public volatile Message toProto()
        {
            return toProto();
        }

        public volatile Internal.EnumLite findValueByNumber(int i)
        {
            return findValueByNumber(i);
        }

        private final int index;
        private DescriptorProtos.EnumDescriptorProto proto;
        private final String fullName;
        private final FileDescriptor file;
        private final Descriptor containingType;
        private final EnumValueDescriptor values[];
        private final EnumValueDescriptor valuesSortedByNumber[];
        private final int distinctNumbers;
        private Map unknownValues;
        private ReferenceQueue cleanupQueue;



        private EnumDescriptor(DescriptorProtos.EnumDescriptorProto proto, FileDescriptor file, Descriptor parent, int index)
            throws DescriptorValidationException
        {
            unknownValues = null;
            cleanupQueue = null;
            this.index = index;
            this.proto = proto;
            fullName = Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            containingType = parent;
            if(proto.getValueCount() == 0)
                throw new DescriptorValidationException(this, "Enums must contain at least one value.");
            values = new EnumValueDescriptor[proto.getValueCount()];
            for(int i = 0; i < proto.getValueCount(); i++)
                values[i] = new EnumValueDescriptor(proto.getValue(i), file, this, i);

            valuesSortedByNumber = (EnumValueDescriptor[])values.clone();
            Arrays.sort(valuesSortedByNumber, EnumValueDescriptor.BY_NUMBER);
            int j = 0;
            for(int i = 1; i < proto.getValueCount(); i++)
            {
                EnumValueDescriptor oldValue = valuesSortedByNumber[j];
                EnumValueDescriptor newValue = valuesSortedByNumber[i];
                if(oldValue.getNumber() != newValue.getNumber())
                    valuesSortedByNumber[++j] = newValue;
            }

            distinctNumbers = j + 1;
            Arrays.fill(valuesSortedByNumber, distinctNumbers, proto.getValueCount(), null);
            file.pool.addSymbol(this);
        }

    }

    public static final class FieldDescriptor extends GenericDescriptor
        implements Comparable, FieldSet.FieldDescriptorLite
    {
        public static final class JavaType extends Enum
        {

            public static JavaType[] values()
            {
                return (JavaType[])$VALUES.clone();
            }

            public static JavaType valueOf(String name)
            {
                return (JavaType)Enum.valueOf(com/google/protobuf/Descriptors$FieldDescriptor$JavaType, name);
            }

            public static final JavaType INT;
            public static final JavaType LONG;
            public static final JavaType FLOAT;
            public static final JavaType DOUBLE;
            public static final JavaType BOOLEAN;
            public static final JavaType STRING;
            public static final JavaType BYTE_STRING;
            public static final JavaType ENUM;
            public static final JavaType MESSAGE;
            private final Object defaultDefault;
            private static final JavaType $VALUES[];

            static 
            {
                INT = new JavaType("INT", 0, Integer.valueOf(0));
                LONG = new JavaType("LONG", 1, Long.valueOf(0L));
                FLOAT = new JavaType("FLOAT", 2, Float.valueOf(0.0F));
                DOUBLE = new JavaType("DOUBLE", 3, Double.valueOf(0.0D));
                BOOLEAN = new JavaType("BOOLEAN", 4, Boolean.valueOf(false));
                STRING = new JavaType("STRING", 5, "");
                BYTE_STRING = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
                ENUM = new JavaType("ENUM", 7, null);
                MESSAGE = new JavaType("MESSAGE", 8, null);
                $VALUES = (new JavaType[] {
                    INT, LONG, FLOAT, DOUBLE, BOOLEAN, STRING, BYTE_STRING, ENUM, MESSAGE
                });
            }


            private JavaType(String s, int i, Object defaultDefault)
            {
                super(s, i);
                this.defaultDefault = defaultDefault;
            }
        }

        public static final class Type extends Enum
        {

            public static Type[] values()
            {
                return (Type[])$VALUES.clone();
            }

            public static Type valueOf(String name)
            {
                return (Type)Enum.valueOf(com/google/protobuf/Descriptors$FieldDescriptor$Type, name);
            }

            public DescriptorProtos.FieldDescriptorProto.Type toProto()
            {
                return DescriptorProtos.FieldDescriptorProto.Type.forNumber(ordinal() + 1);
            }

            public JavaType getJavaType()
            {
                return javaType;
            }

            public static Type valueOf(DescriptorProtos.FieldDescriptorProto.Type type)
            {
                return types[type.getNumber() - 1];
            }

            public static final Type DOUBLE;
            public static final Type FLOAT;
            public static final Type INT64;
            public static final Type UINT64;
            public static final Type INT32;
            public static final Type FIXED64;
            public static final Type FIXED32;
            public static final Type BOOL;
            public static final Type STRING;
            public static final Type GROUP;
            public static final Type MESSAGE;
            public static final Type BYTES;
            public static final Type UINT32;
            public static final Type ENUM;
            public static final Type SFIXED32;
            public static final Type SFIXED64;
            public static final Type SINT32;
            public static final Type SINT64;
            private static final Type types[] = values();
            private final JavaType javaType;
            private static final Type $VALUES[];

            static 
            {
                DOUBLE = new Type("DOUBLE", 0, JavaType.DOUBLE);
                FLOAT = new Type("FLOAT", 1, JavaType.FLOAT);
                INT64 = new Type("INT64", 2, JavaType.LONG);
                UINT64 = new Type("UINT64", 3, JavaType.LONG);
                INT32 = new Type("INT32", 4, JavaType.INT);
                FIXED64 = new Type("FIXED64", 5, JavaType.LONG);
                FIXED32 = new Type("FIXED32", 6, JavaType.INT);
                BOOL = new Type("BOOL", 7, JavaType.BOOLEAN);
                STRING = new Type("STRING", 8, JavaType.STRING);
                GROUP = new Type("GROUP", 9, JavaType.MESSAGE);
                MESSAGE = new Type("MESSAGE", 10, JavaType.MESSAGE);
                BYTES = new Type("BYTES", 11, JavaType.BYTE_STRING);
                UINT32 = new Type("UINT32", 12, JavaType.INT);
                ENUM = new Type("ENUM", 13, JavaType.ENUM);
                SFIXED32 = new Type("SFIXED32", 14, JavaType.INT);
                SFIXED64 = new Type("SFIXED64", 15, JavaType.LONG);
                SINT32 = new Type("SINT32", 16, JavaType.INT);
                SINT64 = new Type("SINT64", 17, JavaType.LONG);
                $VALUES = (new Type[] {
                    DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL, STRING, GROUP, 
                    MESSAGE, BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64
                });
            }


            private Type(String s, int i, JavaType javaType)
            {
                super(s, i);
                this.javaType = javaType;
            }
        }


        public int getIndex()
        {
            return index;
        }

        public DescriptorProtos.FieldDescriptorProto toProto()
        {
            return proto;
        }

        public String getName()
        {
            return proto.getName();
        }

        public int getNumber()
        {
            return proto.getNumber();
        }

        public String getFullName()
        {
            return fullName;
        }

        public String getJsonName()
        {
            String result = jsonName;
            if(result != null)
                return result;
            if(proto.hasJsonName())
                return jsonName = proto.getJsonName();
            else
                return jsonName = fieldNameToJsonName(proto.getName());
        }

        public JavaType getJavaType()
        {
            return type.getJavaType();
        }

        public WireFormat.JavaType getLiteJavaType()
        {
            return getLiteType().getJavaType();
        }

        public FileDescriptor getFile()
        {
            return file;
        }

        public Type getType()
        {
            return type;
        }

        public WireFormat.FieldType getLiteType()
        {
            return table[type.ordinal()];
        }

        public boolean needsUtf8Check()
        {
            if(type != Type.STRING)
                return false;
            if(getContainingType().getOptions().getMapEntry())
                return true;
            if(getFile().getSyntax() == FileDescriptor.Syntax.PROTO3)
                return true;
            else
                return getFile().getOptions().getJavaStringCheckUtf8();
        }

        public boolean isMapField()
        {
            return getType() == Type.MESSAGE && isRepeated() && getMessageType().getOptions().getMapEntry();
        }

        public boolean isRequired()
        {
            return proto.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED;
        }

        public boolean isOptional()
        {
            return proto.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
        }

        public boolean isRepeated()
        {
            return proto.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED;
        }

        public boolean isPacked()
        {
            if(!isPackable())
                return false;
            if(getFile().getSyntax() == FileDescriptor.Syntax.PROTO2)
                return getOptions().getPacked();
            else
                return !getOptions().hasPacked() || getOptions().getPacked();
        }

        public boolean isPackable()
        {
            return isRepeated() && getLiteType().isPackable();
        }

        public boolean hasDefaultValue()
        {
            return proto.hasDefaultValue();
        }

        public Object getDefaultValue()
        {
            if(getJavaType() == JavaType.MESSAGE)
                throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
            else
                return defaultValue;
        }

        public DescriptorProtos.FieldOptions getOptions()
        {
            return proto.getOptions();
        }

        public boolean isExtension()
        {
            return proto.hasExtendee();
        }

        public Descriptor getContainingType()
        {
            return containingType;
        }

        public OneofDescriptor getContainingOneof()
        {
            return containingOneof;
        }

        public OneofDescriptor getRealContainingOneof()
        {
            return containingOneof == null || containingOneof.isSynthetic() ? null : containingOneof;
        }

        public boolean hasOptionalKeyword()
        {
            return isProto3Optional || file.getSyntax() == FileDescriptor.Syntax.PROTO2 && isOptional() && getContainingOneof() == null;
        }

        public boolean hasPresence()
        {
            if(isRepeated())
                return false;
            else
                return getType() == Type.MESSAGE || getType() == Type.GROUP || getContainingOneof() != null || file.getSyntax() == FileDescriptor.Syntax.PROTO2;
        }

        public Descriptor getExtensionScope()
        {
            if(!isExtension())
                throw new UnsupportedOperationException(String.format("This field is not an extension. (%s)", new Object[] {
                    fullName
                }));
            else
                return extensionScope;
        }

        public Descriptor getMessageType()
        {
            if(getJavaType() != JavaType.MESSAGE)
                throw new UnsupportedOperationException(String.format("This field is not of message type. (%s)", new Object[] {
                    fullName
                }));
            else
                return messageType;
        }

        public EnumDescriptor getEnumType()
        {
            if(getJavaType() != JavaType.ENUM)
                throw new UnsupportedOperationException(String.format("This field is not of enum type. (%s)", new Object[] {
                    fullName
                }));
            else
                return enumType;
        }

        public int compareTo(FieldDescriptor other)
        {
            if(other.containingType != containingType)
                throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
            else
                return getNumber() - other.getNumber();
        }

        public String toString()
        {
            return getFullName();
        }

        private static String fieldNameToJsonName(String name)
        {
            int length = name.length();
            StringBuilder result = new StringBuilder(length);
            boolean isNextUpperCase = false;
            for(int i = 0; i < length; i++)
            {
                char ch = name.charAt(i);
                if(ch == '_')
                {
                    isNextUpperCase = true;
                    continue;
                }
                if(isNextUpperCase)
                {
                    if('a' <= ch && ch <= 'z')
                        ch = (char)((ch - 97) + 65);
                    result.append(ch);
                    isNextUpperCase = false;
                } else
                {
                    result.append(ch);
                }
            }

            return result.toString();
        }

        private void crossLink()
            throws DescriptorValidationException
        {
            if(proto.hasExtendee())
            {
                GenericDescriptor extendee = file.pool.lookupSymbol(proto.getExtendee(), this, DescriptorPool.SearchFilter.TYPES_ONLY);
                if(!(extendee instanceof Descriptor))
                    throw new DescriptorValidationException(this, (new StringBuilder()).append('"').append(proto.getExtendee()).append("\" is not a message type.").toString());
                containingType = (Descriptor)extendee;
                if(!getContainingType().isExtensionNumber(getNumber()))
                    throw new DescriptorValidationException(this, (new StringBuilder()).append('"').append(getContainingType().getFullName()).append("\" does not declare ").append(getNumber()).append(" as an extension number.").toString());
            }
            if(proto.hasTypeName())
            {
                GenericDescriptor typeDescriptor = file.pool.lookupSymbol(proto.getTypeName(), this, DescriptorPool.SearchFilter.TYPES_ONLY);
                if(!proto.hasType())
                    if(typeDescriptor instanceof Descriptor)
                        type = Type.MESSAGE;
                    else
                    if(typeDescriptor instanceof EnumDescriptor)
                        type = Type.ENUM;
                    else
                        throw new DescriptorValidationException(this, (new StringBuilder()).append('"').append(proto.getTypeName()).append("\" is not a type.").toString());
                if(getJavaType() == JavaType.MESSAGE)
                {
                    if(!(typeDescriptor instanceof Descriptor))
                        throw new DescriptorValidationException(this, (new StringBuilder()).append('"').append(proto.getTypeName()).append("\" is not a message type.").toString());
                    messageType = (Descriptor)typeDescriptor;
                    if(proto.hasDefaultValue())
                        throw new DescriptorValidationException(this, "Messages can't have default values.");
                } else
                if(getJavaType() == JavaType.ENUM)
                {
                    if(!(typeDescriptor instanceof EnumDescriptor))
                        throw new DescriptorValidationException(this, (new StringBuilder()).append('"').append(proto.getTypeName()).append("\" is not an enum type.").toString());
                    enumType = (EnumDescriptor)typeDescriptor;
                } else
                {
                    throw new DescriptorValidationException(this, "Field with primitive type has type_name.");
                }
            } else
            if(getJavaType() == JavaType.MESSAGE || getJavaType() == JavaType.ENUM)
                throw new DescriptorValidationException(this, "Field with message or enum type missing type_name.");
            if(proto.getOptions().getPacked() && !isPackable())
                throw new DescriptorValidationException(this, "[packed = true] can only be specified for repeated primitive fields.");
            static class _cls1
            {

                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[];
                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[];

                static 
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = new int[FieldDescriptor.JavaType.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[FieldDescriptor.JavaType.ENUM.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[FieldDescriptor.JavaType.MESSAGE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = new int[FieldDescriptor.Type.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.INT32.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SINT32.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.UINT32.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.FIXED32.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.INT64.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SINT64.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SFIXED64.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.UINT64.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.FIXED64.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError nosuchfielderror11) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.FLOAT.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError nosuchfielderror12) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.DOUBLE.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError nosuchfielderror13) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.BOOL.ordinal()] = 13;
                    }
                    catch(NoSuchFieldError nosuchfielderror14) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.STRING.ordinal()] = 14;
                    }
                    catch(NoSuchFieldError nosuchfielderror15) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.BYTES.ordinal()] = 15;
                    }
                    catch(NoSuchFieldError nosuchfielderror16) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.ENUM.ordinal()] = 16;
                    }
                    catch(NoSuchFieldError nosuchfielderror17) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
                    }
                    catch(NoSuchFieldError nosuchfielderror18) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.GROUP.ordinal()] = 18;
                    }
                    catch(NoSuchFieldError nosuchfielderror19) { }
                }
            }

            if(proto.hasDefaultValue())
            {
                if(isRepeated())
                    throw new DescriptorValidationException(this, "Repeated fields cannot have default values.", null);
                try
                {
                    switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[getType().ordinal()])
                    {
                    case 1: // '\001'
                    case 2: // '\002'
                    case 3: // '\003'
                        defaultValue = Integer.valueOf(TextFormat.parseInt32(proto.getDefaultValue()));
                        break;

                    case 4: // '\004'
                    case 5: // '\005'
                        defaultValue = Integer.valueOf(TextFormat.parseUInt32(proto.getDefaultValue()));
                        break;

                    case 6: // '\006'
                    case 7: // '\007'
                    case 8: // '\b'
                        defaultValue = Long.valueOf(TextFormat.parseInt64(proto.getDefaultValue()));
                        break;

                    case 9: // '\t'
                    case 10: // '\n'
                        defaultValue = Long.valueOf(TextFormat.parseUInt64(proto.getDefaultValue()));
                        break;

                    case 11: // '\013'
                        if(proto.getDefaultValue().equals("inf"))
                            defaultValue = Float.valueOf((1.0F / 0.0F));
                        else
                        if(proto.getDefaultValue().equals("-inf"))
                            defaultValue = Float.valueOf((-1.0F / 0.0F));
                        else
                        if(proto.getDefaultValue().equals("nan"))
                            defaultValue = Float.valueOf((0.0F / 0.0F));
                        else
                            defaultValue = Float.valueOf(proto.getDefaultValue());
                        break;

                    case 12: // '\f'
                        if(proto.getDefaultValue().equals("inf"))
                            defaultValue = Double.valueOf((1.0D / 0.0D));
                        else
                        if(proto.getDefaultValue().equals("-inf"))
                            defaultValue = Double.valueOf((-1.0D / 0.0D));
                        else
                        if(proto.getDefaultValue().equals("nan"))
                            defaultValue = Double.valueOf((0.0D / 0.0D));
                        else
                            defaultValue = Double.valueOf(proto.getDefaultValue());
                        break;

                    case 13: // '\r'
                        defaultValue = Boolean.valueOf(proto.getDefaultValue());
                        break;

                    case 14: // '\016'
                        defaultValue = proto.getDefaultValue();
                        break;

                    case 15: // '\017'
                        try
                        {
                            defaultValue = TextFormat.unescapeBytes(proto.getDefaultValue());
                        }
                        catch(TextFormat.InvalidEscapeSequenceException e)
                        {
                            throw new DescriptorValidationException(this, (new StringBuilder()).append("Couldn't parse default value: ").append(e.getMessage()).toString(), e, null);
                        }
                        break;

                    case 16: // '\020'
                        defaultValue = enumType.findValueByName(proto.getDefaultValue());
                        if(defaultValue == null)
                            throw new DescriptorValidationException(this, (new StringBuilder()).append("Unknown enum default value: \"").append(proto.getDefaultValue()).append('"').toString(), null);
                        break;

                    case 17: // '\021'
                    case 18: // '\022'
                        throw new DescriptorValidationException(this, "Message type had default value.", null);
                    }
                }
                catch(NumberFormatException e)
                {
                    throw new DescriptorValidationException(this, (new StringBuilder()).append("Could not parse default value: \"").append(proto.getDefaultValue()).append('"').toString(), e, null);
                }
            } else
            if(isRepeated())
                defaultValue = Collections.emptyList();
            else
                switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.JavaType[getJavaType().ordinal()])
                {
                case 1: // '\001'
                    defaultValue = enumType.getValues().get(0);
                    break;

                case 2: // '\002'
                    defaultValue = null;
                    break;

                default:
                    defaultValue = getJavaType().defaultDefault;
                    break;
                }
            if(containingType != null && containingType.getOptions().getMessageSetWireFormat())
                if(isExtension())
                {
                    if(!isOptional() || getType() != Type.MESSAGE)
                        throw new DescriptorValidationException(this, "Extensions of MessageSets must be optional messages.", null);
                } else
                {
                    throw new DescriptorValidationException(this, "MessageSets cannot have fields, only extensions.", null);
                }
        }

        private void setProto(DescriptorProtos.FieldDescriptorProto proto)
        {
            this.proto = proto;
        }

        public MessageLite.Builder internalMergeFrom(MessageLite.Builder to, MessageLite from)
        {
            return ((Message.Builder)to).mergeFrom((Message)from);
        }

        public volatile Message toProto()
        {
            return toProto();
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((FieldDescriptor)obj);
        }

        public volatile Internal.EnumLiteMap getEnumType()
        {
            return getEnumType();
        }

        private static final NumberGetter NUMBER_GETTER = new NumberGetter() {

            public int getNumber(FieldDescriptor fieldDescriptor)
            {
                return fieldDescriptor.getNumber();
            }

            public volatile int getNumber(Object obj)
            {
                return getNumber((FieldDescriptor)obj);
            }

        }
;
        private static final WireFormat.FieldType table[] = WireFormat.FieldType.values();
        private final int index;
        private DescriptorProtos.FieldDescriptorProto proto;
        private final String fullName;
        private String jsonName;
        private final FileDescriptor file;
        private final Descriptor extensionScope;
        private final boolean isProto3Optional;
        private Type type;
        private Descriptor containingType;
        private Descriptor messageType;
        private OneofDescriptor containingOneof;
        private EnumDescriptor enumType;
        private Object defaultValue;

        static 
        {
            if(Type.types.length != DescriptorProtos.FieldDescriptorProto.Type.values().length)
                throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
        }





        private FieldDescriptor(DescriptorProtos.FieldDescriptorProto proto, FileDescriptor file, Descriptor parent, int index, boolean isExtension)
            throws DescriptorValidationException
        {
            this.index = index;
            this.proto = proto;
            fullName = Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            if(proto.hasType())
                type = Type.valueOf(proto.getType());
            isProto3Optional = proto.getProto3Optional();
            if(getNumber() <= 0)
                throw new DescriptorValidationException(this, "Field numbers must be positive integers.");
            if(isExtension)
            {
                if(!proto.hasExtendee())
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee not set for extension field.");
                containingType = null;
                if(parent != null)
                    extensionScope = parent;
                else
                    extensionScope = null;
                if(proto.hasOneofIndex())
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.oneof_index set for extension field.");
                containingOneof = null;
            } else
            {
                if(proto.hasExtendee())
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee set for non-extension field.");
                containingType = parent;
                if(proto.hasOneofIndex())
                {
                    if(proto.getOneofIndex() < 0 || proto.getOneofIndex() >= parent.toProto().getOneofDeclCount())
                        throw new DescriptorValidationException(this, (new StringBuilder()).append("FieldDescriptorProto.oneof_index is out of range for type ").append(parent.getName()).toString());
                    containingOneof = (OneofDescriptor)parent.getOneofs().get(proto.getOneofIndex());
                    containingOneof.fieldCount++;
                } else
                {
                    containingOneof = null;
                }
                extensionScope = null;
            }
            file.pool.addSymbol(this);
        }

    }

    public static final class Descriptor extends GenericDescriptor
    {

        public int getIndex()
        {
            return index;
        }

        public DescriptorProtos.DescriptorProto toProto()
        {
            return proto;
        }

        public String getName()
        {
            return proto.getName();
        }

        public String getFullName()
        {
            return fullName;
        }

        public FileDescriptor getFile()
        {
            return file;
        }

        public Descriptor getContainingType()
        {
            return containingType;
        }

        public DescriptorProtos.MessageOptions getOptions()
        {
            return proto.getOptions();
        }

        public List getFields()
        {
            return Collections.unmodifiableList(Arrays.asList(fields));
        }

        public List getOneofs()
        {
            return Collections.unmodifiableList(Arrays.asList(oneofs));
        }

        public List getRealOneofs()
        {
            return Collections.unmodifiableList(Arrays.asList(oneofs).subList(0, realOneofCount));
        }

        public List getExtensions()
        {
            return Collections.unmodifiableList(Arrays.asList(extensions));
        }

        public List getNestedTypes()
        {
            return Collections.unmodifiableList(Arrays.asList(nestedTypes));
        }

        public List getEnumTypes()
        {
            return Collections.unmodifiableList(Arrays.asList(enumTypes));
        }

        public boolean isExtensionNumber(int number)
        {
            int index = Arrays.binarySearch(extensionRangeLowerBounds, number);
            if(index < 0)
                index = ~index - 1;
            return index >= 0 && number < extensionRangeUpperBounds[index];
        }

        public boolean isReservedNumber(int number)
        {
            for(Iterator iterator = proto.getReservedRangeList().iterator(); iterator.hasNext();)
            {
                DescriptorProtos.DescriptorProto.ReservedRange range = (DescriptorProtos.DescriptorProto.ReservedRange)iterator.next();
                if(range.getStart() <= number && number < range.getEnd())
                    return true;
            }

            return false;
        }

        public boolean isReservedName(String name)
        {
            Internal.checkNotNull(name);
            for(Iterator iterator = proto.getReservedNameList().iterator(); iterator.hasNext();)
            {
                String reservedName = (String)iterator.next();
                if(reservedName.equals(name))
                    return true;
            }

            return false;
        }

        public boolean isExtendable()
        {
            return !proto.getExtensionRangeList().isEmpty();
        }

        public FieldDescriptor findFieldByName(String name)
        {
            GenericDescriptor result = file.pool.findSymbol((new StringBuilder()).append(fullName).append('.').append(name).toString());
            if(result instanceof FieldDescriptor)
                return (FieldDescriptor)result;
            else
                return null;
        }

        public FieldDescriptor findFieldByNumber(int number)
        {
            return (FieldDescriptor)Descriptors.binarySearch(fieldsSortedByNumber, fieldsSortedByNumber.length, FieldDescriptor.NUMBER_GETTER, number);
        }

        public Descriptor findNestedTypeByName(String name)
        {
            GenericDescriptor result = file.pool.findSymbol((new StringBuilder()).append(fullName).append('.').append(name).toString());
            if(result instanceof Descriptor)
                return (Descriptor)result;
            else
                return null;
        }

        public EnumDescriptor findEnumTypeByName(String name)
        {
            GenericDescriptor result = file.pool.findSymbol((new StringBuilder()).append(fullName).append('.').append(name).toString());
            if(result instanceof EnumDescriptor)
                return (EnumDescriptor)result;
            else
                return null;
        }

        private void crossLink()
            throws DescriptorValidationException
        {
            Object aobj[] = nestedTypes;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Descriptor nestedType = aobj[j];
                nestedType.crossLink();
            }

            aobj = fields;
            i = aobj.length;
            for(int k = 0; k < i; k++)
            {
                FieldDescriptor field = aobj[k];
                field.crossLink();
            }

            Arrays.sort(fieldsSortedByNumber);
            validateNoDuplicateFieldNumbers();
            aobj = extensions;
            i = aobj.length;
            for(int l = 0; l < i; l++)
            {
                FieldDescriptor extension = aobj[l];
                extension.crossLink();
            }

        }

        private void validateNoDuplicateFieldNumbers()
            throws DescriptorValidationException
        {
            for(int i = 0; i + 1 < fieldsSortedByNumber.length; i++)
            {
                FieldDescriptor old = fieldsSortedByNumber[i];
                FieldDescriptor field = fieldsSortedByNumber[i + 1];
                if(old.getNumber() == field.getNumber())
                    throw new DescriptorValidationException(field, (new StringBuilder()).append("Field number ").append(field.getNumber()).append(" has already been used in \"").append(field.getContainingType().getFullName()).append("\" by field \"").append(old.getName()).append("\".").toString(), null);
            }

        }

        private void setProto(DescriptorProtos.DescriptorProto proto)
        {
            this.proto = proto;
            for(int i = 0; i < nestedTypes.length; i++)
                nestedTypes[i].setProto(proto.getNestedType(i));

            for(int i = 0; i < oneofs.length; i++)
                oneofs[i].setProto(proto.getOneofDecl(i));

            for(int i = 0; i < enumTypes.length; i++)
                enumTypes[i].setProto(proto.getEnumType(i));

            for(int i = 0; i < fields.length; i++)
                fields[i].setProto(proto.getField(i));

            for(int i = 0; i < extensions.length; i++)
                extensions[i].setProto(proto.getExtension(i));

        }

        public volatile Message toProto()
        {
            return toProto();
        }

        private final int index;
        private DescriptorProtos.DescriptorProto proto;
        private final String fullName;
        private final FileDescriptor file;
        private final Descriptor containingType;
        private final Descriptor nestedTypes[];
        private final EnumDescriptor enumTypes[];
        private final FieldDescriptor fields[];
        private final FieldDescriptor fieldsSortedByNumber[];
        private final FieldDescriptor extensions[];
        private final OneofDescriptor oneofs[];
        private final int realOneofCount;
        private final int extensionRangeLowerBounds[] = {
            1
        };
        private final int extensionRangeUpperBounds[] = {
            0x20000000
        };



        Descriptor(String fullname)
            throws DescriptorValidationException
        {
            String name = fullname;
            String packageName = "";
            int pos = fullname.lastIndexOf('.');
            if(pos != -1)
            {
                name = fullname.substring(pos + 1);
                packageName = fullname.substring(0, pos);
            }
            index = 0;
            proto = DescriptorProtos.DescriptorProto.newBuilder().setName(name).addExtensionRange(DescriptorProtos.DescriptorProto.ExtensionRange.newBuilder().setStart(1).setEnd(0x20000000).build()).build();
            fullName = fullname;
            containingType = null;
            nestedTypes = Descriptors.EMPTY_DESCRIPTORS;
            enumTypes = Descriptors.EMPTY_ENUM_DESCRIPTORS;
            fields = Descriptors.EMPTY_FIELD_DESCRIPTORS;
            fieldsSortedByNumber = Descriptors.EMPTY_FIELD_DESCRIPTORS;
            extensions = Descriptors.EMPTY_FIELD_DESCRIPTORS;
            oneofs = Descriptors.EMPTY_ONEOF_DESCRIPTORS;
            realOneofCount = 0;
            file = new FileDescriptor(packageName, this);
        }

        private Descriptor(DescriptorProtos.DescriptorProto proto, FileDescriptor file, Descriptor parent, int index)
            throws DescriptorValidationException
        {
            this.index = index;
            this.proto = proto;
            fullName = Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            containingType = parent;
            oneofs = proto.getOneofDeclCount() <= 0 ? Descriptors.EMPTY_ONEOF_DESCRIPTORS : new OneofDescriptor[proto.getOneofDeclCount()];
            for(int i = 0; i < proto.getOneofDeclCount(); i++)
                oneofs[i] = new OneofDescriptor(proto.getOneofDecl(i), file, this, i);

            nestedTypes = proto.getNestedTypeCount() <= 0 ? Descriptors.EMPTY_DESCRIPTORS : new Descriptor[proto.getNestedTypeCount()];
            for(int i = 0; i < proto.getNestedTypeCount(); i++)
                nestedTypes[i] = new Descriptor(proto.getNestedType(i), file, this, i);

            enumTypes = proto.getEnumTypeCount() <= 0 ? Descriptors.EMPTY_ENUM_DESCRIPTORS : new EnumDescriptor[proto.getEnumTypeCount()];
            for(int i = 0; i < proto.getEnumTypeCount(); i++)
                enumTypes[i] = new EnumDescriptor(proto.getEnumType(i), file, this, i);

            fields = proto.getFieldCount() <= 0 ? Descriptors.EMPTY_FIELD_DESCRIPTORS : new FieldDescriptor[proto.getFieldCount()];
            for(int i = 0; i < proto.getFieldCount(); i++)
                fields[i] = new FieldDescriptor(proto.getField(i), file, this, i, false);

            fieldsSortedByNumber = proto.getFieldCount() <= 0 ? Descriptors.EMPTY_FIELD_DESCRIPTORS : (FieldDescriptor[])fields.clone();
            extensions = proto.getExtensionCount() <= 0 ? Descriptors.EMPTY_FIELD_DESCRIPTORS : new FieldDescriptor[proto.getExtensionCount()];
            for(int i = 0; i < proto.getExtensionCount(); i++)
                extensions[i] = new FieldDescriptor(proto.getExtension(i), file, this, i, true);

            for(int i = 0; i < proto.getOneofDeclCount(); i++)
            {
                oneofs[i].fields = new FieldDescriptor[oneofs[i].getFieldCount()];
                oneofs[i].fieldCount = 0;
            }

            for(int i = 0; i < proto.getFieldCount(); i++)
            {
                OneofDescriptor oneofDescriptor = fields[i].getContainingOneof();
                if(oneofDescriptor != null)
                    oneofDescriptor.fields[oneofDescriptor.fieldCount++] = fields[i];
            }

            int syntheticOneofCount = 0;
            OneofDescriptor aoneofdescriptor[] = oneofs;
            int j = aoneofdescriptor.length;
            for(int k = 0; k < j; k++)
            {
                OneofDescriptor oneof = aoneofdescriptor[k];
                if(oneof.isSynthetic())
                {
                    syntheticOneofCount++;
                    continue;
                }
                if(syntheticOneofCount > 0)
                    throw new DescriptorValidationException(this, "Synthetic oneofs must come last.");
            }

            realOneofCount = oneofs.length - syntheticOneofCount;
            file.pool.addSymbol(this);
            if(proto.getExtensionRangeCount() > 0)
            {
                extensionRangeLowerBounds = new int[proto.getExtensionRangeCount()];
                extensionRangeUpperBounds = new int[proto.getExtensionRangeCount()];
                int i = 0;
                for(Iterator iterator = proto.getExtensionRangeList().iterator(); iterator.hasNext();)
                {
                    DescriptorProtos.DescriptorProto.ExtensionRange range = (DescriptorProtos.DescriptorProto.ExtensionRange)iterator.next();
                    extensionRangeLowerBounds[i] = range.getStart();
                    extensionRangeUpperBounds[i] = range.getEnd();
                    i++;
                }

                Arrays.sort(extensionRangeLowerBounds);
                Arrays.sort(extensionRangeUpperBounds);
            } else
            {
                extensionRangeLowerBounds = Descriptors.EMPTY_INT_ARRAY;
                extensionRangeUpperBounds = Descriptors.EMPTY_INT_ARRAY;
            }
        }

    }

    public static final class FileDescriptor extends GenericDescriptor
    {
        /**
         * @deprecated Interface InternalDescriptorAssigner is deprecated
         */

        public static interface InternalDescriptorAssigner
        {

            public abstract ExtensionRegistry assignDescriptors(FileDescriptor filedescriptor);
        }

        public static final class Syntax extends Enum
        {

            public static Syntax[] values()
            {
                return (Syntax[])$VALUES.clone();
            }

            public static Syntax valueOf(String name)
            {
                return (Syntax)Enum.valueOf(com/google/protobuf/Descriptors$FileDescriptor$Syntax, name);
            }

            public static final Syntax UNKNOWN;
            public static final Syntax PROTO2;
            public static final Syntax PROTO3;
            private final String name;
            private static final Syntax $VALUES[];

            static 
            {
                UNKNOWN = new Syntax("UNKNOWN", 0, "unknown");
                PROTO2 = new Syntax("PROTO2", 1, "proto2");
                PROTO3 = new Syntax("PROTO3", 2, "proto3");
                $VALUES = (new Syntax[] {
                    UNKNOWN, PROTO2, PROTO3
                });
            }


            private Syntax(String s, int i, String name)
            {
                super(s, i);
                this.name = name;
            }
        }


        public DescriptorProtos.FileDescriptorProto toProto()
        {
            return proto;
        }

        public String getName()
        {
            return proto.getName();
        }

        public FileDescriptor getFile()
        {
            return this;
        }

        public String getFullName()
        {
            return proto.getName();
        }

        public String getPackage()
        {
            return proto.getPackage();
        }

        public DescriptorProtos.FileOptions getOptions()
        {
            return proto.getOptions();
        }

        public List getMessageTypes()
        {
            return Collections.unmodifiableList(Arrays.asList(messageTypes));
        }

        public List getEnumTypes()
        {
            return Collections.unmodifiableList(Arrays.asList(enumTypes));
        }

        public List getServices()
        {
            return Collections.unmodifiableList(Arrays.asList(services));
        }

        public List getExtensions()
        {
            return Collections.unmodifiableList(Arrays.asList(extensions));
        }

        public List getDependencies()
        {
            return Collections.unmodifiableList(Arrays.asList(dependencies));
        }

        public List getPublicDependencies()
        {
            return Collections.unmodifiableList(Arrays.asList(publicDependencies));
        }

        public Syntax getSyntax()
        {
            if(Syntax.PROTO3.name.equals(proto.getSyntax()))
                return Syntax.PROTO3;
            else
                return Syntax.PROTO2;
        }

        public Descriptor findMessageTypeByName(String name)
        {
            if(name.indexOf('.') != -1)
                return null;
            String packageName = getPackage();
            if(!packageName.isEmpty())
                name = (new StringBuilder()).append(packageName).append('.').append(name).toString();
            GenericDescriptor result = pool.findSymbol(name);
            if((result instanceof Descriptor) && result.getFile() == this)
                return (Descriptor)result;
            else
                return null;
        }

        public EnumDescriptor findEnumTypeByName(String name)
        {
            if(name.indexOf('.') != -1)
                return null;
            String packageName = getPackage();
            if(!packageName.isEmpty())
                name = (new StringBuilder()).append(packageName).append('.').append(name).toString();
            GenericDescriptor result = pool.findSymbol(name);
            if((result instanceof EnumDescriptor) && result.getFile() == this)
                return (EnumDescriptor)result;
            else
                return null;
        }

        public ServiceDescriptor findServiceByName(String name)
        {
            if(name.indexOf('.') != -1)
                return null;
            String packageName = getPackage();
            if(!packageName.isEmpty())
                name = (new StringBuilder()).append(packageName).append('.').append(name).toString();
            GenericDescriptor result = pool.findSymbol(name);
            if((result instanceof ServiceDescriptor) && result.getFile() == this)
                return (ServiceDescriptor)result;
            else
                return null;
        }

        public FieldDescriptor findExtensionByName(String name)
        {
            if(name.indexOf('.') != -1)
                return null;
            String packageName = getPackage();
            if(!packageName.isEmpty())
                name = (new StringBuilder()).append(packageName).append('.').append(name).toString();
            GenericDescriptor result = pool.findSymbol(name);
            if((result instanceof FieldDescriptor) && result.getFile() == this)
                return (FieldDescriptor)result;
            else
                return null;
        }

        public static FileDescriptor buildFrom(DescriptorProtos.FileDescriptorProto proto, FileDescriptor dependencies[])
            throws DescriptorValidationException
        {
            return buildFrom(proto, dependencies, false);
        }

        public static FileDescriptor buildFrom(DescriptorProtos.FileDescriptorProto proto, FileDescriptor dependencies[], boolean allowUnknownDependencies)
            throws DescriptorValidationException
        {
            DescriptorPool pool = new DescriptorPool(dependencies, allowUnknownDependencies);
            FileDescriptor result = new FileDescriptor(proto, dependencies, pool, allowUnknownDependencies);
            result.crossLink();
            return result;
        }

        private static byte[] latin1Cat(String strings[])
        {
            if(strings.length == 1)
                return strings[0].getBytes(Internal.ISO_8859_1);
            StringBuilder descriptorData = new StringBuilder();
            String as[] = strings;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String part = as[j];
                descriptorData.append(part);
            }

            return descriptorData.toString().getBytes(Internal.ISO_8859_1);
        }

        private static FileDescriptor[] findDescriptors(Class descriptorOuterClass, String dependencyClassNames[], String dependencyFileNames[])
        {
            List descriptors = new ArrayList();
            for(int i = 0; i < dependencyClassNames.length; i++)
                try
                {
                    Class clazz = descriptorOuterClass.getClassLoader().loadClass(dependencyClassNames[i]);
                    descriptors.add((FileDescriptor)clazz.getField("descriptor").get(null));
                }
                catch(Exception e)
                {
                    Descriptors.logger.warning((new StringBuilder()).append("Descriptors for \"").append(dependencyFileNames[i]).append("\" can not be found.").toString());
                }

            return (FileDescriptor[])descriptors.toArray(new FileDescriptor[0]);
        }

        /**
         * @deprecated Method internalBuildGeneratedFileFrom is deprecated
         */

        public static void internalBuildGeneratedFileFrom(String descriptorDataParts[], FileDescriptor dependencies[], InternalDescriptorAssigner descriptorAssigner)
        {
            byte descriptorBytes[] = latin1Cat(descriptorDataParts);
            DescriptorProtos.FileDescriptorProto proto;
            try
            {
                proto = DescriptorProtos.FileDescriptorProto.parseFrom(descriptorBytes);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e);
            }
            FileDescriptor result;
            try
            {
                result = buildFrom(proto, dependencies, true);
            }
            catch(DescriptorValidationException e)
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid embedded descriptor for \"").append(proto.getName()).append("\".").toString(), e);
            }
            ExtensionRegistry registry = descriptorAssigner.assignDescriptors(result);
            if(registry != null)
            {
                try
                {
                    proto = DescriptorProtos.FileDescriptorProto.parseFrom(descriptorBytes, registry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e);
                }
                result.setProto(proto);
            }
        }

        public static FileDescriptor internalBuildGeneratedFileFrom(String descriptorDataParts[], FileDescriptor dependencies[])
        {
            byte descriptorBytes[] = latin1Cat(descriptorDataParts);
            DescriptorProtos.FileDescriptorProto proto;
            try
            {
                proto = DescriptorProtos.FileDescriptorProto.parseFrom(descriptorBytes);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e);
            }
            try
            {
                return buildFrom(proto, dependencies, true);
            }
            catch(DescriptorValidationException e)
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid embedded descriptor for \"").append(proto.getName()).append("\".").toString(), e);
            }
        }

        /**
         * @deprecated Method internalBuildGeneratedFileFrom is deprecated
         */

        public static void internalBuildGeneratedFileFrom(String descriptorDataParts[], Class descriptorOuterClass, String dependencyClassNames[], String dependencyFileNames[], InternalDescriptorAssigner descriptorAssigner)
        {
            FileDescriptor dependencies[] = findDescriptors(descriptorOuterClass, dependencyClassNames, dependencyFileNames);
            internalBuildGeneratedFileFrom(descriptorDataParts, dependencies, descriptorAssigner);
        }

        public static FileDescriptor internalBuildGeneratedFileFrom(String descriptorDataParts[], Class descriptorOuterClass, String dependencyClassNames[], String dependencyFileNames[])
        {
            FileDescriptor dependencies[] = findDescriptors(descriptorOuterClass, dependencyClassNames, dependencyFileNames);
            return internalBuildGeneratedFileFrom(descriptorDataParts, dependencies);
        }

        public static void internalUpdateFileDescriptor(FileDescriptor descriptor, ExtensionRegistry registry)
        {
            ByteString bytes = descriptor.proto.toByteString();
            DescriptorProtos.FileDescriptorProto proto;
            try
            {
                proto = DescriptorProtos.FileDescriptorProto.parseFrom(bytes, registry);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e);
            }
            descriptor.setProto(proto);
        }

        private void crossLink()
            throws DescriptorValidationException
        {
            Object aobj[] = messageTypes;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Descriptor messageType = aobj[j];
                messageType.crossLink();
            }

            aobj = services;
            i = aobj.length;
            for(int k = 0; k < i; k++)
            {
                ServiceDescriptor service = aobj[k];
                service.crossLink();
            }

            aobj = extensions;
            i = aobj.length;
            for(int l = 0; l < i; l++)
            {
                FieldDescriptor extension = aobj[l];
                extension.crossLink();
            }

        }

        private void setProto(DescriptorProtos.FileDescriptorProto proto)
        {
            this.proto = proto;
            for(int i = 0; i < messageTypes.length; i++)
                messageTypes[i].setProto(proto.getMessageType(i));

            for(int i = 0; i < enumTypes.length; i++)
                enumTypes[i].setProto(proto.getEnumType(i));

            for(int i = 0; i < services.length; i++)
                services[i].setProto(proto.getService(i));

            for(int i = 0; i < extensions.length; i++)
                extensions[i].setProto(proto.getExtension(i));

        }

        boolean supportsUnknownEnumValue()
        {
            return getSyntax() == Syntax.PROTO3;
        }

        public volatile Message toProto()
        {
            return toProto();
        }

        private DescriptorProtos.FileDescriptorProto proto;
        private final Descriptor messageTypes[];
        private final EnumDescriptor enumTypes[];
        private final ServiceDescriptor services[];
        private final FieldDescriptor extensions[];
        private final FileDescriptor dependencies[];
        private final FileDescriptor publicDependencies[];
        private final DescriptorPool pool;


        private FileDescriptor(DescriptorProtos.FileDescriptorProto proto, FileDescriptor dependencies[], DescriptorPool pool, boolean allowUnknownDependencies)
            throws DescriptorValidationException
        {
            this.pool = pool;
            this.proto = proto;
            this.dependencies = (FileDescriptor[])dependencies.clone();
            HashMap nameToFileMap = new HashMap();
            FileDescriptor afiledescriptor[] = dependencies;
            int j = afiledescriptor.length;
            for(int k = 0; k < j; k++)
            {
                FileDescriptor file = afiledescriptor[k];
                nameToFileMap.put(file.getName(), file);
            }

            List publicDependencies = new ArrayList();
            for(int i = 0; i < proto.getPublicDependencyCount(); i++)
            {
                int index = proto.getPublicDependency(i);
                if(index < 0 || index >= proto.getDependencyCount())
                    throw new DescriptorValidationException(this, "Invalid public dependency index.");
                String name = proto.getDependency(index);
                FileDescriptor file = (FileDescriptor)nameToFileMap.get(name);
                if(file == null)
                {
                    if(!allowUnknownDependencies)
                        throw new DescriptorValidationException(this, (new StringBuilder()).append("Invalid public dependency: ").append(name).toString());
                } else
                {
                    publicDependencies.add(file);
                }
            }

            this.publicDependencies = new FileDescriptor[publicDependencies.size()];
            publicDependencies.toArray(this.publicDependencies);
            pool.addPackage(getPackage(), this);
            messageTypes = proto.getMessageTypeCount() <= 0 ? Descriptors.EMPTY_DESCRIPTORS : new Descriptor[proto.getMessageTypeCount()];
            for(int i = 0; i < proto.getMessageTypeCount(); i++)
                messageTypes[i] = new Descriptor(proto.getMessageType(i), this, null, i);

            enumTypes = proto.getEnumTypeCount() <= 0 ? Descriptors.EMPTY_ENUM_DESCRIPTORS : new EnumDescriptor[proto.getEnumTypeCount()];
            for(int i = 0; i < proto.getEnumTypeCount(); i++)
                enumTypes[i] = new EnumDescriptor(proto.getEnumType(i), this, null, i);

            services = proto.getServiceCount() <= 0 ? Descriptors.EMPTY_SERVICE_DESCRIPTORS : new ServiceDescriptor[proto.getServiceCount()];
            for(int i = 0; i < proto.getServiceCount(); i++)
                services[i] = new ServiceDescriptor(proto.getService(i), this, i);

            extensions = proto.getExtensionCount() <= 0 ? Descriptors.EMPTY_FIELD_DESCRIPTORS : new FieldDescriptor[proto.getExtensionCount()];
            for(int i = 0; i < proto.getExtensionCount(); i++)
                extensions[i] = new FieldDescriptor(proto.getExtension(i), this, null, i, true);

        }

        FileDescriptor(String packageName, Descriptor message)
            throws DescriptorValidationException
        {
            pool = new DescriptorPool(new FileDescriptor[0], true);
            proto = DescriptorProtos.FileDescriptorProto.newBuilder().setName((new StringBuilder()).append(message.getFullName()).append(".placeholder.proto").toString()).setPackage(packageName).addMessageType(message.toProto()).build();
            dependencies = new FileDescriptor[0];
            publicDependencies = new FileDescriptor[0];
            messageTypes = (new Descriptor[] {
                message
            });
            enumTypes = Descriptors.EMPTY_ENUM_DESCRIPTORS;
            services = Descriptors.EMPTY_SERVICE_DESCRIPTORS;
            extensions = Descriptors.EMPTY_FIELD_DESCRIPTORS;
            pool.addPackage(packageName, this);
            pool.addSymbol(message);
        }
    }


    public Descriptors()
    {
    }

    private static String computeFullName(FileDescriptor file, Descriptor parent, String name)
    {
        if(parent != null)
            return (new StringBuilder()).append(parent.getFullName()).append('.').append(name).toString();
        String packageName = file.getPackage();
        if(!packageName.isEmpty())
            return (new StringBuilder()).append(packageName).append('.').append(name).toString();
        else
            return name;
    }

    private static Object binarySearch(Object array[], int size, NumberGetter getter, int number)
    {
        int left = 0;
        for(int right = size - 1; left <= right;)
        {
            int mid = (left + right) / 2;
            Object midValue = array[mid];
            int midValueNumber = getter.getNumber(midValue);
            if(number < midValueNumber)
                right = mid - 1;
            else
            if(number > midValueNumber)
                left = mid + 1;
            else
                return midValue;
        }

        return null;
    }

    private static final Logger logger = Logger.getLogger(com/google/protobuf/Descriptors.getName());
    private static final int EMPTY_INT_ARRAY[] = new int[0];
    private static final Descriptor EMPTY_DESCRIPTORS[] = new Descriptor[0];
    private static final FieldDescriptor EMPTY_FIELD_DESCRIPTORS[] = new FieldDescriptor[0];
    private static final EnumDescriptor EMPTY_ENUM_DESCRIPTORS[] = new EnumDescriptor[0];
    private static final ServiceDescriptor EMPTY_SERVICE_DESCRIPTORS[] = new ServiceDescriptor[0];
    private static final OneofDescriptor EMPTY_ONEOF_DESCRIPTORS[] = new OneofDescriptor[0];










}
