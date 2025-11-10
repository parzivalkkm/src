// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GsonBuilder.java

package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.SqlTypesSupport;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.util.*;

// Referenced classes of package com.google.gson:
//            Gson, JsonSerializer, JsonDeserializer, InstanceCreator, 
//            TypeAdapter, TypeAdapterFactory, LongSerializationPolicy, FieldNamingPolicy, 
//            ToNumberPolicy, FieldNamingStrategy, ToNumberStrategy, ExclusionStrategy

public final class GsonBuilder
{

    public GsonBuilder()
    {
        excluder = Excluder.DEFAULT;
        longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        fieldNamingPolicy = FieldNamingPolicy.IDENTITY;
        instanceCreators = new HashMap();
        factories = new ArrayList();
        hierarchyFactories = new ArrayList();
        serializeNulls = false;
        dateStyle = 2;
        timeStyle = 2;
        complexMapKeySerialization = false;
        serializeSpecialFloatingPointValues = false;
        escapeHtmlChars = true;
        prettyPrinting = false;
        generateNonExecutableJson = false;
        lenient = false;
        objectToNumberStrategy = ToNumberPolicy.DOUBLE;
        numberToNumberStrategy = ToNumberPolicy.LAZILY_PARSED_NUMBER;
    }

    GsonBuilder(Gson gson)
    {
        excluder = Excluder.DEFAULT;
        longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        fieldNamingPolicy = FieldNamingPolicy.IDENTITY;
        instanceCreators = new HashMap();
        factories = new ArrayList();
        hierarchyFactories = new ArrayList();
        serializeNulls = false;
        dateStyle = 2;
        timeStyle = 2;
        complexMapKeySerialization = false;
        serializeSpecialFloatingPointValues = false;
        escapeHtmlChars = true;
        prettyPrinting = false;
        generateNonExecutableJson = false;
        lenient = false;
        objectToNumberStrategy = ToNumberPolicy.DOUBLE;
        numberToNumberStrategy = ToNumberPolicy.LAZILY_PARSED_NUMBER;
        excluder = gson.excluder;
        fieldNamingPolicy = gson.fieldNamingStrategy;
        instanceCreators.putAll(gson.instanceCreators);
        serializeNulls = gson.serializeNulls;
        complexMapKeySerialization = gson.complexMapKeySerialization;
        generateNonExecutableJson = gson.generateNonExecutableJson;
        escapeHtmlChars = gson.htmlSafe;
        prettyPrinting = gson.prettyPrinting;
        lenient = gson.lenient;
        serializeSpecialFloatingPointValues = gson.serializeSpecialFloatingPointValues;
        longSerializationPolicy = gson.longSerializationPolicy;
        datePattern = gson.datePattern;
        dateStyle = gson.dateStyle;
        timeStyle = gson.timeStyle;
        factories.addAll(gson.builderFactories);
        hierarchyFactories.addAll(gson.builderHierarchyFactories);
        objectToNumberStrategy = gson.objectToNumberStrategy;
        numberToNumberStrategy = gson.numberToNumberStrategy;
    }

    public GsonBuilder setVersion(double ignoreVersionsAfter)
    {
        excluder = excluder.withVersion(ignoreVersionsAfter);
        return this;
    }

    public transient GsonBuilder excludeFieldsWithModifiers(int modifiers[])
    {
        excluder = excluder.withModifiers(modifiers);
        return this;
    }

    public GsonBuilder generateNonExecutableJson()
    {
        generateNonExecutableJson = true;
        return this;
    }

    public GsonBuilder excludeFieldsWithoutExposeAnnotation()
    {
        excluder = excluder.excludeFieldsWithoutExposeAnnotation();
        return this;
    }

    public GsonBuilder serializeNulls()
    {
        serializeNulls = true;
        return this;
    }

    public GsonBuilder enableComplexMapKeySerialization()
    {
        complexMapKeySerialization = true;
        return this;
    }

