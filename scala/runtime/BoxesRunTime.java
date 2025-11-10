// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import scala.math.ScalaNumber;

public final class BoxesRunTime
{

    public BoxesRunTime()
    {
    }

    private static int typeCode(Object obj)
    {
        if(obj instanceof Integer)
            return 3;
        if(obj instanceof Double)
            return 6;
        if(obj instanceof Long)
            return 4;
        if(obj instanceof Character)
            return 0;
        if(obj instanceof Float)
            return 5;
        return !(obj instanceof Byte) && !(obj instanceof Short) ? 7 : 3;
    }

    private static String boxDescription(Object obj)
    {
        return (new StringBuilder()).append("").append(obj.getClass().getSimpleName()).append("(").append(obj).append(")").toString();
    }

    public static Boolean boxToBoolean(boolean flag)
    {
        return Boolean.valueOf(flag);
    }

    public static Character boxToCharacter(char c)
    {
        return Character.valueOf(c);
    }

    public static Byte boxToByte(byte byte0)
    {
        return Byte.valueOf(byte0);
    }

    public static Short boxToShort(short word0)
    {
        return Short.valueOf(word0);
    }

    public static Integer boxToInteger(int i)
    {
        return Integer.valueOf(i);
    }

    public static Long boxToLong(long l)
    {
        return Long.valueOf(l);
    }

    public static Float boxToFloat(float f)
    {
        return Float.valueOf(f);
    }

    public static Double boxToDouble(double d)
    {
        return Double.valueOf(d);
    }

    public static boolean unboxToBoolean(Object obj)
    {
        return obj != null ? ((Boolean)obj).booleanValue() : false;
    }

    public static char unboxToChar(Object obj)
    {
        return obj != null ? ((Character)obj).charValue() : '\0';
    }

    public static byte unboxToByte(Object obj)
    {
        return obj != null ? ((Byte)obj).byteValue() : 0;
    }

    public static short unboxToShort(Object obj)
    {
        return obj != null ? ((Short)obj).shortValue() : 0;
    }

    public static int unboxToInt(Object obj)
    {
        return obj != null ? ((Integer)obj).intValue() : 0;
    }

    public static long unboxToLong(Object obj)
    {
        return obj != null ? ((Long)obj).longValue() : 0L;
    }

    public static float unboxToFloat(Object obj)
    {
        return obj != null ? ((Float)obj).floatValue() : 0.0F;
    }

    public static double unboxToDouble(Object obj)
    {
        return obj != null ? ((Double)obj).doubleValue() : 0.0D;
    }

    public static boolean equals(Object obj, Object obj1)
    {
        if(obj == obj1)
            return true;
        else
            return equals2(obj, obj1);
    }

    public static boolean equals2(Object obj, Object obj1)
    {
        if(obj instanceof Number)
            return equalsNumObject((Number)obj, obj1);
        if(obj instanceof Character)
            return equalsCharObject((Character)obj, obj1);
        if(obj == null)
            return obj1 == null;
        else
            return obj.equals(obj1);
    }

    public static boolean equalsNumObject(Number number, Object obj)
    {
        if(obj instanceof Number)
            return equalsNumNum(number, (Number)obj);
        if(obj instanceof Character)
            return equalsNumChar(number, (Character)obj);
        if(number == null)
            return obj == null;
        else
            return number.equals(obj);
    }

    public static boolean equalsNumNum(Number number, Number number1)
    {
        int i = typeCode(number);
        int j = typeCode(number1);
        switch(j <= i ? i : j)
        {
        case 3: // '\003'
            return number.intValue() == number1.intValue();

        case 4: // '\004'
            return number.longValue() == number1.longValue();

        case 5: // '\005'
            return number.floatValue() == number1.floatValue();

        case 6: // '\006'
            return number.doubleValue() == number1.doubleValue();
        }
        if((number1 instanceof ScalaNumber) && !(number instanceof ScalaNumber))
            return number1.equals(number);
        if(number == null)
            return number1 == null;
        else
            return number.equals(number1);
    }

