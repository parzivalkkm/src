// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeSerializers.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.Util;
import java.time.*;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            ImmutableSerializer

public final class TimeSerializers
{
    public static class PeriodSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, Period obj)
        {
            out.writeVarInt(obj.getYears(), true);
            out.writeVarInt(obj.getMonths(), true);
            out.writeVarInt(obj.getDays(), true);
        }

        public Period read(Kryo kryo, Input in, Class type)
        {
            int years = in.readInt(true);
            int months = in.readInt(true);
            int days = in.readInt(true);
            return Period.of(years, months, days);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Period)obj);
        }

        public PeriodSerializer()
        {
        }
    }

    public static class MonthDaySerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, MonthDay obj)
        {
            out.writeByte(obj.getMonthValue());
            out.writeByte(obj.getDayOfMonth());
        }

        public MonthDay read(Kryo kryo, Input in, Class type)
        {
            byte month = in.readByte();
            byte day = in.readByte();
            return MonthDay.of(month, day);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (MonthDay)obj);
        }

        public MonthDaySerializer()
        {
        }
    }

    public static class YearMonthSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, YearMonth obj)
        {
            out.writeVarInt(obj.getYear(), true);
            out.writeByte(obj.getMonthValue());
        }

        public YearMonth read(Kryo kryo, Input in, Class type)
        {
            int year = in.readInt(true);
            byte month = in.readByte();
            return YearMonth.of(year, month);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (YearMonth)obj);
        }

        public YearMonthSerializer()
        {
        }
    }

    public static class YearSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, Year obj)
        {
            out.writeVarInt(obj.getValue(), true);
        }

        public Year read(Kryo kryo, Input in, Class type)
        {
            return Year.of(in.readInt(true));
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Year)obj);
        }

        public YearSerializer()
        {
        }
    }

    public static class ZonedDateTimeSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, ZonedDateTime obj)
        {
            LocalDateSerializer.write(out, obj.toLocalDate());
            LocalTimeSerializer.write(out, obj.toLocalTime());
            ZoneIdSerializer.write(out, obj.getZone());
        }

        public ZonedDateTime read(Kryo kryo, Input in, Class type)
        {
            LocalDate date = LocalDateSerializer.read(in);
            LocalTime time = LocalTimeSerializer.read(in);
            ZoneId zone = ZoneIdSerializer.read(in);
            return ZonedDateTime.of(date, time, zone);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (ZonedDateTime)obj);
        }

        public ZonedDateTimeSerializer()
        {
        }
    }

    public static class OffsetDateTimeSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, OffsetDateTime obj)
        {
            LocalDateSerializer.write(out, obj.toLocalDate());
            LocalTimeSerializer.write(out, obj.toLocalTime());
            ZoneOffsetSerializer.write(out, obj.getOffset());
        }

        public OffsetDateTime read(Kryo kryo, Input in, Class type)
        {
            LocalDate date = LocalDateSerializer.read(in);
            LocalTime time = LocalTimeSerializer.read(in);
            ZoneOffset offset = ZoneOffsetSerializer.read(in);
            return OffsetDateTime.of(date, time, offset);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (OffsetDateTime)obj);
        }

        public OffsetDateTimeSerializer()
        {
        }
    }

    public static class OffsetTimeSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, OffsetTime obj)
        {
            LocalTimeSerializer.write(out, obj.toLocalTime());
            ZoneOffsetSerializer.write(out, obj.getOffset());
        }

        public OffsetTime read(Kryo kryo, Input in, Class type)
        {
            LocalTime time = LocalTimeSerializer.read(in);
            ZoneOffset offset = ZoneOffsetSerializer.read(in);
            return OffsetTime.of(time, offset);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (OffsetTime)obj);
        }

        public OffsetTimeSerializer()
        {
        }
    }

    public static class ZoneIdSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, ZoneId obj)
        {
            write(out, obj);
        }

        static void write(Output out, ZoneId obj)
        {
            out.writeString(obj.getId());
        }

        public ZoneId read(Kryo kryo, Input in, Class type)
        {
            return read(in);
        }

        static ZoneId read(Input in)
        {
            String id = in.readString();
            return ZoneId.of(id);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (ZoneId)obj);
        }

        public ZoneIdSerializer()
        {
        }
    }

    public static class ZoneOffsetSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, ZoneOffset obj)
        {
            write(out, obj);
        }

        static void write(Output out, ZoneOffset obj)
        {
            int offsetSecs = obj.getTotalSeconds();
            int offsetByte = offsetSecs % 900 != 0 ? 127 : offsetSecs / 900;
            out.writeByte(offsetByte);
            if(offsetByte == 127)
                out.writeInt(offsetSecs);
        }

        public ZoneOffset read(Kryo kryo, Input in, Class type)
        {
            return read(in);
        }

        static ZoneOffset read(Input in)
        {
            int offsetByte = in.readByte();
            return offsetByte != 127 ? ZoneOffset.ofTotalSeconds(offsetByte * 900) : ZoneOffset.ofTotalSeconds(in.readInt());
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (ZoneOffset)obj);
        }

        public ZoneOffsetSerializer()
        {
        }
    }

    public static class LocalTimeSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, LocalTime time)
        {
            write(out, time);
        }

        static void write(Output out, LocalTime time)
        {
            if(time.getNano() == 0)
            {
                if(time.getSecond() == 0)
                {
                    if(time.getMinute() == 0)
                    {
                        out.writeByte(~time.getHour());
                    } else
                    {
                        out.writeByte(time.getHour());
                        out.writeByte(~time.getMinute());
                    }
                } else
                {
                    out.writeByte(time.getHour());
                    out.writeByte(time.getMinute());
                    out.writeByte(~time.getSecond());
                }
            } else
            {
                out.writeByte(time.getHour());
                out.writeByte(time.getMinute());
                out.writeByte(time.getSecond());
                out.writeInt(time.getNano(), true);
            }
        }

        public LocalTime read(Kryo kryo, Input in, Class type)
        {
            return read(in);
        }

        static LocalTime read(Input in)
        {
            int hour = in.readByte();
            int minute = 0;
            int second = 0;
            int nano = 0;
            if(hour < 0)
            {
                hour = ~hour;
            } else
            {
                minute = in.readByte();
                if(minute < 0)
                {
                    minute = ~minute;
                } else
                {
                    second = in.readByte();
                    if(second < 0)
                        second = ~second;
                    else
                        nano = in.readInt(true);
                }
            }
            return LocalTime.of(hour, minute, second, nano);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (LocalTime)obj);
        }

        public LocalTimeSerializer()
        {
        }
    }

    public static class LocalDateTimeSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, LocalDateTime dateTime)
        {
            LocalDateSerializer.write(out, dateTime.toLocalDate());
            LocalTimeSerializer.write(out, dateTime.toLocalTime());
        }

        public LocalDateTime read(Kryo kryo, Input in, Class type)
        {
            LocalDate date = LocalDateSerializer.read(in);
            LocalTime time = LocalTimeSerializer.read(in);
            return LocalDateTime.of(date, time);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (LocalDateTime)obj);
        }

        public LocalDateTimeSerializer()
        {
        }
    }

    public static class LocalDateSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, LocalDate date)
        {
            write(out, date);
        }

        static void write(Output out, LocalDate date)
        {
            out.writeInt(date.getYear(), true);
            out.writeByte(date.getMonthValue());
            out.writeByte(date.getDayOfMonth());
        }

        public LocalDate read(Kryo kryo, Input in, Class type)
        {
            return read(in);
        }

        static LocalDate read(Input in)
        {
            int year = in.readInt(true);
            int month = in.readByte();
            int dayOfMonth = in.readByte();
            return LocalDate.of(year, month, dayOfMonth);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (LocalDate)obj);
        }

        public LocalDateSerializer()
        {
        }
    }

    public static class InstantSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, Instant instant)
        {
            out.writeVarLong(instant.getEpochSecond(), true);
            out.writeInt(instant.getNano(), true);
        }

        public Instant read(Kryo kryo, Input in, Class type)
        {
            long seconds = in.readVarLong(true);
            int nanos = in.readInt(true);
            return Instant.ofEpochSecond(seconds, nanos);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Instant)obj);
        }

        public InstantSerializer()
        {
        }
    }

    public static class DurationSerializer extends ImmutableSerializer
    {

        public void write(Kryo kryo, Output out, Duration duration)
        {
            out.writeLong(duration.getSeconds());
            out.writeInt(duration.getNano(), true);
        }

        public Duration read(Kryo kryo, Input in, Class type)
        {
            long seconds = in.readLong();
            int nanos = in.readInt(true);
            return Duration.ofSeconds(seconds, nanos);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (Duration)obj);
        }

        public DurationSerializer()
        {
        }
    }


    public TimeSerializers()
    {
    }

    public static void addDefaultSerializers(Kryo kryo)
    {
        if(Util.isClassAvailable("java.time.Duration"))
            kryo.addDefaultSerializer(java/time/Duration, com/esotericsoftware/kryo/serializers/TimeSerializers$DurationSerializer);
        if(Util.isClassAvailable("java.time.Instant"))
            kryo.addDefaultSerializer(java/time/Instant, com/esotericsoftware/kryo/serializers/TimeSerializers$InstantSerializer);
        if(Util.isClassAvailable("java.time.LocalDate"))
            kryo.addDefaultSerializer(java/time/LocalDate, com/esotericsoftware/kryo/serializers/TimeSerializers$LocalDateSerializer);
        if(Util.isClassAvailable("java.time.LocalTime"))
            kryo.addDefaultSerializer(java/time/LocalTime, com/esotericsoftware/kryo/serializers/TimeSerializers$LocalTimeSerializer);
        if(Util.isClassAvailable("java.time.LocalDateTime"))
            kryo.addDefaultSerializer(java/time/LocalDateTime, com/esotericsoftware/kryo/serializers/TimeSerializers$LocalDateTimeSerializer);
        if(Util.isClassAvailable("java.time.ZoneOffset"))
            kryo.addDefaultSerializer(java/time/ZoneOffset, com/esotericsoftware/kryo/serializers/TimeSerializers$ZoneOffsetSerializer);
        if(Util.isClassAvailable("java.time.ZoneId"))
            kryo.addDefaultSerializer(java/time/ZoneId, com/esotericsoftware/kryo/serializers/TimeSerializers$ZoneIdSerializer);
        if(Util.isClassAvailable("java.time.OffsetTime"))
            kryo.addDefaultSerializer(java/time/OffsetTime, com/esotericsoftware/kryo/serializers/TimeSerializers$OffsetTimeSerializer);
        if(Util.isClassAvailable("java.time.OffsetDateTime"))
            kryo.addDefaultSerializer(java/time/OffsetDateTime, com/esotericsoftware/kryo/serializers/TimeSerializers$OffsetDateTimeSerializer);
        if(Util.isClassAvailable("java.time.ZonedDateTime"))
            kryo.addDefaultSerializer(java/time/ZonedDateTime, com/esotericsoftware/kryo/serializers/TimeSerializers$ZonedDateTimeSerializer);
        if(Util.isClassAvailable("java.time.Year"))
            kryo.addDefaultSerializer(java/time/Year, com/esotericsoftware/kryo/serializers/TimeSerializers$YearSerializer);
        if(Util.isClassAvailable("java.time.YearMonth"))
            kryo.addDefaultSerializer(java/time/YearMonth, com/esotericsoftware/kryo/serializers/TimeSerializers$YearMonthSerializer);
        if(Util.isClassAvailable("java.time.MonthDay"))
            kryo.addDefaultSerializer(java/time/MonthDay, com/esotericsoftware/kryo/serializers/TimeSerializers$MonthDaySerializer);
        if(Util.isClassAvailable("java.time.Period"))
            kryo.addDefaultSerializer(java/time/Period, com/esotericsoftware/kryo/serializers/TimeSerializers$PeriodSerializer);
    }
}