    public GsonBuilder disableInnerClassSerialization()
    {
        excluder = excluder.disableInnerClassSerialization();
        return this;
    }

    public GsonBuilder setLongSerializationPolicy(LongSerializationPolicy serializationPolicy)
    {
        longSerializationPolicy = serializationPolicy;
        return this;
    }

    public GsonBuilder setFieldNamingPolicy(FieldNamingPolicy namingConvention)
    {
        fieldNamingPolicy = namingConvention;
        return this;
    }

    public GsonBuilder setFieldNamingStrategy(FieldNamingStrategy fieldNamingStrategy)
    {
        fieldNamingPolicy = fieldNamingStrategy;
        return this;
    }

    public GsonBuilder setObjectToNumberStrategy(ToNumberStrategy objectToNumberStrategy)
    {
        this.objectToNumberStrategy = objectToNumberStrategy;
        return this;
    }

    public GsonBuilder setNumberToNumberStrategy(ToNumberStrategy numberToNumberStrategy)
    {
        this.numberToNumberStrategy = numberToNumberStrategy;
        return this;
    }

    public transient GsonBuilder setExclusionStrategies(ExclusionStrategy strategies[])
    {
        ExclusionStrategy aexclusionstrategy[] = strategies;
        int i = aexclusionstrategy.length;
        for(int j = 0; j < i; j++)
        {
            ExclusionStrategy strategy = aexclusionstrategy[j];
            excluder = excluder.withExclusionStrategy(strategy, true, true);
        }

        return this;
    }

    public GsonBuilder addSerializationExclusionStrategy(ExclusionStrategy strategy)
    {
        excluder = excluder.withExclusionStrategy(strategy, true, false);
        return this;
    }

    public GsonBuilder addDeserializationExclusionStrategy(ExclusionStrategy strategy)
    {
        excluder = excluder.withExclusionStrategy(strategy, false, true);
        return this;
    }

    public GsonBuilder setPrettyPrinting()
    {
        prettyPrinting = true;
        return this;
    }

    public GsonBuilder setLenient()
    {
        lenient = true;
        return this;
    }

    public GsonBuilder disableHtmlEscaping()
    {
        escapeHtmlChars = false;
        return this;
    }

    public GsonBuilder setDateFormat(String pattern)
    {
        datePattern = pattern;
        return this;
    }

    public GsonBuilder setDateFormat(int style)
    {
        dateStyle = style;
        datePattern = null;
        return this;
    }

    public GsonBuilder setDateFormat(int dateStyle, int timeStyle)
    {
        this.dateStyle = dateStyle;
        this.timeStyle = timeStyle;
        datePattern = null;
        return this;
    }

    public GsonBuilder registerTypeAdapter(Type type, Object typeAdapter)
    {
        com.google.gson.internal..Gson.Preconditions.checkArgument((typeAdapter instanceof JsonSerializer) || (typeAdapter instanceof JsonDeserializer) || (typeAdapter instanceof InstanceCreator) || (typeAdapter instanceof TypeAdapter));
        if(typeAdapter instanceof InstanceCreator)
            instanceCreators.put(type, (InstanceCreator)typeAdapter);
        if((typeAdapter instanceof JsonSerializer) || (typeAdapter instanceof JsonDeserializer))
        {
            TypeToken typeToken = TypeToken.get(type);
            factories.add(TreeTypeAdapter.newFactoryWithMatchRawType(typeToken, typeAdapter));
        }
        if(typeAdapter instanceof TypeAdapter)
            factories.add(TypeAdapters.newFactory(TypeToken.get(type), (TypeAdapter)typeAdapter));
        return this;
    }

    public GsonBuilder registerTypeAdapterFactory(TypeAdapterFactory factory)
    {
        factories.add(factory);
        return this;
    }

