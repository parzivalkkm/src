// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sorting.scala

package scala.util;

import scala.*;
import scala.collection.Seq;
import scala.math.*;
import scala.reflect.ClassTag;
import scala.runtime.*;

public final class Sorting$
{

    public void quickSort(double a[])
    {
        sort1(a, 0, a.length);
    }

    public void quickSort(Object a, Ordering evidence$1)
    {
        sort1(a, 0, ScalaRunTime$.MODULE$.array_length(a), evidence$1);
    }

    public void quickSort(int a[])
    {
        sort1(a, 0, a.length);
    }

    public void quickSort(float a[])
    {
        sort1(a, 0, a.length);
    }

    public void stableSort(Object a, ClassTag evidence$2, Ordering evidence$3)
    {
        Ordering ordering;
        stableSort(a, 0, ScalaRunTime$.MODULE$.array_length(a) - 1, evidence$2.newArray(ScalaRunTime$.MODULE$.array_length(a)), ((Function2) (new Serializable(ordering = Ordering$.MODULE$.apply(evidence$3)) {

            public final boolean apply(Object x, Object y)
            {
                return eta$0$1$1.lt(x, y);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToBoolean(apply(v1, v2));
            }

            public static final long serialVersionUID = 0L;
            private final Ordering eta$0$1$1;

            public 
            {
                this.eta$0$1$1 = eta$0$1$1;
                super();
            }
        }
)), evidence$2);
    }

    public void stableSort(Object a, Function2 f, ClassTag evidence$4)
    {
        stableSort(a, 0, ScalaRunTime$.MODULE$.array_length(a) - 1, evidence$4.newArray(ScalaRunTime$.MODULE$.array_length(a)), f, evidence$4);
    }

    public Object stableSort(Seq a, Function2 f, ClassTag evidence$5)
    {
        Object ret = a.toArray(evidence$5);
        stableSort(ret, f, evidence$5);
        return ret;
    }

    public Object stableSort(Seq a, ClassTag evidence$6, Ordering evidence$7)
    {
        Ordering ordering;
        return stableSort(a, ((Function2) (new Serializable(ordering = Ordering$.MODULE$.apply(evidence$7)) {

            public final boolean apply(Object x, Object y)
            {
                return eta$0$2$1.lt(x, y);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToBoolean(apply(v1, v2));
            }

            public static final long serialVersionUID = 0L;
            private final Ordering eta$0$2$1;

            public 
            {
                this.eta$0$2$1 = eta$0$2$1;
                super();
            }
        }
)), evidence$6);
    }

