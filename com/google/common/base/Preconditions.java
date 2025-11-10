// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Preconditions.java

package com.google.common.base;


// Referenced classes of package com.google.common.base:
//            Strings

public final class Preconditions
{

    private Preconditions()
    {
    }

    public static void checkArgument(boolean expression)
    {
        if(!expression)
            throw new IllegalArgumentException();
        else
            return;
    }

    public static void checkArgument(boolean expression, Object errorMessage)
    {
        if(!expression)
            throw new IllegalArgumentException(String.valueOf(errorMessage));
        else
            return;
    }

    public static transient void checkArgument(boolean expression, String errorMessageTemplate, Object errorMessageArgs[])
    {
        if(!expression)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, errorMessageArgs));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, char p1)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, int p1)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, long p1)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, Object p1)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, char p1, char p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, char p1, int p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, char p1, long p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, char p1, Object p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, int p1, char p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, int p1, int p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, int p1, long p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, int p1, Object p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, long p1, char p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, long p1, int p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, long p1, long p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, long p1, Object p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, Object p1, char p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, Object p1, int p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, Object p1, long p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, Object p1, Object p2)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, Object p1, Object p2, Object p3)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3
            }));
        else
            return;
    }

    public static void checkArgument(boolean b, String errorMessageTemplate, Object p1, Object p2, Object p3, Object p4)
    {
        if(!b)
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3, p4
            }));
        else
            return;
    }

    public static void checkState(boolean expression)
    {
        if(!expression)
            throw new IllegalStateException();
        else
            return;
    }

    public static void checkState(boolean expression, Object errorMessage)
    {
        if(!expression)
            throw new IllegalStateException(String.valueOf(errorMessage));
        else
            return;
    }

    public static transient void checkState(boolean expression, String errorMessageTemplate, Object errorMessageArgs[])
    {
        if(!expression)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, errorMessageArgs));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, char p1)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, int p1)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, long p1)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, Object p1)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, char p1, char p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, char p1, int p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, char p1, long p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, char p1, Object p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, int p1, char p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, int p1, int p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, int p1, long p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, int p1, Object p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, long p1, char p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, long p1, int p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, long p1, long p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, long p1, Object p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), p2
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, Object p1, char p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Character.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, Object p1, int p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Integer.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, Object p1, long p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Long.valueOf(p2)
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, Object p1, Object p2)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, Object p1, Object p2, Object p3)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3
            }));
        else
            return;
    }

    public static void checkState(boolean b, String errorMessageTemplate, Object p1, Object p2, Object p3, Object p4)
    {
        if(!b)
            throw new IllegalStateException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3, p4
            }));
        else
            return;
    }

    public static Object checkNotNull(Object reference)
    {
        if(reference == null)
            throw new NullPointerException();
        else
            return reference;
    }

    public static Object checkNotNull(Object reference, Object errorMessage)
    {
        if(reference == null)
            throw new NullPointerException(String.valueOf(errorMessage));
        else
            return reference;
    }

    public static transient Object checkNotNull(Object reference, String errorMessageTemplate, Object errorMessageArgs[])
    {
        if(reference == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, errorMessageArgs));
        else
            return reference;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, char p1)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, int p1)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, long p1)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, Object p1)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, char p1, char p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, char p1, int p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, char p1, long p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, char p1, Object p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Character.valueOf(p1), p2
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, int p1, char p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, int p1, int p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, int p1, long p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, int p1, Object p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Integer.valueOf(p1), p2
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, long p1, char p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Character.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, long p1, int p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Integer.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, long p1, long p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), Long.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, long p1, Object p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                Long.valueOf(p1), p2
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, Object p1, char p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Character.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, Object p1, int p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Integer.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, Object p1, long p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, Long.valueOf(p2)
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, Object p1, Object p2)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, Object p1, Object p2, Object p3)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3
            }));
        else
            return obj;
    }

    public static Object checkNotNull(Object obj, String errorMessageTemplate, Object p1, Object p2, Object p3, Object p4)
    {
        if(obj == null)
            throw new NullPointerException(Strings.lenientFormat(errorMessageTemplate, new Object[] {
                p1, p2, p3, p4
            }));
        else
            return obj;
    }

    public static int checkElementIndex(int index, int size)
    {
        return checkElementIndex(index, size, "index");
    }

    public static int checkElementIndex(int index, int size, String desc)
    {
        if(index < 0 || index >= size)
            throw new IndexOutOfBoundsException(badElementIndex(index, size, desc));
        else
            return index;
    }

    private static String badElementIndex(int index, int size, String desc)
    {
        if(index < 0)
            return Strings.lenientFormat("%s (%s) must not be negative", new Object[] {
                desc, Integer.valueOf(index)
            });
        if(size < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("negative size: ").append(size).toString());
        else
            return Strings.lenientFormat("%s (%s) must be less than size (%s)", new Object[] {
                desc, Integer.valueOf(index), Integer.valueOf(size)
            });
    }

    public static int checkPositionIndex(int index, int size)
    {
        return checkPositionIndex(index, size, "index");
    }

    public static int checkPositionIndex(int index, int size, String desc)
    {
        if(index < 0 || index > size)
            throw new IndexOutOfBoundsException(badPositionIndex(index, size, desc));
        else
            return index;
    }

    private static String badPositionIndex(int index, int size, String desc)
    {
        if(index < 0)
            return Strings.lenientFormat("%s (%s) must not be negative", new Object[] {
                desc, Integer.valueOf(index)
            });
        if(size < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("negative size: ").append(size).toString());
        else
            return Strings.lenientFormat("%s (%s) must not be greater than size (%s)", new Object[] {
                desc, Integer.valueOf(index), Integer.valueOf(size)
            });
    }

    public static void checkPositionIndexes(int start, int end, int size)
    {
        if(start < 0 || end < start || end > size)
            throw new IndexOutOfBoundsException(badPositionIndexes(start, end, size));
        else
            return;
    }

    private static String badPositionIndexes(int start, int end, int size)
    {
        if(start < 0 || start > size)
            return badPositionIndex(start, size, "start index");
        if(end < 0 || end > size)
            return badPositionIndex(end, size, "end index");
        else
            return Strings.lenientFormat("end index (%s) must not be less than start index (%s)", new Object[] {
                Integer.valueOf(end), Integer.valueOf(start)
            });
    }
}