    public static boolean equalsCharObject(Character character, Object obj)
    {
        if(obj instanceof Character)
            return character.charValue() == ((Character)obj).charValue();
        if(obj instanceof Number)
            return equalsNumChar((Number)obj, character);
        if(character == null)
            return obj == null;
        else
            return character.equals(obj);
    }

    private static boolean equalsNumChar(Number number, Character character)
    {
        if(character == null)
            return number == null;
        int i = character.charValue();
        switch(typeCode(number))
        {
        case 3: // '\003'
            return number.intValue() == i;

        case 4: // '\004'
            return number.longValue() == (long)i;

        case 5: // '\005'
            return number.floatValue() == (float)i;

        case 6: // '\006'
            return number.doubleValue() == (double)i;
        }
        return number.equals(character);
    }

    public static int hashFromLong(Long long1)
    {
        int i = long1.intValue();
        if((long)i == long1.longValue())
            return i;
        else
            return long1.hashCode();
    }

    public static int hashFromDouble(Double double1)
    {
        int i = double1.intValue();
        double d = double1.doubleValue();
        if((double)i == d)
            return i;
        long l = double1.longValue();
        if((double)l == d)
            return Long.valueOf(l).hashCode();
        float f = double1.floatValue();
        if((double)f == d)
            return Float.valueOf(f).hashCode();
        else
            return double1.hashCode();
    }

    public static int hashFromFloat(Float float1)
    {
        int i = float1.intValue();
        float f = float1.floatValue();
        if((float)i == f)
            return i;
        long l = float1.longValue();
        if((float)l == f)
            return Long.valueOf(l).hashCode();
        else
            return float1.hashCode();
    }

    public static int hashFromNumber(Number number)
    {
        if(number instanceof Long)
            return hashFromLong((Long)number);
        if(number instanceof Double)
            return hashFromDouble((Double)number);
        if(number instanceof Float)
            return hashFromFloat((Float)number);
        else
            return number.hashCode();
    }

    public static int hashFromObject(Object obj)
    {
        if(obj instanceof Number)
            return hashFromNumber((Number)obj);
        else
            return obj.hashCode();
    }

    private static int unboxCharOrInt(Object obj, int i)
    {
        if(i == 0)
            return ((Character)obj).charValue();
        else
            return ((Number)obj).intValue();
    }

    private static long unboxCharOrLong(Object obj, int i)
    {
        if(i == 0)
            return (long)((Character)obj).charValue();
        else
            return ((Number)obj).longValue();
    }

    private static float unboxCharOrFloat(Object obj, int i)
    {
        if(i == 0)
            return (float)((Character)obj).charValue();
        else
            return ((Number)obj).floatValue();
    }

    private static double unboxCharOrDouble(Object obj, int i)
    {
        if(i == 0)
            return (double)((Character)obj).charValue();
        else
            return ((Number)obj).doubleValue();
    }

