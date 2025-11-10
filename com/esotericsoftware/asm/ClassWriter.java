// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.esotericsoftware.asm;


// Referenced classes of package com.esotericsoftware.asm:
//            ClassVisitor, ByteVector, Item, ClassReader, 
//            AnnotationWriter, Attribute, FieldWriter, MethodWriter, 
//            Type, Handle, AnnotationVisitor, TypePath, 
//            FieldVisitor, MethodVisitor

public class ClassWriter extends ClassVisitor
{

    public ClassWriter(int i1)
    {
        super(0x50000);
        c = 1;
        d = new ByteVector();
        e = new Item[256];
        f = (int)(0.75D * (double)e.length);
        g = new Item();
        h = new Item();
        i = new Item();
        j = new Item();
        K = (i1 & 1) != 0;
        J = (i1 & 2) != 0;
    }

    public ClassWriter(ClassReader classreader, int i1)
    {
        this(i1);
        classreader.a(this);
        M = classreader;
    }

    public final void visit(int i1, int j1, String s1, String s2, String s3, String as[])
    {
        b = i1;
        k = j1;
        l = newClass(s1);
        I = s1;
        if(s2 != null)
            m = newUTF8(s2);
        n = s3 != null ? newClass(s3) : 0;
        if(as != null && as.length > 0)
        {
            o = as.length;
            p = new int[o];
            for(int k1 = 0; k1 < o; k1++)
                p[k1] = newClass(as[k1]);

        }
    }

    public final void visitSource(String s1, String s2)
    {
        if(s1 != null)
            q = newUTF8(s1);
        if(s2 != null)
            r = (new ByteVector()).c(s2, 0, 0x7fffffff);
    }

    public final void visitOuterClass(String s1, String s2, String s3)
    {
        s = newClass(s1);
        if(s2 != null && s3 != null)
            t = newNameType(s2, s3);
    }

