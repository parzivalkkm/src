// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBuilder.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.reflect.ClassTag;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            Builder, ArrayBuilder$, WrappedArray

public abstract class ArrayBuilder
    implements Builder, Serializable
{
    public static class ofRef extends ArrayBuilder
    {

        private Object[] elems()
        {
            return elems;
        }

        private void elems_$eq(Object x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private Object[] mkArray(int size)
        {
            Object newelems[] = (Object[])evidence$2.newArray(size);
            if(size() > 0)
                Array$.MODULE$.copy(((Object) (elems())), 0, ((Object) (newelems)), 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofRef $plus$eq(Object elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofRef $plus$plus$eq(TraversableOnce xs)
        {
            ofRef ofref1;
            if(xs instanceof WrappedArray.ofRef)
            {
                WrappedArray.ofRef ofref = (WrappedArray.ofRef)xs;
                ensureSize(size() + ofref.length());
                Array$.MODULE$.copy(((Object) (ofref.array())), 0, ((Object) (elems())), size(), ofref.length());
                size_$eq(size() + ofref.length());
                ofref1 = this;
            } else
            {
                ofref1 = (ofRef)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofref1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public Object[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofRef)
            {
                ofRef ofref = (ofRef)other;
                flag = size() == ofref.size() && elems() == ofref.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofRef";
        }

        public volatile Object result()
        {
            return ((Object) (result()));
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        private final ClassTag evidence$2;
        private Object elems[];
        private int capacity;
        private int size;

        public ofRef(ClassTag evidence$2)
        {
            this.evidence$2 = evidence$2;
            super();
            capacity = 0;
            size = 0;
        }
    }

    public static class ofInt extends ArrayBuilder
    {

        private int[] elems()
        {
            return elems;
        }

        private void elems_$eq(int x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private int[] mkArray(int size)
        {
            int newelems[] = new int[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofInt $plus$eq(int elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofInt $plus$plus$eq(TraversableOnce xs)
        {
            ofInt ofint1;
            if(xs instanceof WrappedArray.ofInt)
            {
                WrappedArray.ofInt ofint = (WrappedArray.ofInt)xs;
                ensureSize(size() + ofint.length());
                Array$.MODULE$.copy(ofint.array(), 0, elems(), size(), ofint.length());
                size_$eq(size() + ofint.length());
                ofint1 = this;
            } else
            {
                ofint1 = (ofInt)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofint1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public int[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofInt)
            {
                ofInt ofint = (ofInt)other;
                flag = size() == ofint.size() && elems() == ofint.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofInt";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToInt(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToInt(elem));
        }

        private int elems[];
        private int capacity;
        private int size;

        public ofInt()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofByte extends ArrayBuilder
    {

        private byte[] elems()
        {
            return elems;
        }

        private void elems_$eq(byte x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private byte[] mkArray(int size)
        {
            byte newelems[] = new byte[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofByte $plus$eq(byte elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofByte $plus$plus$eq(TraversableOnce xs)
        {
            ofByte ofbyte1;
            if(xs instanceof WrappedArray.ofByte)
            {
                WrappedArray.ofByte ofbyte = (WrappedArray.ofByte)xs;
                ensureSize(size() + ofbyte.length());
                Array$.MODULE$.copy(ofbyte.array(), 0, elems(), size(), ofbyte.length());
                size_$eq(size() + ofbyte.length());
                ofbyte1 = this;
            } else
            {
                ofbyte1 = (ofByte)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofbyte1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public byte[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofByte)
            {
                ofByte ofbyte = (ofByte)other;
                flag = size() == ofbyte.size() && elems() == ofbyte.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofByte";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToByte(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToByte(elem));
        }

        private byte elems[];
        private int capacity;
        private int size;

        public ofByte()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofChar extends ArrayBuilder
    {

        private char[] elems()
        {
            return elems;
        }

        private void elems_$eq(char x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private char[] mkArray(int size)
        {
            char newelems[] = new char[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofChar $plus$eq(char elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofChar $plus$plus$eq(TraversableOnce xs)
        {
            ofChar ofchar1;
            if(xs instanceof WrappedArray.ofChar)
            {
                WrappedArray.ofChar ofchar = (WrappedArray.ofChar)xs;
                ensureSize(size() + ofchar.length());
                Array$.MODULE$.copy(ofchar.array(), 0, elems(), size(), ofchar.length());
                size_$eq(size() + ofchar.length());
                ofchar1 = this;
            } else
            {
                ofchar1 = (ofChar)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofchar1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public char[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofChar)
            {
                ofChar ofchar = (ofChar)other;
                flag = size() == ofchar.size() && elems() == ofchar.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofChar";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToChar(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToChar(elem));
        }

        private char elems[];
        private int capacity;
        private int size;

        public ofChar()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofLong extends ArrayBuilder
    {

        private long[] elems()
        {
            return elems;
        }

        private void elems_$eq(long x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private long[] mkArray(int size)
        {
            long newelems[] = new long[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofLong $plus$eq(long elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofLong $plus$plus$eq(TraversableOnce xs)
        {
            ofLong oflong1;
            if(xs instanceof WrappedArray.ofLong)
            {
                WrappedArray.ofLong oflong = (WrappedArray.ofLong)xs;
                ensureSize(size() + oflong.length());
                Array$.MODULE$.copy(oflong.array(), 0, elems(), size(), oflong.length());
                size_$eq(size() + oflong.length());
                oflong1 = this;
            } else
            {
                oflong1 = (ofLong)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return oflong1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public long[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofLong)
            {
                ofLong oflong = (ofLong)other;
                flag = size() == oflong.size() && elems() == oflong.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofLong";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToLong(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToLong(elem));
        }

        private long elems[];
        private int capacity;
        private int size;

        public ofLong()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofUnit extends ArrayBuilder
    {

        private BoxedUnit[] elems()
        {
            return elems;
        }

        private void elems_$eq(BoxedUnit x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private BoxedUnit[] mkArray(int size)
        {
            BoxedUnit newelems[] = new BoxedUnit[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofUnit $plus$eq(BoxedUnit elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofUnit $plus$plus$eq(TraversableOnce xs)
        {
            ofUnit ofunit1;
            if(xs instanceof WrappedArray.ofUnit)
            {
                WrappedArray.ofUnit ofunit = (WrappedArray.ofUnit)xs;
                ensureSize(size() + ofunit.length());
                Array$.MODULE$.copy(ofunit.array(), 0, elems(), size(), ofunit.length());
                size_$eq(size() + ofunit.length());
                ofunit1 = this;
            } else
            {
                ofunit1 = (ofUnit)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofunit1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public BoxedUnit[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofUnit)
            {
                ofUnit ofunit = (ofUnit)other;
                flag = size() == ofunit.size() && elems() == ofunit.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofUnit";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq((BoxedUnit)elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq((BoxedUnit)elem);
        }

        private BoxedUnit elems[];
        private int capacity;
        private int size;

        public ofUnit()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofShort extends ArrayBuilder
    {

        private short[] elems()
        {
            return elems;
        }

        private void elems_$eq(short x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private short[] mkArray(int size)
        {
            short newelems[] = new short[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofShort $plus$eq(short elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofShort $plus$plus$eq(TraversableOnce xs)
        {
            ofShort ofshort1;
            if(xs instanceof WrappedArray.ofShort)
            {
                WrappedArray.ofShort ofshort = (WrappedArray.ofShort)xs;
                ensureSize(size() + ofshort.length());
                Array$.MODULE$.copy(ofshort.array(), 0, elems(), size(), ofshort.length());
                size_$eq(size() + ofshort.length());
                ofshort1 = this;
            } else
            {
                ofshort1 = (ofShort)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofshort1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public short[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofShort)
            {
                ofShort ofshort = (ofShort)other;
                flag = size() == ofshort.size() && elems() == ofshort.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofShort";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToShort(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToShort(elem));
        }

        private short elems[];
        private int capacity;
        private int size;

        public ofShort()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofFloat extends ArrayBuilder
    {

        private float[] elems()
        {
            return elems;
        }

        private void elems_$eq(float x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private float[] mkArray(int size)
        {
            float newelems[] = new float[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofFloat $plus$eq(float elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofFloat $plus$plus$eq(TraversableOnce xs)
        {
            ofFloat offloat1;
            if(xs instanceof WrappedArray.ofFloat)
            {
                WrappedArray.ofFloat offloat = (WrappedArray.ofFloat)xs;
                ensureSize(size() + offloat.length());
                Array$.MODULE$.copy(offloat.array(), 0, elems(), size(), offloat.length());
                size_$eq(size() + offloat.length());
                offloat1 = this;
            } else
            {
                offloat1 = (ofFloat)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return offloat1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public float[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofFloat)
            {
                ofFloat offloat = (ofFloat)other;
                flag = size() == offloat.size() && elems() == offloat.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofFloat";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToFloat(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToFloat(elem));
        }

        private float elems[];
        private int capacity;
        private int size;

        public ofFloat()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofDouble extends ArrayBuilder
    {

        private double[] elems()
        {
            return elems;
        }

        private void elems_$eq(double x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private double[] mkArray(int size)
        {
            double newelems[] = new double[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofDouble $plus$eq(double elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofDouble $plus$plus$eq(TraversableOnce xs)
        {
            ofDouble ofdouble1;
            if(xs instanceof WrappedArray.ofDouble)
            {
                WrappedArray.ofDouble ofdouble = (WrappedArray.ofDouble)xs;
                ensureSize(size() + ofdouble.length());
                Array$.MODULE$.copy(ofdouble.array(), 0, elems(), size(), ofdouble.length());
                size_$eq(size() + ofdouble.length());
                ofdouble1 = this;
            } else
            {
                ofdouble1 = (ofDouble)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofdouble1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public double[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofDouble)
            {
                ofDouble ofdouble = (ofDouble)other;
                flag = size() == ofdouble.size() && elems() == ofdouble.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofDouble";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToDouble(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToDouble(elem));
        }

        private double elems[];
        private int capacity;
        private int size;

        public ofDouble()
        {
            capacity = 0;
            size = 0;
        }
    }

    public static class ofBoolean extends ArrayBuilder
    {

        private boolean[] elems()
        {
            return elems;
        }

        private void elems_$eq(boolean x$1[])
        {
            elems = x$1;
        }

        private int capacity()
        {
            return capacity;
        }

        private void capacity_$eq(int x$1)
        {
            capacity = x$1;
        }

        private int size()
        {
            return size;
        }

        private void size_$eq(int x$1)
        {
            size = x$1;
        }

        private boolean[] mkArray(int size)
        {
            boolean newelems[] = new boolean[size];
            if(size() > 0)
                Array$.MODULE$.copy(elems(), 0, newelems, 0, size());
            return newelems;
        }

        private void resize(int size)
        {
            elems_$eq(mkArray(size));
            capacity_$eq(size);
        }

        public void sizeHint(int size)
        {
            if(capacity() < size)
                resize(size);
        }

        private void ensureSize(int size)
        {
            if(capacity() < size || capacity() == 0)
            {
                int newsize;
                for(newsize = capacity() != 0 ? capacity() * 2 : 16; newsize < size; newsize *= 2);
                resize(newsize);
            }
        }

        public ofBoolean $plus$eq(boolean elem)
        {
            ensureSize(size() + 1);
            elems()[size()] = elem;
            size_$eq(size() + 1);
            return this;
        }

        public ofBoolean $plus$plus$eq(TraversableOnce xs)
        {
            ofBoolean ofboolean1;
            if(xs instanceof WrappedArray.ofBoolean)
            {
                WrappedArray.ofBoolean ofboolean = (WrappedArray.ofBoolean)xs;
                ensureSize(size() + ofboolean.length());
                Array$.MODULE$.copy(ofboolean.array(), 0, elems(), size(), ofboolean.length());
                size_$eq(size() + ofboolean.length());
                ofboolean1 = this;
            } else
            {
                ofboolean1 = (ofBoolean)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }
            return ofboolean1;
        }

        public void clear()
        {
            size_$eq(0);
        }

        public boolean[] result()
        {
            return capacity() == 0 || capacity() != size() ? mkArray(size()) : elems();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof ofBoolean)
            {
                ofBoolean ofboolean = (ofBoolean)other;
                flag = size() == ofboolean.size() && elems() == ofboolean.elems();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public String toString()
        {
            return "ArrayBuilder.ofBoolean";
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToBoolean(elem));
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(BoxesRunTime.unboxToBoolean(elem));
        }

        private boolean elems[];
        private int capacity;
        private int size;

        public ofBoolean()
        {
            capacity = 0;
            size = 0;
        }
    }


    public static ArrayBuilder make(ClassTag classtag)
    {
        return ArrayBuilder$.MODULE$.make(classtag);
    }

    public void sizeHint(int size)
    {
        Builder.class.sizeHint(this, size);
    }

    public void sizeHint(TraversableLike coll)
    {
        Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return Builder.class.mapResult(this, f);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public ArrayBuilder()
    {
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
    }
}