    public static Object add(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) + unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) + unboxCharOrLong(obj1, j));
        if(k <= 5)
            return boxToFloat(unboxCharOrFloat(obj, i) + unboxCharOrFloat(obj1, j));
        if(k <= 6)
            return boxToDouble(unboxCharOrDouble(obj, i) + unboxCharOrDouble(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object subtract(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) - unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) - unboxCharOrLong(obj1, j));
        if(k <= 5)
            return boxToFloat(unboxCharOrFloat(obj, i) - unboxCharOrFloat(obj1, j));
        if(k <= 6)
            return boxToDouble(unboxCharOrDouble(obj, i) - unboxCharOrDouble(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object multiply(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) * unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) * unboxCharOrLong(obj1, j));
        if(k <= 5)
            return boxToFloat(unboxCharOrFloat(obj, i) * unboxCharOrFloat(obj1, j));
        if(k <= 6)
            return boxToDouble(unboxCharOrDouble(obj, i) * unboxCharOrDouble(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object divide(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) / unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) / unboxCharOrLong(obj1, j));
        if(k <= 5)
            return boxToFloat(unboxCharOrFloat(obj, i) / unboxCharOrFloat(obj1, j));
        if(k <= 6)
            return boxToDouble(unboxCharOrDouble(obj, i) / unboxCharOrDouble(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object takeModulo(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) % unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) % unboxCharOrLong(obj1, j));
        if(k <= 5)
            return boxToFloat(unboxCharOrFloat(obj, i) % unboxCharOrFloat(obj1, j));
        if(k <= 6)
            return boxToDouble(unboxCharOrDouble(obj, i) % unboxCharOrDouble(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object shiftSignedRight(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        if(i <= 3)
        {
            int k = unboxCharOrInt(obj, i);
            if(j <= 3)
            {
                int i1 = unboxCharOrInt(obj1, j);
                return boxToInteger(k >> i1);
            }
            if(j <= 4)
            {
                long l1 = unboxCharOrLong(obj1, j);
                return boxToInteger(k >> (int)l1);
            }
        }
        if(i <= 4)
        {
            long l = unboxCharOrLong(obj, i);
            if(j <= 3)
            {
                int j1 = unboxCharOrInt(obj1, j);
                return boxToLong(l >> j1);
            }
            if(j <= 4)
            {
                long l2 = unboxCharOrLong(obj1, j);
                return boxToLong(l >> (int)l2);
            }
        }
        throw new NoSuchMethodException();
    }

    public static Object shiftSignedLeft(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        if(i <= 3)
        {
            int k = unboxCharOrInt(obj, i);
            if(j <= 3)
            {
                int i1 = unboxCharOrInt(obj1, j);
                return boxToInteger(k << i1);
            }
            if(j <= 4)
            {
                long l1 = unboxCharOrLong(obj1, j);
                return boxToInteger(k << (int)l1);
            }
        }
        if(i <= 4)
        {
            long l = unboxCharOrLong(obj, i);
            if(j <= 3)
            {
                int j1 = unboxCharOrInt(obj1, j);
                return boxToLong(l << j1);
            }
            if(j <= 4)
            {
                long l2 = unboxCharOrLong(obj1, j);
                return boxToLong(l << (int)l2);
            }
        }
        throw new NoSuchMethodException();
    }

    public static Object shiftLogicalRight(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        if(i <= 3)
        {
            int k = unboxCharOrInt(obj, i);
            if(j <= 3)
            {
                int i1 = unboxCharOrInt(obj1, j);
                return boxToInteger(k >>> i1);
            }
            if(j <= 4)
            {
                long l1 = unboxCharOrLong(obj1, j);
                return boxToInteger(k >>> (int)l1);
            }
        }
        if(i <= 4)
        {
            long l = unboxCharOrLong(obj, i);
            if(j <= 3)
            {
                int j1 = unboxCharOrInt(obj1, j);
                return boxToLong(l >>> j1);
            }
            if(j <= 4)
            {
                long l2 = unboxCharOrLong(obj1, j);
                return boxToLong(l >>> (int)l2);
            }
        }
        throw new NoSuchMethodException();
    }

    public static Object negate(Object obj)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        if(i <= 3)
        {
            int j = unboxCharOrInt(obj, i);
            return boxToInteger(-j);
        }
        if(i <= 4)
        {
            long l = unboxCharOrLong(obj, i);
            return boxToLong(-l);
        }
        if(i <= 5)
        {
            float f = unboxCharOrFloat(obj, i);
            return boxToFloat(-f);
        }
        if(i <= 6)
        {
            double d = unboxCharOrDouble(obj, i);
            return boxToDouble(-d);
        } else
        {
            throw new NoSuchMethodException();
        }
    }

    public static Object positive(Object obj)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        if(i <= 3)
            return boxToInteger(unboxCharOrInt(obj, i));
        if(i <= 4)
            return boxToLong(unboxCharOrLong(obj, i));
        if(i <= 5)
            return boxToFloat(unboxCharOrFloat(obj, i));
        if(i <= 6)
            return boxToDouble(unboxCharOrDouble(obj, i));
        else
            throw new NoSuchMethodException();
    }

    public static Object takeAnd(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        if((obj instanceof Boolean) || (obj1 instanceof Boolean))
            if((obj instanceof Boolean) && (obj1 instanceof Boolean))
                return boxToBoolean(((Boolean)obj).booleanValue() & ((Boolean)obj1).booleanValue());
            else
                throw new NoSuchMethodException();
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) & unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) & unboxCharOrLong(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object takeOr(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        if((obj instanceof Boolean) || (obj1 instanceof Boolean))
            if((obj instanceof Boolean) && (obj1 instanceof Boolean))
                return boxToBoolean(((Boolean)obj).booleanValue() | ((Boolean)obj1).booleanValue());
            else
                throw new NoSuchMethodException();
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) | unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) | unboxCharOrLong(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object takeXor(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        if((obj instanceof Boolean) || (obj1 instanceof Boolean))
            if((obj instanceof Boolean) && (obj1 instanceof Boolean))
                return boxToBoolean(((Boolean)obj).booleanValue() ^ ((Boolean)obj1).booleanValue());
            else
                throw new NoSuchMethodException();
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
            return boxToInteger(unboxCharOrInt(obj, i) ^ unboxCharOrInt(obj1, j));
        if(k <= 4)
            return boxToLong(unboxCharOrLong(obj, i) ^ unboxCharOrLong(obj1, j));
        else
            throw new NoSuchMethodException();
    }

    public static Object takeConditionalAnd(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        if((obj instanceof Boolean) && (obj1 instanceof Boolean))
            return boxToBoolean(((Boolean)obj).booleanValue() && ((Boolean)obj1).booleanValue());
        else
            throw new NoSuchMethodException();
    }

    public static Object takeConditionalOr(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        if((obj instanceof Boolean) && (obj1 instanceof Boolean))
            return boxToBoolean(((Boolean)obj).booleanValue() || ((Boolean)obj1).booleanValue());
        else
            throw new NoSuchMethodException();
    }

    public static Object complement(Object obj)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        if(i <= 3)
            return boxToInteger(~unboxCharOrInt(obj, i));
        if(i <= 4)
            return boxToLong(~unboxCharOrLong(obj, i));
        else
            throw new NoSuchMethodException();
    }

    public static Object takeNot(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Boolean)
            return boxToBoolean(!((Boolean)obj).booleanValue());
        else
            throw new NoSuchMethodException();
    }

    public static Object testEqual(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        return boxToBoolean(obj == obj1);
    }

    public static Object testNotEqual(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        return boxToBoolean(obj != obj1);
    }

    public static Object testLessThan(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
        {
            int l = unboxCharOrInt(obj, i);
            int i1 = unboxCharOrInt(obj1, j);
            return boxToBoolean(l < i1);
        }
        if(k <= 4)
        {
            long l1 = unboxCharOrLong(obj, i);
            long l2 = unboxCharOrLong(obj1, j);
            return boxToBoolean(l1 < l2);
        }
        if(k <= 5)
        {
            float f = unboxCharOrFloat(obj, i);
            float f1 = unboxCharOrFloat(obj1, j);
            return boxToBoolean(f < f1);
        }
        if(k <= 6)
        {
            double d = unboxCharOrDouble(obj, i);
            double d1 = unboxCharOrDouble(obj1, j);
            return boxToBoolean(d < d1);
        } else
        {
            throw new NoSuchMethodException();
        }
    }

    public static Object testLessOrEqualThan(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
        {
            int l = unboxCharOrInt(obj, i);
            int i1 = unboxCharOrInt(obj1, j);
            return boxToBoolean(l <= i1);
        }
        if(k <= 4)
        {
            long l1 = unboxCharOrLong(obj, i);
            long l2 = unboxCharOrLong(obj1, j);
            return boxToBoolean(l1 <= l2);
        }
        if(k <= 5)
        {
            float f = unboxCharOrFloat(obj, i);
            float f1 = unboxCharOrFloat(obj1, j);
            return boxToBoolean(f <= f1);
        }
        if(k <= 6)
        {
            double d = unboxCharOrDouble(obj, i);
            double d1 = unboxCharOrDouble(obj1, j);
            return boxToBoolean(d <= d1);
        } else
        {
            throw new NoSuchMethodException();
        }
    }

    public static Object testGreaterOrEqualThan(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
        {
            int l = unboxCharOrInt(obj, i);
            int i1 = unboxCharOrInt(obj1, j);
            return boxToBoolean(l >= i1);
        }
        if(k <= 4)
        {
            long l1 = unboxCharOrLong(obj, i);
            long l2 = unboxCharOrLong(obj1, j);
            return boxToBoolean(l1 >= l2);
        }
        if(k <= 5)
        {
            float f = unboxCharOrFloat(obj, i);
            float f1 = unboxCharOrFloat(obj1, j);
            return boxToBoolean(f >= f1);
        }
        if(k <= 6)
        {
            double d = unboxCharOrDouble(obj, i);
            double d1 = unboxCharOrDouble(obj1, j);
            return boxToBoolean(d >= d1);
        } else
        {
            throw new NoSuchMethodException();
        }
    }

    public static Object testGreaterThan(Object obj, Object obj1)
        throws NoSuchMethodException
    {
        int i = typeCode(obj);
        int j = typeCode(obj1);
        int k = i >= j ? i : j;
        if(k <= 3)
        {
            int l = unboxCharOrInt(obj, i);
            int i1 = unboxCharOrInt(obj1, j);
            return boxToBoolean(l > i1);
        }
        if(k <= 4)
        {
            long l1 = unboxCharOrLong(obj, i);
            long l2 = unboxCharOrLong(obj1, j);
            return boxToBoolean(l1 > l2);
        }
        if(k <= 5)
        {
            float f = unboxCharOrFloat(obj, i);
            float f1 = unboxCharOrFloat(obj1, j);
            return boxToBoolean(f > f1);
        }
        if(k <= 6)
        {
            double d = unboxCharOrDouble(obj, i);
            double d1 = unboxCharOrDouble(obj1, j);
            return boxToBoolean(d > d1);
        } else
        {
            throw new NoSuchMethodException();
        }
    }

    public static boolean isBoxedNumberOrBoolean(Object obj)
    {
        return (obj instanceof Boolean) || isBoxedNumber(obj);
    }

    public static boolean isBoxedNumber(Object obj)
    {
        return (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Short) || (obj instanceof Character) || (obj instanceof Byte);
    }

    public static Character toCharacter(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Integer)
            return boxToCharacter((char)unboxToInt(obj));
        if(obj instanceof Short)
            return boxToCharacter((char)unboxToShort(obj));
        if(obj instanceof Character)
            return (Character)obj;
        if(obj instanceof Long)
            return boxToCharacter((char)(int)unboxToLong(obj));
        if(obj instanceof Byte)
            return boxToCharacter((char)unboxToByte(obj));
        if(obj instanceof Float)
            return boxToCharacter((char)(int)unboxToFloat(obj));
        if(obj instanceof Double)
            return boxToCharacter((char)(int)unboxToDouble(obj));
        else
            throw new NoSuchMethodException();
    }

    public static Byte toByte(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Integer)
            return boxToByte((byte)unboxToInt(obj));
        if(obj instanceof Character)
            return boxToByte((byte)unboxToChar(obj));
        if(obj instanceof Byte)
            return (Byte)obj;
        if(obj instanceof Long)
            return boxToByte((byte)(int)unboxToLong(obj));
        if(obj instanceof Short)
            return boxToByte((byte)unboxToShort(obj));
        if(obj instanceof Float)
            return boxToByte((byte)(int)unboxToFloat(obj));
        if(obj instanceof Double)
            return boxToByte((byte)(int)unboxToDouble(obj));
        else
            throw new NoSuchMethodException();
    }

    public static Short toShort(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Integer)
            return boxToShort((short)unboxToInt(obj));
        if(obj instanceof Long)
            return boxToShort((short)(int)unboxToLong(obj));
        if(obj instanceof Character)
            return boxToShort((short)unboxToChar(obj));
        if(obj instanceof Byte)
            return boxToShort(unboxToByte(obj));
        if(obj instanceof Short)
            return (Short)obj;
        if(obj instanceof Float)
            return boxToShort((short)(int)unboxToFloat(obj));
        if(obj instanceof Double)
            return boxToShort((short)(int)unboxToDouble(obj));
        else
            throw new NoSuchMethodException();
    }

    public static Integer toInteger(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Integer)
            return (Integer)obj;
        if(obj instanceof Long)
            return boxToInteger((int)unboxToLong(obj));
        if(obj instanceof Double)
            return boxToInteger((int)unboxToDouble(obj));
        if(obj instanceof Float)
            return boxToInteger((int)unboxToFloat(obj));
        if(obj instanceof Character)
            return boxToInteger(unboxToChar(obj));
        if(obj instanceof Byte)
            return boxToInteger(unboxToByte(obj));
        if(obj instanceof Short)
            return boxToInteger(unboxToShort(obj));
        else
            throw new NoSuchMethodException();
    }

    public static Long toLong(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Integer)
            return boxToLong(unboxToInt(obj));
        if(obj instanceof Double)
            return boxToLong((long)unboxToDouble(obj));
        if(obj instanceof Float)
            return boxToLong((long)unboxToFloat(obj));
        if(obj instanceof Long)
            return (Long)obj;
        if(obj instanceof Character)
            return boxToLong(unboxToChar(obj));
        if(obj instanceof Byte)
            return boxToLong(unboxToByte(obj));
        if(obj instanceof Short)
            return boxToLong(unboxToShort(obj));
        else
            throw new NoSuchMethodException();
    }

    public static Float toFloat(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Integer)
            return boxToFloat(unboxToInt(obj));
        if(obj instanceof Long)
            return boxToFloat(unboxToLong(obj));
        if(obj instanceof Float)
            return (Float)obj;
        if(obj instanceof Double)
            return boxToFloat((float)unboxToDouble(obj));
        if(obj instanceof Character)
            return boxToFloat(unboxToChar(obj));
        if(obj instanceof Byte)
            return boxToFloat(unboxToByte(obj));
        if(obj instanceof Short)
            return boxToFloat(unboxToShort(obj));
        else
            throw new NoSuchMethodException();
    }

    public static Double toDouble(Object obj)
        throws NoSuchMethodException
    {
        if(obj instanceof Integer)
            return boxToDouble(unboxToInt(obj));
        if(obj instanceof Float)
            return boxToDouble(unboxToFloat(obj));
        if(obj instanceof Double)
            return (Double)obj;
        if(obj instanceof Long)
            return boxToDouble(unboxToLong(obj));
        if(obj instanceof Character)
            return boxToDouble(unboxToChar(obj));
        if(obj instanceof Byte)
            return boxToDouble(unboxToByte(obj));
        if(obj instanceof Short)
            return boxToDouble(unboxToShort(obj));
        else
            throw new NoSuchMethodException();
    }

    private static final int CHAR = 0;
    private static final int BYTE = 1;
    private static final int SHORT = 2;
    private static final int INT = 3;
    private static final int LONG = 4;
    private static final int FLOAT = 5;
    private static final int DOUBLE = 6;
    private static final int OTHER = 7;
}