    public Object stableSort(Seq a, Function1 f, ClassTag evidence$8, Ordering evidence$9)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return stableSort(a, (ClassTag)evidence$8, Ordering$.MODULE$.apply(evidence$9).on(f));
    }

    private void sort1(Object x, int off, int len, Ordering evidence$10)
    {
        Ordering ord = Ordering$.MODULE$.apply(evidence$10);
        sort2$1(off, len, x, ord);
    }

    private void sort1(int x[], int off, int len)
    {
        sort2$2(off, len, x);
    }

    private void sort1(double x[], int off, int len)
    {
        sort2$3(off, len, x);
    }

    private void sort1(float x[], int off, int len)
    {
        sort2$4(off, len, x);
    }

    private void stableSort(Object a, int lo, int hi, Object scratch, Function2 f, ClassTag evidence$11)
    {
        if(lo < hi)
        {
            int mid = (lo + hi) / 2;
            stableSort(a, lo, mid, scratch, f, evidence$11);
            stableSort(a, mid + 1, hi, scratch, f, evidence$11);
            int k = lo;
            int t_lo = lo;
            int t_hi = mid + 1;
            for(; k <= hi; k++)
                if(t_lo <= mid && (t_hi > hi || !BoxesRunTime.unboxToBoolean(f.apply(ScalaRunTime$.MODULE$.array_apply(a, t_hi), ScalaRunTime$.MODULE$.array_apply(a, t_lo)))))
                {
                    ScalaRunTime$.MODULE$.array_update(scratch, k, ScalaRunTime$.MODULE$.array_apply(a, t_lo));
                    t_lo++;
                } else
                {
                    ScalaRunTime$.MODULE$.array_update(scratch, k, ScalaRunTime$.MODULE$.array_apply(a, t_hi));
                    t_hi++;
                }

            for(k = lo; k <= hi; k++)
                ScalaRunTime$.MODULE$.array_update(a, k, ScalaRunTime$.MODULE$.array_apply(scratch, k));

        }
    }

    private final void swap$1(int a, int b, Object x$4)
    {
        Object t = ScalaRunTime$.MODULE$.array_apply(x$4, a);
        ScalaRunTime$.MODULE$.array_update(x$4, a, ScalaRunTime$.MODULE$.array_apply(x$4, b));
        ScalaRunTime$.MODULE$.array_update(x$4, b, t);
    }

    private final void vecswap$1(int _a, int _b, int n, Object x$4)
    {
        int a = _a;
        int b = _b;
        for(int i = 0; i < n;)
        {
            swap$1(a, b, x$4);
            i++;
            a++;
            b++;
        }

    }

    private final int med3$1(int a, int b, int c, Object x$4, Ordering ord$1)
    {
        return ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, a)).$less(ScalaRunTime$.MODULE$.array_apply(x$4, b)) ? ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, b)).$less(ScalaRunTime$.MODULE$.array_apply(x$4, c)) ? b : ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, a)).$less(ScalaRunTime$.MODULE$.array_apply(x$4, c)) ? c : a : ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, b)).$greater(ScalaRunTime$.MODULE$.array_apply(x$4, c)) ? b : ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, a)).$greater(ScalaRunTime$.MODULE$.array_apply(x$4, c)) ? c : a;
    }

    private final void sort2$1(int off, int len, Object x$4, Ordering ord$1)
    {
_L5:
        if(len >= 7) goto _L2; else goto _L1
_L1:
        for(int i = off; i < len + off; i++)
        {
            for(int j = i; j > off && ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, j - 1)).$greater(ScalaRunTime$.MODULE$.array_apply(x$4, j)); j--)
                swap$1(j, j - 1, x$4);

        }

          goto _L3
_L2:
        int a;
        Object v;
        int d;
        boolean done;
        int c;
        int b;
        int m = off + (len >> 1);
        if(len > 7)
        {
            int l = off;
            int n = (off + len) - 1;
            if(len > 40)
            {
                int s = len / 8;
                l = med3$1(off, off + s, off + 2 * s, x$4, ord$1);
                m = med3$1(m - s, m, m + s, x$4, ord$1);
                n = med3$1(n - 2 * s, n - s, n, x$4, ord$1);
            }
            m = med3$1(l, m, n, x$4, ord$1);
        }
        v = ScalaRunTime$.MODULE$.array_apply(x$4, m);
        a = off;
        b = off;
        c = (off + len) - 1;
        d = c;
        done = false;
_L6:
        int n;
        int s;
        if(!done)
            break MISSING_BLOCK_LABEL_355;
        n = off + len;
        s = package$.MODULE$.min(a - off, b - a);
        vecswap$1(off, b - s, s, x$4);
        s = package$.MODULE$.min(d - c, n - d - 1);
        vecswap$1(b, n - s, s, x$4);
        if((s = b - a) > 1)
            sort2$1(off, s, x$4, ord$1);
        if((s = d - c) <= 1) goto _L3; else goto _L4
_L4:
        len = s;
        off = n - s;
          goto _L5
