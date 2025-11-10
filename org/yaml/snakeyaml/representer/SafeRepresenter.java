// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SafeRepresenter.java

package org.yaml.snakeyaml.representer;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.reader.StreamReader;

// Referenced classes of package org.yaml.snakeyaml.representer:
//            BaseRepresenter, Represent

class SafeRepresenter extends BaseRepresenter
{
    protected class RepresentUuid
        implements Represent
    {

        public Node representData(Object data)
        {
            return representScalar(getTag(data.getClass(), new Tag(java/util/UUID)), data.toString());
        }

        final SafeRepresenter this$0;

        protected RepresentUuid()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentByteArray
        implements Represent
    {

        public Node representData(Object data)
        {
            char binary[] = Base64Coder.encode((byte[])data);
            return representScalar(Tag.BINARY, String.valueOf(binary), org.yaml.snakeyaml.DumperOptions.ScalarStyle.LITERAL);
        }

        final SafeRepresenter this$0;

        protected RepresentByteArray()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentEnum
        implements Represent
    {

        public Node representData(Object data)
        {
            Tag tag = new Tag(data.getClass());
            return representScalar(getTag(data.getClass(), tag), ((Enum)data).name());
        }

        final SafeRepresenter this$0;

        protected RepresentEnum()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentDate
        implements Represent
    {

        public Node representData(Object data)
        {
            Calendar calendar;
            if(data instanceof Calendar)
            {
                calendar = (Calendar)data;
            } else
            {
                calendar = Calendar.getInstance(getTimeZone() != null ? timeZone : TimeZone.getTimeZone("UTC"));
                calendar.setTime((Date)data);
            }
            int years = calendar.get(1);
            int months = calendar.get(2) + 1;
            int days = calendar.get(5);
            int hour24 = calendar.get(11);
            int minutes = calendar.get(12);
            int seconds = calendar.get(13);
            int millis = calendar.get(14);
            StringBuilder buffer;
            for(buffer = new StringBuilder(String.valueOf(years)); buffer.length() < 4; buffer.insert(0, "0"));
            buffer.append("-");
            if(months < 10)
                buffer.append("0");
            buffer.append(months);
            buffer.append("-");
            if(days < 10)
                buffer.append("0");
            buffer.append(days);
            buffer.append("T");
            if(hour24 < 10)
                buffer.append("0");
            buffer.append(hour24);
            buffer.append(":");
            if(minutes < 10)
                buffer.append("0");
            buffer.append(minutes);
            buffer.append(":");
            if(seconds < 10)
                buffer.append("0");
            buffer.append(seconds);
            if(millis > 0)
            {
                if(millis < 10)
                    buffer.append(".00");
                else
                if(millis < 100)
                    buffer.append(".0");
                else
                    buffer.append(".");
                buffer.append(millis);
            }
            int gmtOffset = calendar.getTimeZone().getOffset(calendar.getTime().getTime());
            if(gmtOffset == 0)
            {
                buffer.append('Z');
            } else
            {
                if(gmtOffset < 0)
                {
                    buffer.append('-');
                    gmtOffset *= -1;
                } else
                {
                    buffer.append('+');
                }
                int minutesOffset = gmtOffset / 60000;
                int hoursOffset = minutesOffset / 60;
                int partOfHour = minutesOffset % 60;
                if(hoursOffset < 10)
                    buffer.append('0');
                buffer.append(hoursOffset);
                buffer.append(':');
                if(partOfHour < 10)
                    buffer.append('0');
                buffer.append(partOfHour);
            }
            return representScalar(getTag(data.getClass(), Tag.TIMESTAMP), buffer.toString(), org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN);
        }

        final SafeRepresenter this$0;

        protected RepresentDate()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentSet
        implements Represent
    {

        public Node representData(Object data)
        {
            Map value = new LinkedHashMap();
            Set set = (Set)data;
            Object key;
            for(Iterator iterator = set.iterator(); iterator.hasNext(); value.put(key, null))
                key = iterator.next();

            return representMapping(getTag(data.getClass(), Tag.SET), value, org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
        }

        final SafeRepresenter this$0;

        protected RepresentSet()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentMap
        implements Represent
    {

        public Node representData(Object data)
        {
            return representMapping(getTag(data.getClass(), Tag.MAP), (Map)data, org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
        }

        final SafeRepresenter this$0;

        protected RepresentMap()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentPrimitiveArray
        implements Represent
    {

        public Node representData(Object data)
        {
            Class type = data.getClass().getComponentType();
            if(Byte.TYPE == type)
                return representSequence(Tag.SEQ, asByteList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            if(Short.TYPE == type)
                return representSequence(Tag.SEQ, asShortList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            if(Integer.TYPE == type)
                return representSequence(Tag.SEQ, asIntList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            if(Long.TYPE == type)
                return representSequence(Tag.SEQ, asLongList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            if(Float.TYPE == type)
                return representSequence(Tag.SEQ, asFloatList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            if(Double.TYPE == type)
                return representSequence(Tag.SEQ, asDoubleList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            if(Character.TYPE == type)
                return representSequence(Tag.SEQ, asCharList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            if(Boolean.TYPE == type)
                return representSequence(Tag.SEQ, asBooleanList(data), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
            else
                throw new YAMLException((new StringBuilder()).append("Unexpected primitive '").append(type.getCanonicalName()).append("'").toString());
        }

        private List asByteList(Object in)
        {
            byte array[] = (byte[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Byte.valueOf(array[i]));

            return list;
        }

        private List asShortList(Object in)
        {
            short array[] = (short[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Short.valueOf(array[i]));

            return list;
        }

        private List asIntList(Object in)
        {
            int array[] = (int[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Integer.valueOf(array[i]));

            return list;
        }

        private List asLongList(Object in)
        {
            long array[] = (long[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Long.valueOf(array[i]));

            return list;
        }

        private List asFloatList(Object in)
        {
            float array[] = (float[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Float.valueOf(array[i]));

            return list;
        }

        private List asDoubleList(Object in)
        {
            double array[] = (double[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Double.valueOf(array[i]));

            return list;
        }

        private List asCharList(Object in)
        {
            char array[] = (char[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Character.valueOf(array[i]));

            return list;
        }

        private List asBooleanList(Object in)
        {
            boolean array[] = (boolean[])in;
            List list = new ArrayList(array.length);
            for(int i = 0; i < array.length; i++)
                list.add(Boolean.valueOf(array[i]));

            return list;
        }

        final SafeRepresenter this$0;

        protected RepresentPrimitiveArray()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentArray
        implements Represent
    {

        public Node representData(Object data)
        {
            Object array[] = (Object[])data;
            List list = Arrays.asList(array);
            return representSequence(Tag.SEQ, list, org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
        }

        final SafeRepresenter this$0;

        protected RepresentArray()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    private static class IteratorWrapper
        implements Iterable
    {

        public Iterator iterator()
        {
            return iter;
        }

        private final Iterator iter;

        public IteratorWrapper(Iterator iter)
        {
            this.iter = iter;
        }
    }

    protected class RepresentIterator
        implements Represent
    {

        public Node representData(Object data)
        {
            Iterator iter = (Iterator)data;
            return representSequence(getTag(data.getClass(), Tag.SEQ), new IteratorWrapper(iter), org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
        }

        final SafeRepresenter this$0;

        protected RepresentIterator()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentList
        implements Represent
    {

        public Node representData(Object data)
        {
            return representSequence(getTag(data.getClass(), Tag.SEQ), (List)data, org.yaml.snakeyaml.DumperOptions.FlowStyle.AUTO);
        }

        final SafeRepresenter this$0;

        protected RepresentList()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentNumber
        implements Represent
    {

        public Node representData(Object data)
        {
            Tag tag;
            String value;
            if((data instanceof Byte) || (data instanceof Short) || (data instanceof Integer) || (data instanceof Long) || (data instanceof BigInteger))
            {
                tag = Tag.INT;
                value = data.toString();
            } else
            {
                Number number = (Number)data;
                tag = Tag.FLOAT;
                if(number.equals(Double.valueOf((0.0D / 0.0D))))
                    value = ".NaN";
                else
                if(number.equals(Double.valueOf((1.0D / 0.0D))))
                    value = ".inf";
                else
                if(number.equals(Double.valueOf((-1.0D / 0.0D))))
                    value = "-.inf";
                else
                    value = number.toString();
            }
            return representScalar(getTag(data.getClass(), tag), value);
        }

        final SafeRepresenter this$0;

        protected RepresentNumber()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentBoolean
        implements Represent
    {

        public Node representData(Object data)
        {
            String value;
            if(Boolean.TRUE.equals(data))
                value = "true";
            else
                value = "false";
            return representScalar(Tag.BOOL, value);
        }

        final SafeRepresenter this$0;

        protected RepresentBoolean()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentString
        implements Represent
    {

        public Node representData(Object data)
        {
            Tag tag = Tag.STR;
            org.yaml.snakeyaml.DumperOptions.ScalarStyle style = null;
            String value = data.toString();
            if(nonPrintableStyle == org.yaml.snakeyaml.DumperOptions.NonPrintableStyle.BINARY && !StreamReader.isPrintable(value))
            {
                tag = Tag.BINARY;
                byte bytes[] = value.getBytes(StandardCharsets.UTF_8);
                String checkValue = new String(bytes, StandardCharsets.UTF_8);
                if(!checkValue.equals(value))
                    throw new YAMLException("invalid string value has occurred");
                char binary[] = Base64Coder.encode(bytes);
                value = String.valueOf(binary);
                style = org.yaml.snakeyaml.DumperOptions.ScalarStyle.LITERAL;
            }
            if(defaultScalarStyle == org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN && SafeRepresenter.MULTILINE_PATTERN.matcher(value).find())
                style = org.yaml.snakeyaml.DumperOptions.ScalarStyle.LITERAL;
            return representScalar(tag, value, style);
        }

        final SafeRepresenter this$0;

        protected RepresentString()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }

    protected class RepresentNull
        implements Represent
    {

        public Node representData(Object data)
        {
            return representScalar(Tag.NULL, "null");
        }

        final SafeRepresenter this$0;

        protected RepresentNull()
        {
            this.this$0 = SafeRepresenter.this;
            super();
        }
    }


    public SafeRepresenter(DumperOptions options)
    {
        timeZone = null;
        if(options == null)
        {
            throw new NullPointerException("DumperOptions must be provided.");
        } else
        {
            nullRepresenter = new RepresentNull();
            representers.put(java/lang/String, new RepresentString());
            representers.put(java/lang/Boolean, new RepresentBoolean());
            representers.put(java/lang/Character, new RepresentString());
            representers.put(java/util/UUID, new RepresentUuid());
            representers.put([B, new RepresentByteArray());
            Represent primitiveArray = new RepresentPrimitiveArray();
            representers.put([S, primitiveArray);
            representers.put([I, primitiveArray);
            representers.put([J, primitiveArray);
            representers.put([F, primitiveArray);
            representers.put([D, primitiveArray);
            representers.put([C, primitiveArray);
            representers.put([Z, primitiveArray);
            multiRepresenters.put(java/lang/Number, new RepresentNumber());
            multiRepresenters.put(java/util/List, new RepresentList());
            multiRepresenters.put(java/util/Map, new RepresentMap());
            multiRepresenters.put(java/util/Set, new RepresentSet());
            multiRepresenters.put(java/util/Iterator, new RepresentIterator());
            multiRepresenters.put(((Object) (new Object[0])).getClass(), new RepresentArray());
            multiRepresenters.put(java/util/Date, new RepresentDate());
            multiRepresenters.put(java/lang/Enum, new RepresentEnum());
            multiRepresenters.put(java/util/Calendar, new RepresentDate());
            classTags = new HashMap();
            nonPrintableStyle = options.getNonPrintableStyle();
            return;
        }
    }

    protected Tag getTag(Class clazz, Tag defaultTag)
    {
        if(classTags.containsKey(clazz))
            return (Tag)classTags.get(clazz);
        else
            return defaultTag;
    }

    public Tag addClassTag(Class clazz, Tag tag)
    {
        if(tag == null)
            throw new NullPointerException("Tag must be provided.");
        else
            return (Tag)classTags.put(clazz, tag);
    }

    public TimeZone getTimeZone()
    {
        return timeZone;
    }

    public void setTimeZone(TimeZone timeZone)
    {
        this.timeZone = timeZone;
    }

    protected Map classTags;
    protected TimeZone timeZone;
    protected org.yaml.snakeyaml.DumperOptions.NonPrintableStyle nonPrintableStyle;
    private static final Pattern MULTILINE_PATTERN = Pattern.compile("\n|\205|\u2028|\u2029");


}
