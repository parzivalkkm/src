// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Primitive.java

package fj;


// Referenced classes of package fj:
//            F

public final class Primitive
{

    private Primitive()
    {
        throw new UnsupportedOperationException();
    }

    public static final F Boolean_Byte = new F() {

        public Byte f(Boolean b)
        {
            return Byte.valueOf((byte)(b.booleanValue() ? 1 : 0));
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
;
    public static final F Boolean_Character = new F() {

        public Character f(Boolean b)
        {
            return Character.valueOf((char)(b.booleanValue() ? 1 : 0));
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
;
    public static final F Boolean_Double = new F() {

        public Double f(Boolean b)
        {
            return Double.valueOf(b.booleanValue() ? 1.0D : 0.0D);
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
;
    public static final F Boolean_Float = new F() {

        public Float f(Boolean b)
        {
            return Float.valueOf(b.booleanValue() ? 1.0F : 0.0F);
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
;
    public static final F Boolean_Integer = new F() {

        public Integer f(Boolean b)
        {
            return Integer.valueOf(b.booleanValue() ? 1 : 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
;
    public static final F Boolean_Long = new F() {

        public Long f(Boolean b)
        {
            return Long.valueOf(b.booleanValue() ? 1L : 0L);
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
;
    public static final F Boolean_Short = new F() {

        public Short f(Boolean b)
        {
            return Short.valueOf((short)(b.booleanValue() ? 1 : 0));
        }

        public volatile Object f(Object obj)
        {
            return f((Boolean)obj);
        }

    }
;
    public static final F Byte_Boolean = new F() {

        public Boolean f(Byte b)
        {
            return Boolean.valueOf(b.byteValue() != 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
;
    public static final F Byte_Character = new F() {

        public Character f(Byte b)
        {
            return Character.valueOf((char)b.byteValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
;
    public static final F Byte_Double = new F() {

        public Double f(Byte b)
        {
            return Double.valueOf(b.byteValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
;
    public static final F Byte_Float = new F() {

        public Float f(Byte b)
        {
            return Float.valueOf(b.byteValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
;
    public static final F Byte_Integer = new F() {

        public Integer f(Byte b)
        {
            return Integer.valueOf(b.byteValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
;
    public static final F Byte_Long = new F() {

        public Long f(Byte b)
        {
            return Long.valueOf(b.byteValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
;
    public static final F Byte_Short = new F() {

        public Short f(Byte b)
        {
            return Short.valueOf(b.byteValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Byte)obj);
        }

    }
;
    public static final F Character_Boolean = new F() {

        public Boolean f(Character c)
        {
            return Boolean.valueOf(c.charValue() != 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F Character_Byte = new F() {

        public Byte f(Character c)
        {
            return Byte.valueOf((byte)c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F Character_Double = new F() {

        public Double f(Character c)
        {
            return Double.valueOf(c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F Character_Float = new F() {

        public Float f(Character c)
        {
            return Float.valueOf(c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F Character_Integer = new F() {

        public Integer f(Character c)
        {
            return Integer.valueOf(c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F Character_Long = new F() {

        public Long f(Character c)
        {
            return Long.valueOf(c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F Character_Short = new F() {

        public Short f(Character c)
        {
            return Short.valueOf((short)c.charValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Character)obj);
        }

    }
;
    public static final F Double_Boolean = new F() {

        public Boolean f(Double d)
        {
            return Boolean.valueOf(d.doubleValue() != 0.0D);
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F Double_Byte = new F() {

        public Byte f(Double d)
        {
            return Byte.valueOf((byte)(int)d.doubleValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F Double_Character = new F() {

        public Character f(Double d)
        {
            return Character.valueOf((char)(int)d.doubleValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F Double_Float = new F() {

        public Float f(Double d)
        {
            return Float.valueOf((float)d.doubleValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F Double_Integer = new F() {

        public Integer f(Double d)
        {
            return Integer.valueOf((int)d.doubleValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F Double_Long = new F() {

        public Long f(Double d)
        {
            return Long.valueOf((long)d.doubleValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F Double_Short = new F() {

        public Short f(Double d)
        {
            return Short.valueOf((short)(int)d.doubleValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Double)obj);
        }

    }
;
    public static final F Float_Boolean = new F() {

        public Boolean f(Float f)
        {
            return Boolean.valueOf(f.floatValue() != 0.0F);
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
;
    public static final F Float_Byte = new F() {

        public Byte f(Float f)
        {
            return Byte.valueOf((byte)(int)f.floatValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
;
    public static final F Float_Character = new F() {

        public Character f(Float f)
        {
            return Character.valueOf((char)(int)f.floatValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
;
    public static final F Float_Double = new F() {

        public Double f(Float f)
        {
            return Double.valueOf(f.floatValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
;
    public static final F Float_Integer = new F() {

        public Integer f(Float f)
        {
            return Integer.valueOf((int)f.floatValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
;
    public static final F Float_Long = new F() {

        public Long f(Float f)
        {
            return Long.valueOf((long)f.floatValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
;
    public static final F Float_Short = new F() {

        public Short f(Float f)
        {
            return Short.valueOf((short)(int)f.floatValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Float)obj);
        }

    }
;
    public static final F Integer_Boolean = new F() {

        public Boolean f(Integer i)
        {
            return Boolean.valueOf(i.intValue() != 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F Integer_Byte = new F() {

        public Byte f(Integer i)
        {
            return Byte.valueOf((byte)i.intValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F Integer_Character = new F() {

        public Character f(Integer i)
        {
            return Character.valueOf((char)i.intValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F Integer_Double = new F() {

        public Double f(Integer i)
        {
            return Double.valueOf(i.intValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F Integer_Float = new F() {

        public Float f(Integer i)
        {
            return Float.valueOf(i.intValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F Integer_Long = new F() {

        public Long f(Integer i)
        {
            return Long.valueOf(i.intValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F Integer_Short = new F() {

        public Short f(Integer i)
        {
            return Short.valueOf((short)i.intValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Integer)obj);
        }

    }
;
    public static final F Long_Boolean = new F() {

        public Boolean f(Long l)
        {
            return Boolean.valueOf(l.longValue() != 0L);
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F Long_Byte = new F() {

        public Byte f(Long l)
        {
            return Byte.valueOf((byte)(int)l.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F Long_Character = new F() {

        public Character f(Long l)
        {
            return Character.valueOf((char)(int)l.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F Long_Double = new F() {

        public Double f(Long l)
        {
            return Double.valueOf(l.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F Long_Float = new F() {

        public Float f(Long l)
        {
            return Float.valueOf(l.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F Long_Integer = new F() {

        public Integer f(Long l)
        {
            return Integer.valueOf((int)l.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F Long_Short = new F() {

        public Short f(Long l)
        {
            return Short.valueOf((short)(int)l.longValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Long)obj);
        }

    }
;
    public static final F Short_Boolean = new F() {

        public Boolean f(Short s)
        {
            return Boolean.valueOf(s.shortValue() != 0);
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
;
    public static final F Short_Byte = new F() {

        public Byte f(Short s)
        {
            return Byte.valueOf((byte)s.shortValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
;
    public static final F Short_Character = new F() {

        public Character f(Short s)
        {
            return Character.valueOf((char)s.shortValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
;
    public static final F Short_Double = new F() {

        public Double f(Short s)
        {
            return Double.valueOf(s.shortValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
;
    public static final F Short_Float = new F() {

        public Float f(Short s)
        {
            return Float.valueOf(s.shortValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
;
    public static final F Short_Integer = new F() {

        public Integer f(Short s)
        {
            return Integer.valueOf(s.shortValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
;
    public static final F Short_Long = new F() {

        public Long f(Short s)
        {
            return Long.valueOf(s.shortValue());
        }

        public volatile Object f(Object obj)
        {
            return f((Short)obj);
        }

    }
;

}