_L3:
        return;
        for(; b <= c && ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, b)).$less$eq(v); b++)
        {
            Object obj;
            if((obj = ScalaRunTime$.MODULE$.array_apply(x$4, b)) != v ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, v) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, v) : obj.equals(v) : false : true)
            {
                swap$1(a, b, x$4);
                a++;
            }
        }

        for(; c >= b && ord$1.mkOrderingOps(ScalaRunTime$.MODULE$.array_apply(x$4, c)).$greater$eq(v); c--)
        {
            Object obj1;
            if((obj1 = ScalaRunTime$.MODULE$.array_apply(x$4, c)) != v ? obj1 != null ? (obj1 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj1, v) : (obj1 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj1, v) : obj1.equals(v) : false : true)
            {
                swap$1(c, d, x$4);
                d--;
            }
        }

        if(b > c)
        {
            done = true;
        } else
        {
            swap$1(b, c, x$4);
            c--;
            b++;
        }
          goto _L6
    }

    private final void swap$2(int a, int b, int x$3[])
    {
        int t = x$3[a];
        x$3[a] = x$3[b];
        x$3[b] = t;
    }

    private final void vecswap$2(int _a, int _b, int n, int x$3[])
    {
        int a = _a;
        int b = _b;
        for(int i = 0; i < n;)
        {
            swap$2(a, b, x$3);
            i++;
            a++;
            b++;
        }

    }

    private final int med3$2(int a, int b, int c, int x$3[])
    {
        return x$3[a] >= x$3[b] ? x$3[b] <= x$3[c] ? x$3[a] <= x$3[c] ? a : c : b : x$3[b] >= x$3[c] ? x$3[a] >= x$3[c] ? a : c : b;
    }

    private final void sort2$2(int off, int len, int x$3[])
    {
_L5:
        if(len >= 7) goto _L2; else goto _L1
_L1:
        for(int i = off; i < len + off; i++)
        {
            for(int j = i; j > off && x$3[j - 1] > x$3[j]; j--)
                swap$2(j, j - 1, x$3);

        }

          goto _L3
_L2:
        int a;
        int v;
        int d;
        boolean done;
        int c;
        int b;
        int m = off + (len >> 1);
        if(len > 7)
        {
            int l = off;
            int n = (off + len) - 1;
            if(len > 40)
            {
                int s = len / 8;
                l = med3$2(off, off + s, off + 2 * s, x$3);
                m = med3$2(m - s, m, m + s, x$3);
                n = med3$2(n - 2 * s, n - s, n, x$3);
            }
            m = med3$2(l, m, n, x$3);
        }
        v = x$3[m];
        a = off;
        b = off;
        c = (off + len) - 1;
        d = c;
        done = false;
_L6:
        int n;
        int s;
        if(!done)
            break MISSING_BLOCK_LABEL_320;
        n = off + len;
        s = package$.MODULE$.min(a - off, b - a);
        vecswap$2(off, b - s, s, x$3);
        s = package$.MODULE$.min(d - c, n - d - 1);
        vecswap$2(b, n - s, s, x$3);
        if((s = b - a) > 1)
            sort2$2(off, s, x$3);
        if((s = d - c) <= 1) goto _L3; else goto _L4
_L4:
        len = s;
        off = n - s;
          goto _L5
_L3:
        return;
        for(; b <= c && x$3[b] <= v; b++)
            if(x$3[b] == v)
            {
                swap$2(a, b, x$3);
                a++;
            }

        for(; c >= b && x$3[c] >= v; c--)
            if(x$3[c] == v)
            {
                swap$2(c, d, x$3);
                d--;
            }

        if(b > c)
        {
            done = true;
        } else
        {
            swap$2(b, c, x$3);
            c--;
            b++;
        }
          goto _L6
    }

    private final void swap$3(int a, int b, double x$2[])
    {
        double t = x$2[a];
        x$2[a] = x$2[b];
        x$2[b] = t;
    }

    private final void vecswap$3(int _a, int _b, int n, double x$2[])
    {
        int a = _a;
        int b = _b;
        for(int i = 0; i < n;)
        {
            swap$3(a, b, x$2);
            i++;
            a++;
            b++;
        }

    }

    private final int med3$3(int a, int b, int c, double x$2[])
    {
        double d = x$2[a];
        Predef$ predef$ = Predef$.MODULE$;
        int ab = (new RichDouble(d)).compare(BoxesRunTime.boxToDouble(x$2[b]));
        double d1 = x$2[b];
        Predef$ predef$1 = Predef$.MODULE$;
        int bc = (new RichDouble(d1)).compare(BoxesRunTime.boxToDouble(x$2[c]));
        double d2 = x$2[a];
        Predef$ predef$2 = Predef$.MODULE$;
        int ac = (new RichDouble(d2)).compare(BoxesRunTime.boxToDouble(x$2[c]));
        return ab >= 0 ? bc <= 0 ? ac <= 0 ? a : c : b : bc >= 0 ? ac >= 0 ? a : c : b;
    }

    private final void sort2$3(int off, int len, double x$2[])
    {
_L5:
        if(len >= 7) goto _L2; else goto _L1
_L1:
        for(int i = off; i < len + off; i++)
        {
            int j = i;
            do
            {
                if(j <= off)
                    break;
                double d1 = x$2[j - 1];
                Predef$ predef$ = Predef$.MODULE$;
                if((new RichDouble(d1)).compare(BoxesRunTime.boxToDouble(x$2[j])) <= 0)
                    break;
                swap$3(j, j - 1, x$2);
                j--;
            } while(true);
        }

          goto _L3
_L2:
        int a;
        int d;
        double v;
        boolean done;
        int c;
        int b;
        int m = off + (len >> 1);
        if(len > 7)
        {
            int l = off;
            int n = (off + len) - 1;
            if(len > 40)
            {
                int s = len / 8;
                l = med3$3(off, off + s, off + 2 * s, x$2);
                m = med3$3(m - s, m, m + s, x$2);
                n = med3$3(n - 2 * s, n - s, n, x$2);
            }
            m = med3$3(l, m, n, x$2);
        }
        v = x$2[m];
        a = off;
        b = off;
        c = (off + len) - 1;
        d = c;
        done = false;
_L6:
        int n;
        int s;
        if(!done)
            break MISSING_BLOCK_LABEL_345;
        n = off + len;
        s = package$.MODULE$.min(a - off, b - a);
        vecswap$3(off, b - s, s, x$2);
        s = package$.MODULE$.min(d - c, n - d - 1);
        vecswap$3(b, n - s, s, x$2);
        if((s = b - a) > 1)
            sort2$3(off, s, x$2);
        if((s = d - c) <= 1) goto _L3; else goto _L4
_L4:
        len = s;
        off = n - s;
          goto _L5
_L3:
        return;
        double d2 = x$2[b];
        Predef$ predef$1 = Predef$.MODULE$;
        int bv = (new RichDouble(d2)).compare(BoxesRunTime.boxToDouble(v));
        do
        {
            if(b > c || bv > 0)
                break;
            if(bv == 0)
            {
                swap$3(a, b, x$2);
                a++;
            }
            if(++b <= c)
            {
                double d3 = x$2[b];
                Predef$ predef$2 = Predef$.MODULE$;
                bv = (new RichDouble(d3)).compare(BoxesRunTime.boxToDouble(v));
            }
        } while(true);
        double d4 = x$2[c];
        Predef$ predef$3 = Predef$.MODULE$;
        int cv = (new RichDouble(d4)).compare(BoxesRunTime.boxToDouble(v));
        do
        {
            if(c < b || cv < 0)
                break;
            if(cv == 0)
            {
                swap$3(c, d, x$2);
                d--;
            }
            if(--c >= b)
            {
                double d5 = x$2[c];
                Predef$ predef$4 = Predef$.MODULE$;
                cv = (new RichDouble(d5)).compare(BoxesRunTime.boxToDouble(v));
            }
        } while(true);
        if(b > c)
        {
            done = true;
        } else
        {
            swap$3(b, c, x$2);
            c--;
            b++;
        }
          goto _L6
    }

    private final void swap$4(int a, int b, float x$1[])
    {
        float t = x$1[a];
        x$1[a] = x$1[b];
        x$1[b] = t;
    }

    private final void vecswap$4(int _a, int _b, int n, float x$1[])
    {
        int a = _a;
        int b = _b;
        for(int i = 0; i < n;)
        {
            swap$4(a, b, x$1);
            i++;
            a++;
            b++;
        }

    }

    private final int med3$4(int a, int b, int c, float x$1[])
    {
        float f = x$1[a];
        Predef$ predef$ = Predef$.MODULE$;
        int ab = (new RichFloat(f)).compare(BoxesRunTime.boxToFloat(x$1[b]));
        float f1 = x$1[b];
        Predef$ predef$1 = Predef$.MODULE$;
        int bc = (new RichFloat(f1)).compare(BoxesRunTime.boxToFloat(x$1[c]));
        float f2 = x$1[a];
        Predef$ predef$2 = Predef$.MODULE$;
        int ac = (new RichFloat(f2)).compare(BoxesRunTime.boxToFloat(x$1[c]));
        return ab >= 0 ? bc <= 0 ? ac <= 0 ? a : c : b : bc >= 0 ? ac >= 0 ? a : c : b;
    }

    private final void sort2$4(int off, int len, float x$1[])
    {
_L5:
        if(len >= 7) goto _L2; else goto _L1
_L1:
        for(int i = off; i < len + off; i++)
        {
            int j = i;
            do
            {
                if(j <= off)
                    break;
                float f = x$1[j - 1];
                Predef$ predef$ = Predef$.MODULE$;
                if((new RichFloat(f)).compare(BoxesRunTime.boxToFloat(x$1[j])) <= 0)
                    break;
                swap$4(j, j - 1, x$1);
                j--;
            } while(true);
        }

          goto _L3
_L2:
        int a;
        int d;
        float v;
        boolean done;
        int c;
        int b;
        int m = off + (len >> 1);
        if(len > 7)
        {
            int l = off;
            int n = (off + len) - 1;
            if(len > 40)
            {
                int s = len / 8;
                l = med3$4(off, off + s, off + 2 * s, x$1);
                m = med3$4(m - s, m, m + s, x$1);
                n = med3$4(n - 2 * s, n - s, n, x$1);
            }
            m = med3$4(l, m, n, x$1);
        }
        v = x$1[m];
        a = off;
        b = off;
        c = (off + len) - 1;
        d = c;
        done = false;
_L6:
        int n;
        int s;
        if(!done)
            break MISSING_BLOCK_LABEL_345;
        n = off + len;
        s = package$.MODULE$.min(a - off, b - a);
        vecswap$4(off, b - s, s, x$1);
        s = package$.MODULE$.min(d - c, n - d - 1);
        vecswap$4(b, n - s, s, x$1);
        if((s = b - a) > 1)
            sort2$4(off, s, x$1);
        if((s = d - c) <= 1) goto _L3; else goto _L4
_L4:
        len = s;
        off = n - s;
          goto _L5
_L3:
        return;
        float f1 = x$1[b];
        Predef$ predef$1 = Predef$.MODULE$;
        int bv = (new RichFloat(f1)).compare(BoxesRunTime.boxToFloat(v));
        do
        {
            if(b > c || bv > 0)
                break;
            if(bv == 0)
            {
                swap$4(a, b, x$1);
                a++;
            }
            if(++b <= c)
            {
                float f2 = x$1[b];
                Predef$ predef$2 = Predef$.MODULE$;
                bv = (new RichFloat(f2)).compare(BoxesRunTime.boxToFloat(v));
            }
        } while(true);
        float f3 = x$1[c];
        Predef$ predef$3 = Predef$.MODULE$;
        int cv = (new RichFloat(f3)).compare(BoxesRunTime.boxToFloat(v));
        do
        {
            if(c < b || cv < 0)
                break;
            if(cv == 0)
            {
                swap$4(c, d, x$1);
                d--;
            }
            if(--c >= b)
            {
                float f4 = x$1[c];
                Predef$ predef$4 = Predef$.MODULE$;
                cv = (new RichFloat(f4)).compare(BoxesRunTime.boxToFloat(v));
            }
        } while(true);
        if(b > c)
        {
            done = true;
        } else
        {
            swap$4(b, c, x$1);
            c--;
            b++;
        }
          goto _L6
    }

    private Sorting$()
    {
    }

    public static final Sorting$ MODULE$ = this;

    static 
    {
        new Sorting$();
    }
}
