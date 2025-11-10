// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.esotericsoftware.asm;


// Referenced classes of package com.esotericsoftware.asm:
//            AnnotationVisitor, ClassWriter, ByteVector, Item, 
//            Type, TypePath

final class AnnotationWriter extends AnnotationVisitor
{

    AnnotationWriter(ClassWriter classwriter, boolean flag, ByteVector bytevector, ByteVector bytevector1, int i)
    {
        super(0x50000);
        a = classwriter;
        c = flag;
        d = bytevector;
        e = bytevector1;
        f = i;
    }

    public void visit(String s, Object obj)
    {
        b++;
        if(c)
            d.putShort(a.newUTF8(s));
        if(obj instanceof String)
            d.b(115, a.newUTF8((String)obj));
        else
        if(obj instanceof Byte)
            d.b(66, a.a(((Byte)obj).byteValue()).a);
        else
        if(obj instanceof Boolean)
        {
            int i = ((Boolean)obj).booleanValue() ? 1 : 0;
            d.b(90, a.a(i).a);
        } else
        if(obj instanceof Character)
            d.b(67, a.a(((Character)obj).charValue()).a);
        else
        if(obj instanceof Short)
            d.b(83, a.a(((Short)obj).shortValue()).a);
        else
        if(obj instanceof Type)
            d.b(99, a.newUTF8(((Type)obj).getDescriptor()));
        else
        if(obj instanceof byte[])
        {
            byte abyte0[] = (byte[])(byte[])obj;
            d.b(91, abyte0.length);
            for(int j = 0; j < abyte0.length; j++)
                d.b(66, a.a(abyte0[j]).a);

        } else
        if(obj instanceof boolean[])
        {
            boolean aflag[] = (boolean[])(boolean[])obj;
            d.b(91, aflag.length);
            for(int k = 0; k < aflag.length; k++)
                d.b(90, a.a(aflag[k] ? 1 : 0).a);

        } else
        if(obj instanceof short[])
        {
            short aword0[] = (short[])(short[])obj;
            d.b(91, aword0.length);
            for(int l = 0; l < aword0.length; l++)
                d.b(83, a.a(aword0[l]).a);

        } else
        if(obj instanceof char[])
        {
            char ac[] = (char[])(char[])obj;
            d.b(91, ac.length);
            for(int i1 = 0; i1 < ac.length; i1++)
                d.b(67, a.a(ac[i1]).a);

        } else
        if(obj instanceof int[])
        {
            int ai[] = (int[])(int[])obj;
            d.b(91, ai.length);
            for(int j1 = 0; j1 < ai.length; j1++)
                d.b(73, a.a(ai[j1]).a);

        } else
        if(obj instanceof long[])
        {
            long al[] = (long[])(long[])obj;
            d.b(91, al.length);
            for(int k1 = 0; k1 < al.length; k1++)
                d.b(74, a.a(al[k1]).a);

        } else
        if(obj instanceof float[])
        {
            float af[] = (float[])(float[])obj;
            d.b(91, af.length);
            for(int l1 = 0; l1 < af.length; l1++)
                d.b(70, a.a(af[l1]).a);

        } else
        if(obj instanceof double[])
        {
            double ad[] = (double[])(double[])obj;
            d.b(91, ad.length);
            for(int i2 = 0; i2 < ad.length; i2++)
                d.b(68, a.a(ad[i2]).a);

        } else
        {
            Item item = a.a(obj);
            d.b(".s.IFJDCS".charAt(item.b), item.a);
        }
    }

    public void visitEnum(String s, String s1, String s2)
    {
        b++;
        if(c)
            d.putShort(a.newUTF8(s));
        d.b(101, a.newUTF8(s1)).putShort(a.newUTF8(s2));
    }

    public AnnotationVisitor visitAnnotation(String s, String s1)
    {
        b++;
        if(c)
            d.putShort(a.newUTF8(s));
        d.b(64, a.newUTF8(s1)).putShort(0);
        return new AnnotationWriter(a, true, d, d, d.b - 2);
    }

    public AnnotationVisitor visitArray(String s)
    {
        b++;
        if(c)
            d.putShort(a.newUTF8(s));
        d.b(91, 0);
        return new AnnotationWriter(a, false, d, d, d.b - 2);
    }

    public void visitEnd()
    {
        if(e != null)
        {
            byte abyte0[] = e.a;
            abyte0[f] = (byte)(b >>> 8);
            abyte0[f + 1] = (byte)b;
        }
    }

    int a()
    {
        int i = 0;
        for(AnnotationWriter annotationwriter = this; annotationwriter != null; annotationwriter = annotationwriter.g)
            i += annotationwriter.d.b;

        return i;
    }

    void a(ByteVector bytevector)
    {
        int i = 0;
        int j = 2;
        AnnotationWriter annotationwriter = this;
        AnnotationWriter annotationwriter2 = null;
        for(; annotationwriter != null; annotationwriter = annotationwriter.g)
        {
            i++;
            j += annotationwriter.d.b;
            annotationwriter.visitEnd();
            annotationwriter.h = annotationwriter2;
            annotationwriter2 = annotationwriter;
        }

        bytevector.putInt(j);
        bytevector.putShort(i);
        for(AnnotationWriter annotationwriter1 = annotationwriter2; annotationwriter1 != null; annotationwriter1 = annotationwriter1.h)
            bytevector.putByteArray(annotationwriter1.d.a, 0, annotationwriter1.d.b);

    }

    static void a(AnnotationWriter aannotationwriter[], int i, ByteVector bytevector)
    {
        int j = 1 + 2 * (aannotationwriter.length - i);
        for(int k = i; k < aannotationwriter.length; k++)
            j += aannotationwriter[k] != null ? aannotationwriter[k].a() : 0;

        bytevector.putInt(j).putByte(aannotationwriter.length - i);
        for(int l = i; l < aannotationwriter.length; l++)
        {
            AnnotationWriter annotationwriter = aannotationwriter[l];
            AnnotationWriter annotationwriter2 = null;
            int i1 = 0;
            for(; annotationwriter != null; annotationwriter = annotationwriter.g)
            {
                i1++;
                annotationwriter.visitEnd();
                annotationwriter.h = annotationwriter2;
                annotationwriter2 = annotationwriter;
            }

            bytevector.putShort(i1);
            for(AnnotationWriter annotationwriter1 = annotationwriter2; annotationwriter1 != null; annotationwriter1 = annotationwriter1.h)
                bytevector.putByteArray(annotationwriter1.d.a, 0, annotationwriter1.d.b);

        }

    }

    static void a(int i, TypePath typepath, ByteVector bytevector)
    {
        switch(i >>> 24)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 22: // '\026'
            bytevector.putShort(i >>> 16);
            break;

        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
            bytevector.putByte(i >>> 24);
            break;

        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
            bytevector.putInt(i);
            break;

        default:
            bytevector.b(i >>> 24, (i & 0xffff00) >> 8);
            break;
        }
        if(typepath == null)
        {
            bytevector.putByte(0);
        } else
        {
            int j = typepath.a[typepath.b] * 2 + 1;
            bytevector.putByteArray(typepath.a, typepath.b, j);
        }
    }

    private final ClassWriter a;
    private int b;
    private final boolean c;
    private final ByteVector d;
    private final ByteVector e;
    private final int f;
    AnnotationWriter g;
    AnnotationWriter h;
}