    public GsonBuilder registerTypeHierarchyAdapter(Class baseType, Object typeAdapter)
    {
        com.google.gson.internal..Gson.Preconditions.checkArgument((typeAdapter instanceof JsonSerializer) || (typeAdapter instanceof JsonDeserializer) || (typeAdapter instanceof TypeAdapter));
        if((typeAdapter instanceof JsonDeserializer) || (typeAdapter instanceof JsonSerializer))
            hierarchyFactories.add(TreeTypeAdapter.newTypeHierarchyFactory(baseType, typeAdapter));
        if(typeAdapter instanceof TypeAdapter)
            factories.add(TypeAdapters.newTypeHierarchyFactory(baseType, (TypeAdapter)typeAdapter));
        return this;
    }

    public GsonBuilder serializeSpecialFloatingPointValues()
    {
        serializeSpecialFloatingPointValues = true;
        return this;
    }

    public Gson create()
    {
        List factories = new ArrayList(this.factories.size() + this.hierarchyFactories.size() + 3);
        factories.addAll(this.factories);
        Collections.reverse(factories);
        List hierarchyFactories = new ArrayList(this.hierarchyFactories);
        Collections.reverse(hierarchyFactories);
        factories.addAll(hierarchyFactories);
        addTypeAdaptersForDate(datePattern, dateStyle, timeStyle, factories);
        return new Gson(excluder, fieldNamingPolicy, instanceCreators, serializeNulls, complexMapKeySerialization, generateNonExecutableJson, escapeHtmlChars, prettyPrinting, lenient, serializeSpecialFloatingPointValues, longSerializationPolicy, datePattern, dateStyle, timeStyle, this.factories, this.hierarchyFactories, factories, objectToNumberStrategy, numberToNumberStrategy);
    }

    private void addTypeAdaptersForDate(String datePattern, int dateStyle, int timeStyle, List factories)
    {
        boolean sqlTypesSupported = SqlTypesSupport.SUPPORTS_SQL_TYPES;
        TypeAdapterFactory sqlTimestampAdapterFactory = null;
        TypeAdapterFactory sqlDateAdapterFactory = null;
        TypeAdapterFactory dateAdapterFactory;
        if(datePattern != null && !datePattern.trim().isEmpty())
        {
            dateAdapterFactory = com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.DATE.createAdapterFactory(datePattern);
            if(sqlTypesSupported)
            {
                sqlTimestampAdapterFactory = SqlTypesSupport.TIMESTAMP_DATE_TYPE.createAdapterFactory(datePattern);
                sqlDateAdapterFactory = SqlTypesSupport.DATE_DATE_TYPE.createAdapterFactory(datePattern);
            }
        } else
        if(dateStyle != 2 && timeStyle != 2)
        {
            dateAdapterFactory = com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.DATE.createAdapterFactory(dateStyle, timeStyle);
            if(sqlTypesSupported)
            {
                sqlTimestampAdapterFactory = SqlTypesSupport.TIMESTAMP_DATE_TYPE.createAdapterFactory(dateStyle, timeStyle);
                sqlDateAdapterFactory = SqlTypesSupport.DATE_DATE_TYPE.createAdapterFactory(dateStyle, timeStyle);
            }
        } else
        {
            return;
        }
        factories.add(dateAdapterFactory);
        if(sqlTypesSupported)
        {
            factories.add(sqlTimestampAdapterFactory);
            factories.add(sqlDateAdapterFactory);
        }
    }

    private Excluder excluder;
    private LongSerializationPolicy longSerializationPolicy;
    private FieldNamingStrategy fieldNamingPolicy;
    private final Map instanceCreators;
    private final List factories;
    private final List hierarchyFactories;
    private boolean serializeNulls;
    private String datePattern;
    private int dateStyle;
    private int timeStyle;
    private boolean complexMapKeySerialization;
    private boolean serializeSpecialFloatingPointValues;
    private boolean escapeHtmlChars;
    private boolean prettyPrinting;
    private boolean generateNonExecutableJson;
    private boolean lenient;
    private ToNumberStrategy objectToNumberStrategy;
    private ToNumberStrategy numberToNumberStrategy;
}