    public final AnnotationVisitor visitAnnotation(String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        bytevector.putShort(newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(this, true, bytevector, bytevector, 2);
        if(flag)
        {
            annotationwriter.g = u;
            u = annotationwriter;
        } else
        {
            annotationwriter.g = v;
            v = annotationwriter;
        }
        return annotationwriter;
    }

    public final AnnotationVisitor visitTypeAnnotation(int i1, TypePath typepath, String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        AnnotationWriter.a(i1, typepath, bytevector);
        bytevector.putShort(newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(this, true, bytevector, bytevector, bytevector.b - 2);
        if(flag)
        {
            annotationwriter.g = N;
            N = annotationwriter;
        } else
        {
            annotationwriter.g = O;
            O = annotationwriter;
        }
        return annotationwriter;
    }

    public final void visitAttribute(Attribute attribute)
    {
        attribute.a = w;
        w = attribute;
    }

    public final void visitInnerClass(String s1, String s2, String s3, int i1)
    {
        if(y == null)
            y = new ByteVector();
        Item item = a(s1);
        if(item.c == 0)
        {
            x++;
            y.putShort(item.a);
            y.putShort(s2 != null ? newClass(s2) : 0);
            y.putShort(s3 != null ? newUTF8(s3) : 0);
            y.putShort(i1);
            item.c = x;
        }
    }

    public final FieldVisitor visitField(int i1, String s1, String s2, String s3, Object obj)
    {
        return new FieldWriter(this, i1, s1, s2, s3, obj);
    }

    public final MethodVisitor visitMethod(int i1, String s1, String s2, String s3, String as[])
    {
        return new MethodWriter(this, i1, s1, s2, s3, as, K, J);
    }

    public final void visitEnd()
    {
    }

    public byte[] toByteArray()
    {
        if(c > 65535)
            throw new RuntimeException("Class file too large!");
        int i1 = 24 + 2 * o;
        int j1 = 0;
        for(FieldWriter fieldwriter = B; fieldwriter != null; fieldwriter = (FieldWriter)fieldwriter.fv)
        {
            j1++;
            i1 += fieldwriter.a();
        }

        int k1 = 0;
        for(MethodWriter methodwriter = D; methodwriter != null; methodwriter = (MethodWriter)methodwriter.mv)
        {
            k1++;
            i1 += methodwriter.a();
        }

        int l1 = 0;
        if(A != null)
        {
            l1++;
            i1 += 8 + A.b;
            newUTF8("BootstrapMethods");
        }
        if(m != 0)
        {
            l1++;
            i1 += 8;
            newUTF8("Signature");
        }
        if(q != 0)
        {
            l1++;
            i1 += 8;
            newUTF8("SourceFile");
        }
        if(r != null)
        {
            l1++;
            i1 += r.b + 6;
            newUTF8("SourceDebugExtension");
        }
        if(s != 0)
        {
            l1++;
            i1 += 10;
            newUTF8("EnclosingMethod");
        }
        if((k & 0x20000) != 0)
        {
            l1++;
            i1 += 6;
            newUTF8("Deprecated");
        }
        if((k & 0x1000) != 0 && ((b & 0xffff) < 49 || (k & 0x40000) != 0))
        {
            l1++;
            i1 += 6;
            newUTF8("Synthetic");
        }
        if(y != null)
        {
            l1++;
            i1 += 8 + y.b;
            newUTF8("InnerClasses");
        }
        if(u != null)
        {
            l1++;
            i1 += 8 + u.a();
            newUTF8("RuntimeVisibleAnnotations");
        }
        if(v != null)
        {
            l1++;
            i1 += 8 + v.a();
            newUTF8("RuntimeInvisibleAnnotations");
        }
        if(N != null)
        {
            l1++;
            i1 += 8 + N.a();
            newUTF8("RuntimeVisibleTypeAnnotations");
        }
        if(O != null)
        {
            l1++;
            i1 += 8 + O.a();
            newUTF8("RuntimeInvisibleTypeAnnotations");
        }
        if(w != null)
        {
            l1 += w.a();
            i1 += w.a(this, null, 0, -1, -1);
        }
        i1 += d.b;
        ByteVector bytevector = new ByteVector(i1);
        bytevector.putInt(0xcafebabe).putInt(b);
        bytevector.putShort(c).putByteArray(d.a, 0, d.b);
        int i2 = 0x60000 | (k & 0x40000) / 64;
        bytevector.putShort(k & ~i2).putShort(l).putShort(n);
        bytevector.putShort(o);
        for(int j2 = 0; j2 < o; j2++)
            bytevector.putShort(p[j2]);

        bytevector.putShort(j1);
        for(FieldWriter fieldwriter1 = B; fieldwriter1 != null; fieldwriter1 = (FieldWriter)fieldwriter1.fv)
            fieldwriter1.a(bytevector);

        bytevector.putShort(k1);
        for(MethodWriter methodwriter1 = D; methodwriter1 != null; methodwriter1 = (MethodWriter)methodwriter1.mv)
            methodwriter1.a(bytevector);

        bytevector.putShort(l1);
        if(A != null)
        {
            bytevector.putShort(newUTF8("BootstrapMethods"));
            bytevector.putInt(A.b + 2).putShort(z);
            bytevector.putByteArray(A.a, 0, A.b);
        }
        if(m != 0)
            bytevector.putShort(newUTF8("Signature")).putInt(2).putShort(m);
        if(q != 0)
            bytevector.putShort(newUTF8("SourceFile")).putInt(2).putShort(q);
        if(r != null)
        {
            int k2 = r.b;
            bytevector.putShort(newUTF8("SourceDebugExtension")).putInt(k2);
            bytevector.putByteArray(r.a, 0, k2);
        }
        if(s != 0)
        {
            bytevector.putShort(newUTF8("EnclosingMethod")).putInt(4);
            bytevector.putShort(s).putShort(t);
        }
        if((k & 0x20000) != 0)
            bytevector.putShort(newUTF8("Deprecated")).putInt(0);
        if((k & 0x1000) != 0 && ((b & 0xffff) < 49 || (k & 0x40000) != 0))
            bytevector.putShort(newUTF8("Synthetic")).putInt(0);
        if(y != null)
        {
            bytevector.putShort(newUTF8("InnerClasses"));
            bytevector.putInt(y.b + 2).putShort(x);
            bytevector.putByteArray(y.a, 0, y.b);
        }
        if(u != null)
        {
            bytevector.putShort(newUTF8("RuntimeVisibleAnnotations"));
            u.a(bytevector);
        }
        if(v != null)
        {
            bytevector.putShort(newUTF8("RuntimeInvisibleAnnotations"));
            v.a(bytevector);
        }
        if(N != null)
        {
            bytevector.putShort(newUTF8("RuntimeVisibleTypeAnnotations"));
            N.a(bytevector);
        }
        if(O != null)
        {
            bytevector.putShort(newUTF8("RuntimeInvisibleTypeAnnotations"));
            O.a(bytevector);
        }
        if(w != null)
            w.a(this, null, 0, -1, -1, bytevector);
        if(L)
        {
            u = null;
            v = null;
            w = null;
            x = 0;
            y = null;
            z = 0;
            A = null;
            B = null;
            C = null;
            D = null;
            E = null;
            K = false;
            J = true;
            L = false;
            (new ClassReader(bytevector.a)).accept(this, 4);
            return toByteArray();
        } else
        {
            return bytevector.a;
        }
    }

    Item a(Object obj)
    {
        if(obj instanceof Integer)
        {
            int i1 = ((Integer)obj).intValue();
            return a(i1);
        }
        if(obj instanceof Byte)
        {
            int j1 = ((Byte)obj).intValue();
            return a(j1);
        }
        if(obj instanceof Character)
        {
            char c1 = ((Character)obj).charValue();
            return a(c1);
        }
        if(obj instanceof Short)
        {
            int k1 = ((Short)obj).intValue();
            return a(k1);
        }
        if(obj instanceof Boolean)
        {
            int l1 = ((Boolean)obj).booleanValue() ? 1 : 0;
            return a(l1);
        }
        if(obj instanceof Float)
        {
            float f1 = ((Float)obj).floatValue();
            return a(f1);
        }
        if(obj instanceof Long)
        {
            long l2 = ((Long)obj).longValue();
            return a(l2);
        }
        if(obj instanceof Double)
        {
            double d1 = ((Double)obj).doubleValue();
            return a(d1);
        }
        if(obj instanceof String)
            return b((String)obj);
        if(obj instanceof Type)
        {
            Type type = (Type)obj;
            int i2 = type.getSort();
            if(i2 == 10)
                return a(type.getInternalName());
            if(i2 == 11)
                return c(type.getDescriptor());
            else
                return a(type.getDescriptor());
        }
        if(obj instanceof Handle)
        {
            Handle handle = (Handle)obj;
            return a(handle.a, handle.b, handle.c, handle.d, handle.e);
        } else
        {
            throw new IllegalArgumentException("value " + obj);
        }
    }

    public int newConst(Object obj)
    {
        return a(obj).a;
    }

    public int newUTF8(String s1)
    {
        g.a(1, s1, null, null);
        Item item = a(g);
        if(item == null)
        {
            d.putByte(1).putUTF8(s1);
            item = new Item(c++, g);
            b(item);
        }
        return item.a;
    }

    Item a(String s1)
    {
        h.a(7, s1, null, null);
        Item item = a(h);
        if(item == null)
        {
            d.b(7, newUTF8(s1));
            item = new Item(c++, h);
            b(item);
        }
        return item;
    }

    public int newClass(String s1)
    {
        return a(s1).a;
    }

    Item c(String s1)
    {
        h.a(16, s1, null, null);
        Item item = a(h);
        if(item == null)
        {
            d.b(16, newUTF8(s1));
            item = new Item(c++, h);
            b(item);
        }
        return item;
    }

    public int newMethodType(String s1)
    {
        return c(s1).a;
    }

    Item a(int i1, String s1, String s2, String s3, boolean flag)
    {
        j.a(20 + i1, s1, s2, s3);
        Item item = a(j);
        if(item == null)
        {
            if(i1 <= 4)
                b(15, i1, newField(s1, s2, s3));
            else
                b(15, i1, newMethod(s1, s2, s3, flag));
            item = new Item(c++, j);
            b(item);
        }
        return item;
    }

    /**
     * @deprecated Method newHandle is deprecated
     */

    public int newHandle(int i1, String s1, String s2, String s3)
    {
        return newHandle(i1, s1, s2, s3, i1 == 9);
    }

    public int newHandle(int i1, String s1, String s2, String s3, boolean flag)
    {
        return a(i1, s1, s2, s3, flag).a;
    }

    transient Item a(String s1, String s2, Handle handle, Object aobj[])
    {
        ByteVector bytevector = A;
        if(bytevector == null)
            bytevector = A = new ByteVector();
        int i1 = bytevector.b;
        int j1 = handle.hashCode();
        bytevector.putShort(newHandle(handle.a, handle.b, handle.c, handle.d, handle.isInterface()));
        int k1 = aobj.length;
        bytevector.putShort(k1);
        for(int l1 = 0; l1 < k1; l1++)
        {
            Object obj = aobj[l1];
            j1 ^= obj.hashCode();
            bytevector.putShort(newConst(obj));
        }

        byte abyte0[] = bytevector.a;
        int i2 = 2 + k1 << 1;
        j1 &= 0x7fffffff;
        Item item = e[j1 % e.length];
label0:
        do
        {
            if(item != null)
            {
                if(item.b != 33 || item.j != j1)
                {
                    item = item.k;
                    continue;
                }
                int j2 = item.c;
                int l2 = 0;
                do
                {
                    if(l2 >= i2)
                        break;
                    if(abyte0[i1 + l2] != abyte0[j2 + l2])
                    {
                        item = item.k;
                        continue label0;
                    }
                    l2++;
                } while(true);
            }
            int k2;
            if(item != null)
            {
                k2 = item.a;
                bytevector.b = i1;
            } else
            {
                k2 = z++;
                item = new Item(k2);
                item.a(i1, j1);
                b(item);
            }
            i.a(s1, s2, k2);
            item = a(i);
            if(item == null)
            {
                a(18, k2, newNameType(s1, s2));
                item = new Item(c++, i);
                b(item);
            }
            return item;
        } while(true);
    }

    public transient int newInvokeDynamic(String s1, String s2, Handle handle, Object aobj[])
    {
        return a(s1, s2, handle, aobj).a;
    }

    Item a(String s1, String s2, String s3)
    {
        i.a(9, s1, s2, s3);
        Item item = a(i);
        if(item == null)
        {
            a(9, newClass(s1), newNameType(s2, s3));
            item = new Item(c++, i);
            b(item);
        }
        return item;
    }

    public int newField(String s1, String s2, String s3)
    {
        return a(s1, s2, s3).a;
    }

    Item a(String s1, String s2, String s3, boolean flag)
    {
        byte byte0 = ((byte)(flag ? 11 : 10));
        i.a(byte0, s1, s2, s3);
        Item item = a(i);
        if(item == null)
        {
            a(byte0, newClass(s1), newNameType(s2, s3));
            item = new Item(c++, i);
            b(item);
        }
        return item;
    }

    public int newMethod(String s1, String s2, String s3, boolean flag)
    {
        return a(s1, s2, s3, flag).a;
    }

    Item a(int i1)
    {
        g.a(i1);
        Item item = a(g);
        if(item == null)
        {
            d.putByte(3).putInt(i1);
            item = new Item(c++, g);
            b(item);
        }
        return item;
    }

    Item a(float f1)
    {
        g.a(f1);
        Item item = a(g);
        if(item == null)
        {
            d.putByte(4).putInt(g.c);
            item = new Item(c++, g);
            b(item);
        }
        return item;
    }

    Item a(long l1)
    {
        g.a(l1);
        Item item = a(g);
        if(item == null)
        {
            d.putByte(5).putLong(l1);
            item = new Item(c, g);
            c += 2;
            b(item);
        }
        return item;
    }

    Item a(double d1)
    {
        g.a(d1);
        Item item = a(g);
        if(item == null)
        {
            d.putByte(6).putLong(g.d);
            item = new Item(c, g);
            c += 2;
            b(item);
        }
        return item;
    }

    private Item b(String s1)
    {
        h.a(8, s1, null, null);
        Item item = a(h);
        if(item == null)
        {
            d.b(8, newUTF8(s1));
            item = new Item(c++, h);
            b(item);
        }
        return item;
    }

    public int newNameType(String s1, String s2)
    {
        return a(s1, s2).a;
    }

    Item a(String s1, String s2)
    {
        h.a(12, s1, s2, null);
        Item item = a(h);
        if(item == null)
        {
            a(12, newUTF8(s1), newUTF8(s2));
            item = new Item(c++, h);
            b(item);
        }
        return item;
    }

    int c(String s1)
    {
        g.a(30, s1, null, null);
        Item item = a(g);
        if(item == null)
            item = c(g);
        return item.a;
    }

    int a(String s1, int i1)
    {
        g.b = 31;
        g.c = i1;
        g.g = s1;
        g.j = 0x7fffffff & 31 + s1.hashCode() + i1;
        Item item = a(g);
        if(item == null)
            item = c(g);
        return item.a;
    }

    private Item c(Item item)
    {
        G++;
        Item item1 = new Item(G, g);
        b(item1);
        if(H == null)
            H = new Item[16];
        if(G == H.length)
        {
            Item aitem[] = new Item[2 * H.length];
            System.arraycopy(H, 0, aitem, 0, H.length);
            H = aitem;
        }
        H[G] = item1;
        return item1;
    }

    int a(int i1, int j1)
    {
        h.b = 32;
        h.d = (long)i1 | (long)j1 << 32;
        h.j = 0x7fffffff & 32 + i1 + j1;
        Item item = a(h);
        if(item == null)
        {
            String s1 = H[i1].g;
            String s2 = H[j1].g;
            h.c = c(getCommonSuperClass(s1, s2));
            item = new Item(0, h);
            b(item);
        }
        return item.c;
    }

    protected String getCommonSuperClass(String s1, String s2)
    {
        ClassLoader classloader = getClass().getClassLoader();
        Class class1;
        Class class2;
        try
        {
            class1 = Class.forName(s1.replace('/', '.'), false, classloader);
            class2 = Class.forName(s2.replace('/', '.'), false, classloader);
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.toString());
        }
        if(class1.isAssignableFrom(class2))
            return s1;
        if(class2.isAssignableFrom(class1))
            return s2;
        if(class1.isInterface() || class2.isInterface())
            return "java/lang/Object";
        do
            class1 = class1.getSuperclass();
        while(!class1.isAssignableFrom(class2));
        return class1.getName().replace('.', '/');
    }

    private Item a(Item item)
    {
        Item item1;
        for(item1 = e[item.j % e.length]; item1 != null && (item1.b != item.b || !item.a(item1)); item1 = item1.k);
        return item1;
    }

    private void b(Item item)
    {
        if(c + G > f)
        {
            int i1 = e.length;
            int k1 = i1 * 2 + 1;
            Item aitem[] = new Item[k1];
            for(int l1 = i1 - 1; l1 >= 0; l1--)
            {
                Item item2;
                for(Item item1 = e[l1]; item1 != null; item1 = item2)
                {
                    int i2 = item1.j % aitem.length;
                    item2 = item1.k;
                    item1.k = aitem[i2];
                    aitem[i2] = item1;
                }

            }

            e = aitem;
            f = (int)((double)k1 * 0.75D);
        }
        int j1 = item.j % e.length;
        item.k = e[j1];
        e[j1] = item;
    }

    private void a(int i1, int j1, int k1)
    {
        d.b(i1, j1).putShort(k1);
    }

    private void b(int i1, int j1, int k1)
    {
        d.a(i1, j1).putShort(k1);
    }

    static void _clinit_()
    {
    }

    public static final int COMPUTE_MAXS = 1;
    public static final int COMPUTE_FRAMES = 2;
    static final byte a[];
    ClassReader M;
    int b;
    int c;
    final ByteVector d;
    Item e[];
    int f;
    final Item g;
    final Item h;
    final Item i;
    final Item j;
    Item H[];
    private short G;
    private int k;
    private int l;
    String I;
    private int m;
    private int n;
    private int o;
    private int p[];
    private int q;
    private ByteVector r;
    private int s;
    private int t;
    private AnnotationWriter u;
    private AnnotationWriter v;
    private AnnotationWriter N;
    private AnnotationWriter O;
    private Attribute w;
    private int x;
    private ByteVector y;
    int z;
    ByteVector A;
    FieldWriter B;
    FieldWriter C;
    MethodWriter D;
    MethodWriter E;
    private boolean K;
    private boolean J;
    boolean L;

    static 
    {
        _clinit_();
        byte abyte0[] = new byte[220];
        String s1 = "AAAAAAAAAAAAAAAABCLMMDDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAADDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAANAAAAAAAAAAAAAAAAAAAAJJJJJJJJJJJJJJJJDOPAAAAAAGGGGGGGHIFBFAAFFAARQJJKKJJJJJJJJJJJJJJJJJJ";
        for(int i1 = 0; i1 < abyte0.length; i1++)
            abyte0[i1] = (byte)(s1.charAt(i1) - 65);

        a = abyte0;
    }
}
