// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultSerializers.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.KryoSerializable;
import com.esotericsoftware.kryo.Registration;
import com.esotericsoftware.kryo.Serializer;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.Util;
import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Currency;
import java.util.Date;
import java.util.EnumSet;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListMap;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            CollectionSerializer, ImmutableSerializer, MapSerializer

public class DefaultSerializers
{
    public static class BitSetSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, BitSet set)
        {
            long values[] = set.toLongArray();
            output.writeVarInt(values.length, true);
            output.writeLongs(values, 0, values.length);
        }

        public BitSet read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            long values[] = input.readLongs(length);
            BitSet set = BitSet.valueOf(values);
            return set;
        }

        public BitSet copy(Kryo kryo, BitSet original)
        {
            return BitSet.valueOf(original.toLongArray());
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (BitSet)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (BitSet)obj);
        }

        public BitSetSerializer()
        {
        }
    }

    public static class ArraysAsListSerializer extends CollectionSerializer
    {

        protected List create(Kryo kryo, Input input, Class type, int size)
        {
            return new ArrayList(size);
        }

        public List read(Kryo kryo, Input input, Class type)
        {
            List list = (List)super.read(kryo, input, type);
            if(list == null)
                return null;
            else
                return Arrays.asList(list.toArray());
        }

        public List copy(Kryo kryo, List original)
        {
            Object copyArr[] = new Object[original.size()];
            List copy = Arrays.asList(copyArr);
            kryo.reference(copy);
            for(int i = 0; i < original.size(); i++)
                copyArr[i] = kryo.copy(original.get(i));

            return copy;
        }

        public volatile Collection copy(Kryo kryo, Collection collection)
        {
            return copy(kryo, (List)collection);
        }

        public volatile Collection read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        protected volatile Collection create(Kryo kryo, Input input, Class class1, int i)
        {
            return create(kryo, input, class1, i);
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (List)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public ArraysAsListSerializer()
        {
        }
    }

    public static class URLSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, URL object)
        {
            output.writeString(object.toExternalForm());
        }

        public URL read(Kryo kryo, Input input, Class type)
        {
            try
            {
                return new URL(input.readString());
            }
            catch(MalformedURLException ex)
            {
                throw new KryoException(ex);
            }
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (URL)obj);
        }

        public URLSerializer()
        {
        }
    }

    public static class CharsetSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Charset object)
        {
            output.writeString(object.name());
        }

        public Charset read(Kryo kryo, Input input, Class type)
        {
            return Charset.forName(input.readString());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Charset)obj);
        }

        public CharsetSerializer()
        {
        }
    }

    public static class LocaleSerializer extends ImmutableSerializer
    {

        protected Locale create(String language, String country, String variant)
        {
            Locale defaultLocale = Locale.getDefault();
            if(isSameLocale(defaultLocale, language, country, variant))
                return defaultLocale;
            if(defaultLocale != Locale.US && isSameLocale(Locale.US, language, country, variant))
                return Locale.US;
            if(isSameLocale(Locale.ENGLISH, language, country, variant))
                return Locale.ENGLISH;
            if(isSameLocale(Locale.GERMAN, language, country, variant))
                return Locale.GERMAN;
            if(isSameLocale(SPANISH, language, country, variant))
                return SPANISH;
            if(isSameLocale(Locale.FRENCH, language, country, variant))
                return Locale.FRENCH;
            if(isSameLocale(Locale.ITALIAN, language, country, variant))
                return Locale.ITALIAN;
            if(isSameLocale(Locale.JAPANESE, language, country, variant))
                return Locale.JAPANESE;
            if(isSameLocale(Locale.KOREAN, language, country, variant))
                return Locale.KOREAN;
            if(isSameLocale(Locale.SIMPLIFIED_CHINESE, language, country, variant))
                return Locale.SIMPLIFIED_CHINESE;
            if(isSameLocale(Locale.CHINESE, language, country, variant))
                return Locale.CHINESE;
            if(isSameLocale(Locale.TRADITIONAL_CHINESE, language, country, variant))
                return Locale.TRADITIONAL_CHINESE;
            if(isSameLocale(Locale.UK, language, country, variant))
                return Locale.UK;
            if(isSameLocale(Locale.GERMANY, language, country, variant))
                return Locale.GERMANY;
            if(isSameLocale(SPAIN, language, country, variant))
                return SPAIN;
            if(isSameLocale(Locale.FRANCE, language, country, variant))
                return Locale.FRANCE;
            if(isSameLocale(Locale.ITALY, language, country, variant))
                return Locale.ITALY;
            if(isSameLocale(Locale.JAPAN, language, country, variant))
                return Locale.JAPAN;
            if(isSameLocale(Locale.KOREA, language, country, variant))
                return Locale.KOREA;
            if(isSameLocale(Locale.CANADA, language, country, variant))
                return Locale.CANADA;
            if(isSameLocale(Locale.CANADA_FRENCH, language, country, variant))
                return Locale.CANADA_FRENCH;
            else
                return new Locale(language, country, variant);
        }

        public void write(Kryo kryo, Output output, Locale l)
        {
            output.writeAscii(l.getLanguage());
            output.writeAscii(l.getCountry());
            output.writeString(l.getVariant());
        }

        public Locale read(Kryo kryo, Input input, Class type)
        {
            String language = input.readString();
            String country = input.readString();
            String variant = input.readString();
            return create(language, country, variant);
        }

        protected static boolean isSameLocale(Locale locale, String language, String country, String variant)
        {
            return locale.getLanguage().equals(language) && locale.getCountry().equals(country) && locale.getVariant().equals(variant);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Locale)obj);
        }

        public static final Locale SPANISH = new Locale("es", "", "");
        public static final Locale SPAIN = new Locale("es", "ES", "");


        public LocaleSerializer()
        {
        }
    }

    public static class PriorityQueueSerializer extends CollectionSerializer
    {

        protected void writeHeader(Kryo kryo, Output output, PriorityQueue queue)
        {
            kryo.writeClassAndObject(output, queue.comparator());
        }

        protected PriorityQueue create(Kryo kryo, Input input, Class type, int size)
        {
            return createPriorityQueue(type, size, (Comparator)kryo.readClassAndObject(input));
        }

        protected PriorityQueue createCopy(Kryo kryo, PriorityQueue original)
        {
            return createPriorityQueue(original.getClass(), original.size(), original.comparator());
        }

        private PriorityQueue createPriorityQueue(Class type, int size, Comparator comparator)
        {
            int initialCapacity = Math.max(size, 1);
            if(type == java/util/PriorityQueue || type == null)
                return new PriorityQueue(initialCapacity, comparator);
            try
            {
                Constructor constructor = type.getConstructor(new Class[] {
                    Integer.TYPE, java/util/Comparator
                });
                if(!constructor.isAccessible())
                    try
                    {
                        constructor.setAccessible(true);
                    }
                    catch(SecurityException securityexception) { }
                return (PriorityQueue)constructor.newInstance(new Object[] {
                    Integer.valueOf(initialCapacity), comparator
                });
            }
            catch(Exception ex)
            {
                throw new KryoException(ex);
            }
        }

        protected volatile Collection createCopy(Kryo kryo, Collection collection)
        {
            return createCopy(kryo, (PriorityQueue)collection);
        }

        protected volatile Collection create(Kryo kryo, Input input, Class class1, int i)
        {
            return create(kryo, input, class1, i);
        }

        protected volatile void writeHeader(Kryo kryo, Output output, Collection collection)
        {
            writeHeader(kryo, output, (PriorityQueue)collection);
        }

        public PriorityQueueSerializer()
        {
        }
    }

    public static class TreeSetSerializer extends CollectionSerializer
    {

        protected void writeHeader(Kryo kryo, Output output, TreeSet treeSet)
        {
            kryo.writeClassAndObject(output, treeSet.comparator());
        }

        protected TreeSet create(Kryo kryo, Input input, Class type, int size)
        {
            return createTreeSet(type, (Comparator)kryo.readClassAndObject(input));
        }

        protected TreeSet createCopy(Kryo kryo, TreeSet original)
        {
            return createTreeSet(original.getClass(), original.comparator());
        }

        private TreeSet createTreeSet(Class type, Comparator comparator)
        {
            if(type == java/util/TreeSet || type == null)
                return new TreeSet(comparator);
            try
            {
                Constructor constructor = type.getConstructor(new Class[] {
                    java/util/Comparator
                });
                if(!constructor.isAccessible())
                    try
                    {
                        constructor.setAccessible(true);
                    }
                    catch(SecurityException securityexception) { }
                return (TreeSet)constructor.newInstance(new Object[] {
                    comparator
                });
            }
            catch(Exception ex)
            {
                throw new KryoException(ex);
            }
        }

        protected volatile Collection createCopy(Kryo kryo, Collection collection)
        {
            return createCopy(kryo, (TreeSet)collection);
        }

        protected volatile Collection create(Kryo kryo, Input input, Class class1, int i)
        {
            return create(kryo, input, class1, i);
        }

        protected volatile void writeHeader(Kryo kryo, Output output, Collection collection)
        {
            writeHeader(kryo, output, (TreeSet)collection);
        }

        public TreeSetSerializer()
        {
        }
    }

    public static class ConcurrentSkipListMapSerializer extends MapSerializer
    {

        protected void writeHeader(Kryo kryo, Output output, ConcurrentSkipListMap concurrentSkipListMap)
        {
            kryo.writeClassAndObject(output, concurrentSkipListMap.comparator());
        }

        protected ConcurrentSkipListMap create(Kryo kryo, Input input, Class type, int size)
        {
            return createConcurrentSkipListMap(type, (Comparator)kryo.readClassAndObject(input));
        }

        protected ConcurrentSkipListMap createCopy(Kryo kryo, ConcurrentSkipListMap original)
        {
            return createConcurrentSkipListMap(original.getClass(), original.comparator());
        }

        private ConcurrentSkipListMap createConcurrentSkipListMap(Class type, Comparator comparator)
        {
            if(type == java/util/concurrent/ConcurrentSkipListMap || type == null)
                return new ConcurrentSkipListMap(comparator);
            try
            {
                Constructor constructor = type.getConstructor(new Class[] {
                    java/util/Comparator
                });
                if(!constructor.isAccessible())
                    try
                    {
                        constructor.setAccessible(true);
                    }
                    catch(SecurityException securityexception) { }
                return (ConcurrentSkipListMap)constructor.newInstance(new Object[] {
                    comparator
                });
            }
            catch(Exception ex)
            {
                throw new KryoException(ex);
            }
        }

        protected volatile Map createCopy(Kryo kryo, Map map)
        {
            return createCopy(kryo, (ConcurrentSkipListMap)map);
        }

        protected volatile Map create(Kryo kryo, Input input, Class class1, int i)
        {
            return create(kryo, input, class1, i);
        }

        protected volatile void writeHeader(Kryo kryo, Output output, Map map)
        {
            writeHeader(kryo, output, (ConcurrentSkipListMap)map);
        }

        public ConcurrentSkipListMapSerializer()
        {
        }
    }

    public static class TreeMapSerializer extends MapSerializer
    {

        protected void writeHeader(Kryo kryo, Output output, TreeMap treeSet)
        {
            kryo.writeClassAndObject(output, treeSet.comparator());
        }

        protected TreeMap create(Kryo kryo, Input input, Class type, int size)
        {
            return createTreeMap(type, (Comparator)kryo.readClassAndObject(input));
        }

        protected TreeMap createCopy(Kryo kryo, TreeMap original)
        {
            return createTreeMap(original.getClass(), original.comparator());
        }

        private TreeMap createTreeMap(Class type, Comparator comparator)
        {
            if(type == java/util/TreeMap || type == null)
                return new TreeMap(comparator);
            try
            {
                Constructor constructor = type.getConstructor(new Class[] {
                    java/util/Comparator
                });
                if(!constructor.isAccessible())
                    try
                    {
                        constructor.setAccessible(true);
                    }
                    catch(SecurityException securityexception) { }
                return (TreeMap)constructor.newInstance(new Object[] {
                    comparator
                });
            }
            catch(Exception ex)
            {
                throw new KryoException(ex);
            }
        }

        protected volatile Map createCopy(Kryo kryo, Map map)
        {
            return createCopy(kryo, (TreeMap)map);
        }

        protected volatile Map create(Kryo kryo, Input input, Class class1, int i)
        {
            return create(kryo, input, class1, i);
        }

        protected volatile void writeHeader(Kryo kryo, Output output, Map map)
        {
            writeHeader(kryo, output, (TreeMap)map);
        }

        public TreeMapSerializer()
        {
        }
    }

    public static class CalendarSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, Calendar object)
        {
            timeZoneSerializer.write(kryo, output, object.getTimeZone());
            output.writeVarLong(object.getTimeInMillis(), true);
            output.writeBoolean(object.isLenient());
            output.writeInt(object.getFirstDayOfWeek(), true);
            output.writeInt(object.getMinimalDaysInFirstWeek(), true);
            if(object instanceof GregorianCalendar)
                output.writeVarLong(((GregorianCalendar)object).getGregorianChange().getTime(), false);
            else
                output.writeVarLong(0xfffff4e2f964ac00L, false);
        }

        public Calendar read(Kryo kryo, Input input, Class type)
        {
            Calendar result = Calendar.getInstance(timeZoneSerializer.read(kryo, input, java/util/TimeZone));
            result.setTimeInMillis(input.readVarLong(true));
            result.setLenient(input.readBoolean());
            result.setFirstDayOfWeek(input.readInt(true));
            result.setMinimalDaysInFirstWeek(input.readInt(true));
            long gregorianChange = input.readVarLong(false);
            if(gregorianChange != 0xfffff4e2f964ac00L && (result instanceof GregorianCalendar))
                ((GregorianCalendar)result).setGregorianChange(new Date(gregorianChange));
            return result;
        }

        public Calendar copy(Kryo kryo, Calendar original)
        {
            return (Calendar)original.clone();
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (Calendar)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Calendar)obj);
        }

        private static final long DEFAULT_GREGORIAN_CUTOVER = 0xfffff4e2f964ac00L;
        TimeZoneSerializer timeZoneSerializer;

        public CalendarSerializer()
        {
            timeZoneSerializer = new TimeZoneSerializer();
        }
    }

    public static class TimeZoneSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, TimeZone object)
        {
            output.writeString(object.getID());
        }

        public TimeZone read(Kryo kryo, Input input, Class type)
        {
            return TimeZone.getTimeZone(input.readString());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (TimeZone)obj);
        }

        public TimeZoneSerializer()
        {
        }
    }

    public static class CollectionsSingletonSetSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, Set object)
        {
            kryo.writeClassAndObject(output, object.iterator().next());
        }

        public Set read(Kryo kryo, Input input, Class type)
        {
            return Collections.singleton(kryo.readClassAndObject(input));
        }

        public Set copy(Kryo kryo, Set original)
        {
            return Collections.singleton(kryo.copy(original.iterator().next()));
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (Set)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Set)obj);
        }

        public CollectionsSingletonSetSerializer()
        {
        }
    }

    public static class CollectionsSingletonMapSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, Map object)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)object.entrySet().iterator().next();
            kryo.writeClassAndObject(output, entry.getKey());
            kryo.writeClassAndObject(output, entry.getValue());
        }

        public Map read(Kryo kryo, Input input, Class type)
        {
            Object key = kryo.readClassAndObject(input);
            Object value = kryo.readClassAndObject(input);
            return Collections.singletonMap(key, value);
        }

        public Map copy(Kryo kryo, Map original)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)original.entrySet().iterator().next();
            return Collections.singletonMap(kryo.copy(entry.getKey()), kryo.copy(entry.getValue()));
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (Map)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Map)obj);
        }

        public CollectionsSingletonMapSerializer()
        {
        }
    }

    public static class CollectionsSingletonListSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, List object)
        {
            kryo.writeClassAndObject(output, object.get(0));
        }

        public List read(Kryo kryo, Input input, Class type)
        {
            return Collections.singletonList(kryo.readClassAndObject(input));
        }

        public List copy(Kryo kryo, List original)
        {
            return Collections.singletonList(kryo.copy(original.get(0)));
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (List)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (List)obj);
        }

        public CollectionsSingletonListSerializer()
        {
        }
    }

    public static class CollectionsEmptySetSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo1, Output output1, Set set)
        {
        }

        public Set read(Kryo kryo, Input input, Class type)
        {
            return Collections.EMPTY_SET;
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Set)obj);
        }

        public CollectionsEmptySetSerializer()
        {
        }
    }

    public static class CollectionsEmptyMapSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo1, Output output1, Map map)
        {
        }

        public Map read(Kryo kryo, Input input, Class type)
        {
            return Collections.EMPTY_MAP;
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Map)obj);
        }

        public CollectionsEmptyMapSerializer()
        {
        }
    }

    public static class CollectionsEmptyListSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo1, Output output1, Collection collection)
        {
        }

        public Collection read(Kryo kryo, Input input, Class type)
        {
            return Collections.EMPTY_LIST;
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Collection)obj);
        }

        public CollectionsEmptyListSerializer()
        {
        }
    }

    public static class KryoSerializableSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, KryoSerializable object)
        {
            object.write(kryo, output);
        }

        public KryoSerializable read(Kryo kryo, Input input, Class type)
        {
            KryoSerializable object = (KryoSerializable)kryo.newInstance(type);
            kryo.reference(object);
            object.read(kryo, input);
            return object;
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (KryoSerializable)obj);
        }

        public KryoSerializableSerializer()
        {
        }
    }

    public static class StringBuilderSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, StringBuilder object)
        {
            output.writeString(object != null ? object.toString() : null);
        }

        public StringBuilder read(Kryo kryo, Input input, Class type)
        {
            return input.readStringBuilder();
        }

        public StringBuilder copy(Kryo kryo, StringBuilder original)
        {
            return new StringBuilder(original);
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (StringBuilder)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (StringBuilder)obj);
        }

        public StringBuilderSerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class StringBufferSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, StringBuffer object)
        {
            output.writeString(object != null ? object.toString() : null);
        }

        public StringBuffer read(Kryo kryo, Input input, Class type)
        {
            String value = input.readString();
            if(value == null)
                return null;
            else
                return new StringBuffer(value);
        }

        public StringBuffer copy(Kryo kryo, StringBuffer original)
        {
            return new StringBuffer(original);
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (StringBuffer)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (StringBuffer)obj);
        }

        public StringBufferSerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class CurrencySerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Currency object)
        {
            output.writeString(object != null ? object.getCurrencyCode() : null);
        }

        public Currency read(Kryo kryo, Input input, Class type)
        {
            String currencyCode = input.readString();
            if(currencyCode == null)
                return null;
            else
                return Currency.getInstance(currencyCode);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Currency)obj);
        }

        public CurrencySerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class EnumSetSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, EnumSet object)
        {
            Serializer serializer;
            if(object.isEmpty())
            {
                EnumSet tmp = EnumSet.complementOf(object);
                if(tmp.isEmpty())
                    throw new KryoException("An EnumSet must have a defined Enum to be serialized.");
                serializer = kryo.writeClass(output, tmp.iterator().next().getClass()).getSerializer();
            } else
            {
                serializer = kryo.writeClass(output, object.iterator().next().getClass()).getSerializer();
            }
            output.writeVarInt(object.size(), true);
            Object element;
            for(Iterator iterator = object.iterator(); iterator.hasNext(); serializer.write(kryo, output, element))
                element = iterator.next();

        }

        public EnumSet read(Kryo kryo, Input input, Class type)
        {
            Registration registration = kryo.readClass(input);
            EnumSet object = EnumSet.noneOf(registration.getType());
            Serializer serializer = registration.getSerializer();
            int length = input.readVarInt(true);
            for(int i = 0; i < length; i++)
                object.add(serializer.read(kryo, input, null));

            return object;
        }

        public EnumSet copy(Kryo kryo, EnumSet original)
        {
            return EnumSet.copyOf(original);
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (EnumSet)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (EnumSet)obj);
        }

        public EnumSetSerializer()
        {
        }
    }

    public static class EnumSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Enum object)
        {
            if(object == null)
            {
                output.writeVarInt(0, true);
                return;
            } else
            {
                output.writeVarInt(object.ordinal() + 1, true);
                return;
            }
        }

        public Enum read(Kryo kryo, Input input, Class type)
        {
            int ordinal = input.readVarInt(true);
            if(ordinal == 0)
                return null;
            if(--ordinal < 0 || ordinal > enumConstants.length - 1)
            {
                throw new KryoException((new StringBuilder()).append("Invalid ordinal for enum \"").append(type.getName()).append("\": ").append(ordinal).toString());
            } else
            {
                Object constant = enumConstants[ordinal];
                return (Enum)constant;
            }
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Enum)obj);
        }

        private Object enumConstants[];

        public EnumSerializer(Class type)
        {
            setAcceptsNull(true);
            enumConstants = type.getEnumConstants();
            if(enumConstants == null && !java/lang/Enum.equals(type))
                throw new IllegalArgumentException((new StringBuilder()).append("The type must be an enum: ").append(type).toString());
            else
                return;
        }
    }

    public static class DateSerializer extends Serializer
    {

        private Date create(Kryo kryo, Class type, long time)
            throws KryoException
        {
            if(type == java/util/Date || type == null)
                return new Date(time);
            if(type == java/sql/Timestamp)
                return new Timestamp(time);
            if(type == java/sql/Date)
                return new java.sql.Date(time);
            if(type == java/sql/Time)
                return new Time(time);
            Date d;
            try
            {
                Constructor constructor = type.getConstructor(new Class[] {
                    Long.TYPE
                });
                if(!constructor.isAccessible())
                    try
                    {
                        constructor.setAccessible(true);
                    }
                    catch(SecurityException securityexception) { }
                return (Date)constructor.newInstance(new Object[] {
                    Long.valueOf(time)
                });
            }
            catch(Exception ex)
            {
                d = (Date)kryo.newInstance(type);
            }
            d.setTime(time);
            return d;
        }

        public void write(Kryo kryo, Output output, Date object)
        {
            output.writeVarLong(object.getTime(), true);
        }

        public Date read(Kryo kryo, Input input, Class type)
        {
            return create(kryo, type, input.readVarLong(true));
        }

        public Date copy(Kryo kryo, Date original)
        {
            return create(kryo, original.getClass(), original.getTime());
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (Date)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Date)obj);
        }

        public DateSerializer()
        {
        }
    }

    public static class ClassSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Class type)
        {
            kryo.writeClass(output, type);
            if(type != null && (type.isPrimitive() || Util.isWrapperClass(type)))
                output.writeBoolean(type.isPrimitive());
        }

        public Class read(Kryo kryo, Input input, Class ignored)
        {
            Registration registration = kryo.readClass(input);
            if(registration == null)
                return null;
            Class type = registration.getType();
            if(!type.isPrimitive() || input.readBoolean())
                return type;
            else
                return Util.getWrapperClass(type);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Class)obj);
        }

        public ClassSerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class BigDecimalSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, BigDecimal object)
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            }
            if(object == BigDecimal.ZERO)
            {
                bigIntegerSerializer.write(kryo, output, BigInteger.ZERO);
                output.writeInt(0, false);
                return;
            } else
            {
                bigIntegerSerializer.write(kryo, output, object.unscaledValue());
                output.writeInt(object.scale(), false);
                return;
            }
        }

        public BigDecimal read(Kryo kryo, Input input, Class type)
        {
            BigInteger unscaledValue = bigIntegerSerializer.read(kryo, input, java/math/BigInteger);
            if(unscaledValue == null)
                return null;
            int scale = input.readInt(false);
            if(type != java/math/BigDecimal && type != null)
                try
                {
                    Constructor constructor = type.getConstructor(new Class[] {
                        java/math/BigInteger, Integer.TYPE
                    });
                    if(!constructor.isAccessible())
                        try
                        {
                            constructor.setAccessible(true);
                        }
                        catch(SecurityException securityexception) { }
                    return (BigDecimal)constructor.newInstance(new Object[] {
                        unscaledValue, Integer.valueOf(scale)
                    });
                }
                catch(Exception ex)
                {
                    throw new KryoException(ex);
                }
            if(unscaledValue == BigInteger.ZERO && scale == 0)
                return BigDecimal.ZERO;
            else
                return new BigDecimal(unscaledValue, scale);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (BigDecimal)obj);
        }

        private final BigIntegerSerializer bigIntegerSerializer = new BigIntegerSerializer();

        public BigDecimalSerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class BigIntegerSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, BigInteger object)
        {
            if(object == null)
            {
                output.writeByte((byte)0);
                return;
            }
            if(object == BigInteger.ZERO)
            {
                output.writeByte(2);
                output.writeByte(0);
                return;
            } else
            {
                byte bytes[] = object.toByteArray();
                output.writeVarInt(bytes.length + 1, true);
                output.writeBytes(bytes);
                return;
            }
        }

        public BigInteger read(Kryo kryo, Input input, Class type)
        {
            int length = input.readVarInt(true);
            if(length == 0)
                return null;
            byte bytes[] = input.readBytes(length - 1);
            if(type != java/math/BigInteger && type != null)
                try
                {
                    Constructor constructor = type.getConstructor(new Class[] {
                        [B
                    });
                    if(!constructor.isAccessible())
                        try
                        {
                            constructor.setAccessible(true);
                        }
                        catch(SecurityException securityexception) { }
                    return (BigInteger)constructor.newInstance(new Object[] {
                        bytes
                    });
                }
                catch(Exception ex)
                {
                    throw new KryoException(ex);
                }
            if(length == 2)
                switch(bytes[0])
                {
                case 0: // '\0'
                    return BigInteger.ZERO;

                case 1: // '\001'
                    return BigInteger.ONE;

                case 10: // '\n'
                    return BigInteger.TEN;
                }
            return new BigInteger(bytes);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (BigInteger)obj);
        }

        public BigIntegerSerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class StringSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, String object)
        {
            output.writeString(object);
        }

        public String read(Kryo kryo, Input input, Class type)
        {
            return input.readString();
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (String)obj);
        }

        public StringSerializer()
        {
            setAcceptsNull(true);
        }
    }

    public static class DoubleSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Double object)
        {
            output.writeDouble(object.doubleValue());
        }

        public Double read(Kryo kryo, Input input, Class type)
        {
            return Double.valueOf(input.readDouble());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Double)obj);
        }

        public DoubleSerializer()
        {
        }
    }

    public static class FloatSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Float object)
        {
            output.writeFloat(object.floatValue());
        }

        public Float read(Kryo kryo, Input input, Class type)
        {
            return Float.valueOf(input.readFloat());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Float)obj);
        }

        public FloatSerializer()
        {
        }
    }

    public static class LongSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Long object)
        {
            output.writeVarLong(object.longValue(), false);
        }

        public Long read(Kryo kryo, Input input, Class type)
        {
            return Long.valueOf(input.readVarLong(false));
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Long)obj);
        }

        public LongSerializer()
        {
        }
    }

    public static class IntSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Integer object)
        {
            output.writeInt(object.intValue(), false);
        }

        public Integer read(Kryo kryo, Input input, Class type)
        {
            return Integer.valueOf(input.readInt(false));
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Integer)obj);
        }

        public IntSerializer()
        {
        }
    }

    public static class ShortSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Short object)
        {
            output.writeShort(object.shortValue());
        }

        public Short read(Kryo kryo, Input input, Class type)
        {
            return Short.valueOf(input.readShort());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Short)obj);
        }

        public ShortSerializer()
        {
        }
    }

    public static class CharSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Character object)
        {
            output.writeChar(object.charValue());
        }

        public Character read(Kryo kryo, Input input, Class type)
        {
            return Character.valueOf(input.readChar());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Character)obj);
        }

        public CharSerializer()
        {
        }
    }

    public static class ByteSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Byte object)
        {
            output.writeByte(object.byteValue());
        }

        public Byte read(Kryo kryo, Input input, Class type)
        {
            return Byte.valueOf(input.readByte());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Byte)obj);
        }

        public ByteSerializer()
        {
        }
    }

    public static class BooleanSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output output, Boolean object)
        {
            output.writeBoolean(object.booleanValue());
        }

        public Boolean read(Kryo kryo, Input input, Class type)
        {
            return Boolean.valueOf(input.readBoolean());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Boolean)obj);
        }

        public BooleanSerializer()
        {
        }
    }

    public static class VoidSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo1, Output output1, Object obj)
        {
        }

        public Object read(Kryo kryo, Input input, Class type)
        {
            return null;
        }

        public VoidSerializer()
        {
        }
    }


    public DefaultSerializers()
    {
    }
}
