// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CachedFields.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.util.*;
import com.esotericsoftware.minlog.Log;
import com.esotericsoftware.reflectasm.FieldAccess;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.security.AccessControlException;
import java.util.*;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            ReflectField, UnsafeField, AsmField, CollectionSerializer, 
//            MapSerializer, FieldSerializer

class CachedFields
    implements Comparator
{

    public CachedFields(FieldSerializer serializer)
    {
        fields = new FieldSerializer.CachedField[0];
        copyFields = new FieldSerializer.CachedField[0];
        this.serializer = serializer;
    }

    public void rebuild()
    {
        if(serializer.type.isInterface())
        {
            fields = emptyCachedFields;
            copyFields = emptyCachedFields;
            serializer.initializeCachedFields();
            return;
        }
        ArrayList newFields = new ArrayList();
        ArrayList newCopyFields = new ArrayList();
        boolean asm = !Util.unsafe && !Util.isAndroid && Modifier.isPublic(serializer.type.getModifiers());
        for(Class nextClass = serializer.type; nextClass != java/lang/Object; nextClass = nextClass.getSuperclass())
        {
            Field afield[] = nextClass.getDeclaredFields();
            int i = afield.length;
            for(int j = 0; j < i; j++)
            {
                Field field = afield[j];
                addField(field, asm, newFields, newCopyFields);
            }

        }

        if(fields.length != newFields.size())
            fields = new FieldSerializer.CachedField[newFields.size()];
        newFields.toArray(fields);
        Arrays.sort(fields, this);
        if(copyFields.length != newCopyFields.size())
            copyFields = new FieldSerializer.CachedField[newCopyFields.size()];
        newCopyFields.toArray(copyFields);
        Arrays.sort(copyFields, this);
        serializer.initializeCachedFields();
    }

    private void addField(Field field, boolean asm, ArrayList fields, ArrayList copyFields)
    {
        FieldSerializer.FieldSerializerConfig config;
        boolean isTransient;
        Class declaringClass;
        com.esotericsoftware.kryo.util.Generics.GenericType genericType;
        Class fieldClass;
        int accessIndex;
        int modifiers = field.getModifiers();
        if(Modifier.isStatic(modifiers))
            return;
        config = serializer.config;
        if(field.isSynthetic() && config.ignoreSyntheticFields)
            return;
        if(!field.isAccessible())
        {
            if(!config.setFieldsAsAccessible)
                return;
            try
            {
                field.setAccessible(true);
            }
            catch(AccessControlException ex)
            {
                if(Log.DEBUG)
                    Log.debug("kryo", (new StringBuilder()).append("Unable to set field as accessible: ").append(field).toString());
                return;
            }
        }
        FieldSerializer.Optional optional = (FieldSerializer.Optional)field.getAnnotation(com/esotericsoftware/kryo/serializers/FieldSerializer$Optional);
        if(optional != null && !serializer.kryo.getContext().containsKey(optional.value()))
            return;
        if(removedFields.contains(field))
            return;
        isTransient = Modifier.isTransient(modifiers);
        if(isTransient && !config.serializeTransient && !config.copyTransient)
            return;
        declaringClass = field.getDeclaringClass();
        genericType = new com.esotericsoftware.kryo.util.Generics.GenericType(declaringClass, serializer.type, field.getGenericType());
        fieldClass = (genericType.getType() instanceof Class) ? (Class)genericType.getType() : field.getType();
        accessIndex = -1;
        if(!asm || Modifier.isFinal(modifiers) || !Modifier.isPublic(modifiers) || !Modifier.isPublic(fieldClass.getModifiers()))
            break MISSING_BLOCK_LABEL_322;
        try
        {
            if(access == null)
                access = FieldAccess.get(serializer.type);
            accessIndex = ((FieldAccess)access).getIndex(field);
        }
        catch(Throwable ex)
        {
            if(Log.DEBUG)
                Log.debug("kryo", "Unable to use ReflectASM.", ex);
        }
        FieldSerializer.CachedField cachedField;
        if(Util.unsafe)
            cachedField = newUnsafeField(field, fieldClass, genericType);
        else
        if(accessIndex != -1)
        {
            cachedField = newAsmField(field, fieldClass, genericType);
            cachedField.access = (FieldAccess)access;
            cachedField.accessIndex = accessIndex;
        } else
        {
            cachedField = newReflectField(field, fieldClass, genericType);
        }
        cachedField.varEncoding = config.varEncoding;
        if(config.extendedFieldNames)
            cachedField.name = (new StringBuilder()).append(declaringClass.getSimpleName()).append(".").append(field.getName()).toString();
        else
            cachedField.name = field.getName();
        if(cachedField instanceof ReflectField)
        {
            cachedField.canBeNull = config.fieldsCanBeNull && !field.isAnnotationPresent(com/esotericsoftware/kryo/serializers/FieldSerializer$NotNull);
            if(serializer.kryo.isFinal(fieldClass) || config.fixedFieldTypes)
                cachedField.valueClass = fieldClass;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Cached ").append(fieldClass.getSimpleName()).append(" field: ").append(field.getName()).append(" (").append(Util.className(declaringClass)).append(")").toString());
        } else
        {
            cachedField.canBeNull = fieldClass == java/lang/String && config.fieldsCanBeNull;
            cachedField.valueClass = fieldClass;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Cached ").append(fieldClass.getSimpleName()).append(" field: ").append(field.getName()).append(" (").append(Util.className(declaringClass)).append(")").toString());
        }
        applyAnnotations(cachedField);
        if(isTransient)
        {
            if(config.serializeTransient)
                fields.add(cachedField);
            if(config.copyTransient)
                copyFields.add(cachedField);
        } else
        {
            fields.add(cachedField);
            copyFields.add(cachedField);
        }
        return;
    }

    private FieldSerializer.CachedField newUnsafeField(Field field, Class fieldClass, com.esotericsoftware.kryo.util.Generics.GenericType genericType)
    {
        if(fieldClass.isPrimitive())
        {
            if(fieldClass == Integer.TYPE)
                return new UnsafeField.IntUnsafeField(field);
            if(fieldClass == Float.TYPE)
                return new UnsafeField.FloatUnsafeField(field);
            if(fieldClass == Boolean.TYPE)
                return new UnsafeField.BooleanUnsafeField(field);
            if(fieldClass == Long.TYPE)
                return new UnsafeField.LongUnsafeField(field);
            if(fieldClass == Double.TYPE)
                return new UnsafeField.DoubleUnsafeField(field);
            if(fieldClass == Short.TYPE)
                return new UnsafeField.ShortUnsafeField(field);
            if(fieldClass == Character.TYPE)
                return new UnsafeField.CharUnsafeField(field);
            if(fieldClass == Byte.TYPE)
                return new UnsafeField.ByteUnsafeField(field);
        }
        if(fieldClass == java/lang/String && (!serializer.kryo.getReferences() || !serializer.kryo.getReferenceResolver().useReferences(java/lang/String)))
            return new UnsafeField.StringUnsafeField(field);
        else
            return new UnsafeField(field, serializer, genericType);
    }

    private FieldSerializer.CachedField newAsmField(Field field, Class fieldClass, com.esotericsoftware.kryo.util.Generics.GenericType genericType)
    {
        if(fieldClass.isPrimitive())
        {
            if(fieldClass == Integer.TYPE)
                return new AsmField.IntAsmField(field);
            if(fieldClass == Float.TYPE)
                return new AsmField.FloatAsmField(field);
            if(fieldClass == Boolean.TYPE)
                return new AsmField.BooleanAsmField(field);
            if(fieldClass == Long.TYPE)
                return new AsmField.LongAsmField(field);
            if(fieldClass == Double.TYPE)
                return new AsmField.DoubleAsmField(field);
            if(fieldClass == Short.TYPE)
                return new AsmField.ShortAsmField(field);
            if(fieldClass == Character.TYPE)
                return new AsmField.CharAsmField(field);
            if(fieldClass == Byte.TYPE)
                return new AsmField.ByteAsmField(field);
        }
        if(fieldClass == java/lang/String && (!serializer.kryo.getReferences() || !serializer.kryo.getReferenceResolver().useReferences(java/lang/String)))
            return new AsmField.StringAsmField(field);
        else
            return new AsmField(field, serializer, genericType);
    }

    private FieldSerializer.CachedField newReflectField(Field field, Class fieldClass, com.esotericsoftware.kryo.util.Generics.GenericType genericType)
    {
        if(fieldClass.isPrimitive())
        {
            if(fieldClass == Integer.TYPE)
                return new ReflectField.IntReflectField(field);
            if(fieldClass == Float.TYPE)
                return new ReflectField.FloatReflectField(field);
            if(fieldClass == Boolean.TYPE)
                return new ReflectField.BooleanReflectField(field);
            if(fieldClass == Long.TYPE)
                return new ReflectField.LongReflectField(field);
            if(fieldClass == Double.TYPE)
                return new ReflectField.DoubleReflectField(field);
            if(fieldClass == Short.TYPE)
                return new ReflectField.ShortReflectField(field);
            if(fieldClass == Character.TYPE)
                return new ReflectField.CharReflectField(field);
            if(fieldClass == Byte.TYPE)
                return new ReflectField.ByteReflectField(field);
        }
        return new ReflectField(field, serializer, genericType);
    }

    public int compare(FieldSerializer.CachedField o1, FieldSerializer.CachedField o2)
    {
        return o1.name.compareTo(o2.name);
    }

    public void removeField(String fieldName)
    {
        boolean found = false;
        int i = 0;
        do
        {
            if(i >= fields.length)
                break;
            FieldSerializer.CachedField cachedField = fields[i];
            if(cachedField.name.equals(fieldName))
            {
                FieldSerializer.CachedField newFields[] = new FieldSerializer.CachedField[fields.length - 1];
                System.arraycopy(fields, 0, newFields, 0, i);
                System.arraycopy(fields, i + 1, newFields, i, newFields.length - i);
                fields = newFields;
                removedFields.add(cachedField.field);
                found = true;
                break;
            }
            i++;
        } while(true);
        i = 0;
        do
        {
            if(i >= copyFields.length)
                break;
            FieldSerializer.CachedField cachedField = copyFields[i];
            if(cachedField.name.equals(fieldName))
            {
                FieldSerializer.CachedField newFields[] = new FieldSerializer.CachedField[copyFields.length - 1];
                System.arraycopy(copyFields, 0, newFields, 0, i);
                System.arraycopy(copyFields, i + 1, newFields, i, newFields.length - i);
                copyFields = newFields;
                removedFields.add(cachedField.field);
                found = true;
                break;
            }
            i++;
        } while(true);
        if(!found)
            throw new IllegalArgumentException((new StringBuilder()).append("Field \"").append(fieldName).append("\" not found on class: ").append(serializer.type.getName()).toString());
        else
            return;
    }

    public void removeField(FieldSerializer.CachedField removeField)
    {
        boolean found = false;
        int i = 0;
        do
        {
            if(i >= fields.length)
                break;
            FieldSerializer.CachedField cachedField = fields[i];
            if(cachedField == removeField)
            {
                FieldSerializer.CachedField newFields[] = new FieldSerializer.CachedField[fields.length - 1];
                System.arraycopy(fields, 0, newFields, 0, i);
                System.arraycopy(fields, i + 1, newFields, i, newFields.length - i);
                fields = newFields;
                removedFields.add(cachedField.field);
                found = true;
                break;
            }
            i++;
        } while(true);
        i = 0;
        do
        {
            if(i >= copyFields.length)
                break;
            FieldSerializer.CachedField cachedField = copyFields[i];
            if(cachedField == removeField)
            {
                FieldSerializer.CachedField newFields[] = new FieldSerializer.CachedField[copyFields.length - 1];
                System.arraycopy(copyFields, 0, newFields, 0, i);
                System.arraycopy(copyFields, i + 1, newFields, i, newFields.length - i);
                copyFields = newFields;
                removedFields.add(cachedField.field);
                found = true;
                break;
            }
            i++;
        } while(true);
        if(!found)
            throw new IllegalArgumentException((new StringBuilder()).append("Field \"").append(removeField).append("\" not found on class: ").append(serializer.type.getName()).toString());
        else
            return;
    }

    private void applyAnnotations(FieldSerializer.CachedField cachedField)
    {
        Field field = cachedField.field;
        if(field.isAnnotationPresent(com/esotericsoftware/kryo/serializers/FieldSerializer$Bind))
        {
            if(cachedField.serializer != null)
                throw new KryoException((new StringBuilder()).append("@Bind applied to a field that already has a serializer: ").append(cachedField.field.getDeclaringClass().getName()).append(".").append(cachedField.field.getName()).toString());
            FieldSerializer.Bind annotation = (FieldSerializer.Bind)field.getAnnotation(com/esotericsoftware/kryo/serializers/FieldSerializer$Bind);
            Class valueClass = annotation.valueClass();
            if(valueClass == java/lang/Object)
                valueClass = null;
            if(valueClass != null)
                cachedField.setValueClass(valueClass);
            Serializer serializer = newSerializer(valueClass, annotation.serializer(), annotation.serializerFactory());
            if(serializer != null)
                cachedField.setSerializer(serializer);
            cachedField.setCanBeNull(annotation.canBeNull());
            cachedField.setVariableLengthEncoding(annotation.variableLengthEncoding());
            cachedField.setOptimizePositive(annotation.optimizePositive());
        }
        if(field.isAnnotationPresent(com/esotericsoftware/kryo/serializers/CollectionSerializer$BindCollection))
        {
            if(cachedField.serializer != null)
                throw new KryoException((new StringBuilder()).append("@BindCollection applied to a field that already has a serializer: ").append(cachedField.field.getDeclaringClass().getName()).append(".").append(cachedField.field.getName()).toString());
            if(!java/util/Collection.isAssignableFrom(field.getType()))
                throw new KryoException((new StringBuilder()).append("@BindCollection can only be used with a field implementing Collection: ").append(Util.className(field.getType())).toString());
            CollectionSerializer.BindCollection annotation = (CollectionSerializer.BindCollection)field.getAnnotation(com/esotericsoftware/kryo/serializers/CollectionSerializer$BindCollection);
            Class elementClass = annotation.elementClass();
            if(elementClass == java/lang/Object)
                elementClass = null;
            Serializer elementSerializer = newSerializer(elementClass, annotation.elementSerializer(), annotation.elementSerializerFactory());
            CollectionSerializer serializer = new CollectionSerializer();
            serializer.setElementsCanBeNull(annotation.elementsCanBeNull());
            if(elementClass != null)
                serializer.setElementClass(elementClass);
            if(elementSerializer != null)
                serializer.setElementSerializer(elementSerializer);
            cachedField.setSerializer(serializer);
        }
        if(field.isAnnotationPresent(com/esotericsoftware/kryo/serializers/MapSerializer$BindMap))
        {
            if(cachedField.serializer != null)
                throw new KryoException((new StringBuilder()).append("@BindMap applied to a field that already has a serializer: ").append(cachedField.field.getDeclaringClass().getName()).append(".").append(cachedField.field.getName()).toString());
            if(!java/util/Map.isAssignableFrom(field.getType()))
                throw new KryoException((new StringBuilder()).append("@BindMap can only be used with a field implementing Map: ").append(Util.className(field.getType())).toString());
            MapSerializer.BindMap annotation = (MapSerializer.BindMap)field.getAnnotation(com/esotericsoftware/kryo/serializers/MapSerializer$BindMap);
            Class valueClass = annotation.valueClass();
            if(valueClass == java/lang/Object)
                valueClass = null;
            Serializer valueSerializer = newSerializer(valueClass, annotation.valueSerializer(), annotation.valueSerializerFactory());
            Class keyClass = annotation.keyClass();
            if(keyClass == java/lang/Object)
                keyClass = null;
            Serializer keySerializer = newSerializer(keyClass, annotation.keySerializer(), annotation.keySerializerFactory());
            MapSerializer serializer = new MapSerializer();
            serializer.setKeysCanBeNull(annotation.keysCanBeNull());
            serializer.setValuesCanBeNull(annotation.valuesCanBeNull());
            if(keyClass != null)
                serializer.setKeyClass(keyClass);
            if(keySerializer != null)
                serializer.setKeySerializer(keySerializer);
            if(valueClass != null)
                serializer.setValueClass(valueClass);
            if(valueSerializer != null)
                serializer.setValueSerializer(valueSerializer);
            cachedField.setSerializer(serializer);
        }
    }

    private Serializer newSerializer(Class valueClass, Class serializerClass, Class factoryClass)
    {
        if(serializerClass == com/esotericsoftware/kryo/Serializer)
            serializerClass = null;
        if(factoryClass == com/esotericsoftware/kryo/SerializerFactory)
            factoryClass = null;
        if(factoryClass == null && serializerClass != null)
            factoryClass = com/esotericsoftware/kryo/SerializerFactory$ReflectionSerializerFactory;
        if(factoryClass == null)
            return null;
        else
            return Util.newFactory(factoryClass, serializerClass).newSerializer(serializer.kryo, valueClass);
    }

    public volatile int compare(Object obj, Object obj1)
    {
        return compare((FieldSerializer.CachedField)obj, (FieldSerializer.CachedField)obj1);
    }

    static final FieldSerializer.CachedField emptyCachedFields[] = new FieldSerializer.CachedField[0];
    private final FieldSerializer serializer;
    FieldSerializer.CachedField fields[];
    FieldSerializer.CachedField copyFields[];
    private final ArrayList removedFields = new ArrayList();
    private Object access;

}
