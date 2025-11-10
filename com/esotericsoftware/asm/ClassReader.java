// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.esotericsoftware.asm;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package com.esotericsoftware.asm:
//            Item, ClassWriter, ByteVector, Attribute, 
//            Context, ClassVisitor, FieldVisitor, MethodWriter, 
//            MethodVisitor, AnnotationVisitor, Label, Handle, 
//            TypePath, Type, Opcodes

public class ClassReader
{

    public ClassReader(byte abyte0[])
    {
        this(abyte0, 0, abyte0.length);
    }

    public ClassReader(byte abyte0[], int i, int j)
    {
        b = abyte0;
        if(readShort(i + 6) > 52)
            throw new IllegalArgumentException();
        a = new int[readUnsignedShort(i + 8)];
        int k = a.length;
        c = new String[k];
        int l = 0;
        int i1 = i + 10;
        for(int j1 = 1; j1 < k; j1++)
        {
            a[j1] = i1 + 1;
            int k1;
            switch(abyte0[i1])
            {
            case 3: // '\003'
            case 4: // '\004'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 18: // '\022'
                k1 = 5;
                break;

            case 5: // '\005'
            case 6: // '\006'
                k1 = 9;
                j1++;
                break;

            case 1: // '\001'
                k1 = 3 + readUnsignedShort(i1 + 1);
                if(k1 > l)
                    l = k1;
                break;

            case 15: // '\017'
                k1 = 4;
                break;

            case 2: // '\002'
            case 7: // '\007'
            case 8: // '\b'
            case 13: // '\r'
            case 14: // '\016'
            case 16: // '\020'
            case 17: // '\021'
            default:
                k1 = 3;
                break;
            }
            i1 += k1;
        }

        d = l;
        header = i1;
    }

    public int getAccess()
    {
        return readUnsignedShort(header);
    }

    public String getClassName()
    {
        return readClass(header + 2, new char[d]);
    }

    public String getSuperName()
    {
        return readClass(header + 4, new char[d]);
    }

    public String[] getInterfaces()
    {
        int i = header + 6;
        int j = readUnsignedShort(i);
        String as[] = new String[j];
        if(j > 0)
        {
            char ac[] = new char[d];
            for(int k = 0; k < j; k++)
            {
                i += 2;
                as[k] = readClass(i, ac);
            }

        }
        return as;
    }

    void a(ClassWriter classwriter)
    {
        char ac[] = new char[d];
        int i = a.length;
        Item aitem[] = new Item[i];
        for(int j = 1; j < i; j++)
        {
            int l = a[j];
            byte byte0 = b[l - 1];
            Item item = new Item(j);
            switch(byte0)
            {
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
                int i1 = a[readUnsignedShort(l + 2)];
                item.a(byte0, readClass(l, ac), readUTF8(i1, ac), readUTF8(i1 + 2, ac));
                break;

            case 3: // '\003'
                item.a(readInt(l));
                break;

            case 4: // '\004'
                item.a(Float.intBitsToFloat(readInt(l)));
                break;

            case 12: // '\f'
                item.a(byte0, readUTF8(l, ac), readUTF8(l + 2, ac), null);
                break;

            case 5: // '\005'
                item.a(readLong(l));
                j++;
                break;

            case 6: // '\006'
                item.a(Double.longBitsToDouble(readLong(l)));
                j++;
                break;

            case 1: // '\001'
                String s = c[j];
                if(s == null)
                {
                    l = a[j];
                    s = c[j] = a(l + 2, readUnsignedShort(l), ac);
                }
                item.a(byte0, s, null, null);
                break;

            case 15: // '\017'
                int l1 = a[readUnsignedShort(l + 1)];
                int j1 = a[readUnsignedShort(l1 + 2)];
                item.a(20 + readByte(l), readClass(l1, ac), readUTF8(j1, ac), readUTF8(j1 + 2, ac));
                break;

            case 18: // '\022'
                if(classwriter.A == null)
                    a(classwriter, aitem, ac);
                int k1 = a[readUnsignedShort(l + 2)];
                item.a(readUTF8(k1, ac), readUTF8(k1 + 2, ac), readUnsignedShort(l));
                break;

            case 2: // '\002'
            case 7: // '\007'
            case 8: // '\b'
            case 13: // '\r'
            case 14: // '\016'
            case 16: // '\020'
            case 17: // '\021'
            default:
                item.a(byte0, readUTF8(l, ac), null, null);
                break;
            }
            int i2 = item.j % aitem.length;
            item.k = aitem[i2];
            aitem[i2] = item;
        }

        int k = a[1] - 1;
        classwriter.d.putByteArray(b, k, header - k);
        classwriter.e = aitem;
        classwriter.f = (int)(0.75D * (double)i);
        classwriter.c = i;
    }

    private void a(ClassWriter classwriter, Item aitem[], char ac[])
    {
        int i = a();
        boolean flag = false;
        int j = readUnsignedShort(i);
        do
        {
            if(j <= 0)
                break;
            String s = readUTF8(i + 2, ac);
            if("BootstrapMethods".equals(s))
            {
                flag = true;
                break;
            }
            i += 6 + readInt(i + 4);
            j--;
        } while(true);
        if(!flag)
            return;
        j = readUnsignedShort(i + 8);
        int k = 0;
        int l = i + 10;
        for(; k < j; k++)
        {
            int i1 = l - i - 10;
            int j1 = readConst(readUnsignedShort(l), ac).hashCode();
            for(int k1 = readUnsignedShort(l + 2); k1 > 0; k1--)
            {
                j1 ^= readConst(readUnsignedShort(l + 4), ac).hashCode();
                l += 2;
            }

            l += 4;
            Item item = new Item(k);
            item.a(i1, j1 & 0x7fffffff);
            int l1 = item.j % aitem.length;
            item.k = aitem[l1];
            aitem[l1] = item;
        }

        k = readInt(i + 4);
        ByteVector bytevector = new ByteVector(k + 62);
        bytevector.putByteArray(b, i + 10, k - 2);
        classwriter.z = j;
        classwriter.A = bytevector;
    }

    public ClassReader(InputStream inputstream)
        throws IOException
    {
        this(a(inputstream, false));
    }

    public ClassReader(String s)
        throws IOException
    {
        this(a(ClassLoader.getSystemResourceAsStream(s.replace('.', '/') + ".class"), true));
    }

    private static byte[] a(InputStream inputstream, boolean flag)
        throws IOException
    {
        if(inputstream == null)
            throw new IOException("Class not found");
        byte abyte0[];
        int i;
        abyte0 = new byte[inputstream.available()];
        i = 0;
_L4:
        int j = inputstream.read(abyte0, i, abyte0.length - i);
        if(j != -1) goto _L2; else goto _L1
_L1:
        byte abyte2[];
        if(i < abyte0.length)
        {
            byte abyte1[] = new byte[i];
            System.arraycopy(abyte0, 0, abyte1, 0, i);
            abyte0 = abyte1;
        }
        abyte2 = abyte0;
        if(flag)
            inputstream.close();
        return abyte2;
_L2:
        i += j;
        if(i != abyte0.length) goto _L4; else goto _L3
_L3:
        int k;
        byte abyte3[];
        k = inputstream.read();
        if(k >= 0)
            break MISSING_BLOCK_LABEL_114;
        abyte3 = abyte0;
        if(flag)
            inputstream.close();
        return abyte3;
        byte abyte4[] = new byte[abyte0.length + 1000];
        System.arraycopy(abyte0, 0, abyte4, 0, i);
        abyte4[i++] = (byte)k;
        abyte0 = abyte4;
          goto _L4
        Exception exception;
        exception;
        if(flag)
            inputstream.close();
        throw exception;
    }

    public void accept(ClassVisitor classvisitor, int i)
    {
        accept(classvisitor, new Attribute[0], i);
    }

    public void accept(ClassVisitor classvisitor, Attribute aattribute[], int i)
    {
        int j = header;
        char ac[] = new char[d];
        Context context = new Context();
        context.a = aattribute;
        context.b = i;
        context.c = ac;
        int k = readUnsignedShort(j);
        String s = readClass(j + 2, ac);
        String s1 = readClass(j + 4, ac);
        String as[] = new String[readUnsignedShort(j + 6)];
        j += 8;
        for(int l = 0; l < as.length; l++)
        {
            as[l] = readClass(j, ac);
            j += 2;
        }

        String s2 = null;
        String s3 = null;
        String s4 = null;
        String s5 = null;
        String s6 = null;
        String s7 = null;
        int i1 = 0;
        int j1 = 0;
        int k1 = 0;
        int l1 = 0;
        int i2 = 0;
        Attribute attribute = null;
        j = a();
        for(int j2 = readUnsignedShort(j); j2 > 0; j2--)
        {
            String s8 = readUTF8(j + 2, ac);
            if("SourceFile".equals(s8))
                s3 = readUTF8(j + 8, ac);
            else
            if("InnerClasses".equals(s8))
                i2 = j + 8;
            else
            if("EnclosingMethod".equals(s8))
            {
                s5 = readClass(j + 8, ac);
                int k5 = readUnsignedShort(j + 10);
                if(k5 != 0)
                {
                    s6 = readUTF8(a[k5], ac);
                    s7 = readUTF8(a[k5] + 2, ac);
                }
            } else
            if("Signature".equals(s8))
                s2 = readUTF8(j + 8, ac);
            else
            if("RuntimeVisibleAnnotations".equals(s8))
                i1 = j + 8;
            else
            if("RuntimeVisibleTypeAnnotations".equals(s8))
                k1 = j + 8;
            else
            if("Deprecated".equals(s8))
                k |= 0x20000;
            else
            if("Synthetic".equals(s8))
                k |= 0x41000;
            else
            if("SourceDebugExtension".equals(s8))
            {
                int l5 = readInt(j + 4);
                s4 = a(j + 8, l5, new char[l5]);
            } else
            if("RuntimeInvisibleAnnotations".equals(s8))
                j1 = j + 8;
            else
            if("RuntimeInvisibleTypeAnnotations".equals(s8))
                l1 = j + 8;
            else
            if("BootstrapMethods".equals(s8))
            {
                int ai[] = new int[readUnsignedShort(j + 8)];
                int i6 = 0;
                int j6 = j + 10;
                for(; i6 < ai.length; i6++)
                {
                    ai[i6] = j6;
                    j6 += 2 + readUnsignedShort(j6 + 2) << 1;
                }

                context.d = ai;
            } else
            {
                Attribute attribute2 = a(aattribute, s8, j + 8, readInt(j + 4), ac, -1, null);
                if(attribute2 != null)
                {
                    attribute2.a = attribute;
                    attribute = attribute2;
                }
            }
            j += 6 + readInt(j + 4);
        }

        classvisitor.visit(readInt(a[1] - 7), k, s, s2, s1, as);
        if((i & 2) == 0 && (s3 != null || s4 != null))
            classvisitor.visitSource(s3, s4);
        if(s5 != null)
            classvisitor.visitOuterClass(s5, s6, s7);
        if(i1 != 0)
        {
            int k2 = readUnsignedShort(i1);
            int j4 = i1 + 2;
            for(; k2 > 0; k2--)
                j4 = a(j4 + 2, ac, true, classvisitor.visitAnnotation(readUTF8(j4, ac), true));

        }
        if(j1 != 0)
        {
            int l2 = readUnsignedShort(j1);
            int k4 = j1 + 2;
            for(; l2 > 0; l2--)
                k4 = a(k4 + 2, ac, true, classvisitor.visitAnnotation(readUTF8(k4, ac), false));

        }
        if(k1 != 0)
        {
            int i3 = readUnsignedShort(k1);
            int l4 = k1 + 2;
            for(; i3 > 0; i3--)
            {
                l4 = a(context, l4);
                l4 = a(l4 + 2, ac, true, classvisitor.visitTypeAnnotation(context.i, context.j, readUTF8(l4, ac), true));
            }

        }
        if(l1 != 0)
        {
            int j3 = readUnsignedShort(l1);
            int i5 = l1 + 2;
            for(; j3 > 0; j3--)
            {
                i5 = a(context, i5);
                i5 = a(i5 + 2, ac, true, classvisitor.visitTypeAnnotation(context.i, context.j, readUTF8(i5, ac), false));
            }

        }
        Attribute attribute1;
        for(; attribute != null; attribute = attribute1)
        {
            attribute1 = attribute.a;
            attribute.a = null;
            classvisitor.visitAttribute(attribute);
        }

        if(i2 != 0)
        {
            int k3 = i2 + 2;
            for(int j5 = readUnsignedShort(i2); j5 > 0; j5--)
            {
                classvisitor.visitInnerClass(readClass(k3, ac), readClass(k3 + 2, ac), readUTF8(k3 + 4, ac), readUnsignedShort(k3 + 6));
                k3 += 8;
            }

        }
        j = header + 10 + 2 * as.length;
        for(int l3 = readUnsignedShort(j - 2); l3 > 0; l3--)
            j = a(classvisitor, context, j);

        j += 2;
        for(int i4 = readUnsignedShort(j - 2); i4 > 0; i4--)
            j = b(classvisitor, context, j);

        classvisitor.visitEnd();
    }

    private int a(ClassVisitor classvisitor, Context context, int i)
    {
        char ac[] = context.c;
        int j = readUnsignedShort(i);
        String s = readUTF8(i + 2, ac);
        String s1 = readUTF8(i + 4, ac);
        i += 6;
        String s2 = null;
        int k = 0;
        int l = 0;
        int i1 = 0;
        int j1 = 0;
        Object obj = null;
        Attribute attribute = null;
        for(int k1 = readUnsignedShort(i); k1 > 0; k1--)
        {
            String s3 = readUTF8(i + 2, ac);
            if("ConstantValue".equals(s3))
            {
                int l2 = readUnsignedShort(i + 8);
                obj = l2 != 0 ? readConst(l2, ac) : null;
            } else
            if("Signature".equals(s3))
                s2 = readUTF8(i + 8, ac);
            else
            if("Deprecated".equals(s3))
                j |= 0x20000;
            else
            if("Synthetic".equals(s3))
                j |= 0x41000;
            else
            if("RuntimeVisibleAnnotations".equals(s3))
                k = i + 8;
            else
            if("RuntimeVisibleTypeAnnotations".equals(s3))
                i1 = i + 8;
            else
            if("RuntimeInvisibleAnnotations".equals(s3))
                l = i + 8;
            else
            if("RuntimeInvisibleTypeAnnotations".equals(s3))
            {
                j1 = i + 8;
            } else
            {
                Attribute attribute2 = a(context.a, s3, i + 8, readInt(i + 4), ac, -1, null);
                if(attribute2 != null)
                {
                    attribute2.a = attribute;
                    attribute = attribute2;
                }
            }
            i += 6 + readInt(i + 4);
        }

        i += 2;
        FieldVisitor fieldvisitor = classvisitor.visitField(j, s, s1, s2, obj);
        if(fieldvisitor == null)
            return i;
        if(k != 0)
        {
            int l1 = readUnsignedShort(k);
            int i3 = k + 2;
            for(; l1 > 0; l1--)
                i3 = a(i3 + 2, ac, true, fieldvisitor.visitAnnotation(readUTF8(i3, ac), true));

        }
        if(l != 0)
        {
            int i2 = readUnsignedShort(l);
            int j3 = l + 2;
            for(; i2 > 0; i2--)
                j3 = a(j3 + 2, ac, true, fieldvisitor.visitAnnotation(readUTF8(j3, ac), false));

        }
        if(i1 != 0)
        {
            int j2 = readUnsignedShort(i1);
            int k3 = i1 + 2;
            for(; j2 > 0; j2--)
            {
                k3 = a(context, k3);
                k3 = a(k3 + 2, ac, true, fieldvisitor.visitTypeAnnotation(context.i, context.j, readUTF8(k3, ac), true));
            }

        }
        if(j1 != 0)
        {
            int k2 = readUnsignedShort(j1);
            int l3 = j1 + 2;
            for(; k2 > 0; k2--)
            {
                l3 = a(context, l3);
                l3 = a(l3 + 2, ac, true, fieldvisitor.visitTypeAnnotation(context.i, context.j, readUTF8(l3, ac), false));
            }

        }
        Attribute attribute1;
        for(; attribute != null; attribute = attribute1)
        {
            attribute1 = attribute.a;
            attribute.a = null;
            fieldvisitor.visitAttribute(attribute);
        }

        fieldvisitor.visitEnd();
        return i;
    }

    private int b(ClassVisitor classvisitor, Context context, int i)
    {
        char ac[] = context.c;
        context.e = readUnsignedShort(i);
        context.f = readUTF8(i + 2, ac);
        context.g = readUTF8(i + 4, ac);
        i += 6;
        int j = 0;
        int k = 0;
        String as[] = null;
        String s = null;
        int l = 0;
        int i1 = 0;
        int j1 = 0;
        int k1 = 0;
        int l1 = 0;
        int i2 = 0;
        int j2 = 0;
        int k2 = 0;
        int l2 = i;
        Attribute attribute = null;
        for(int i3 = readUnsignedShort(i); i3 > 0; i3--)
        {
            String s1 = readUTF8(i + 2, ac);
            if("Code".equals(s1))
            {
                if((context.b & 1) == 0)
                    j = i + 8;
            } else
            if("Exceptions".equals(s1))
            {
                as = new String[readUnsignedShort(i + 8)];
                k = i + 10;
                for(int k4 = 0; k4 < as.length; k4++)
                {
                    as[k4] = readClass(k, ac);
                    k += 2;
                }

            } else
            if("Signature".equals(s1))
                s = readUTF8(i + 8, ac);
            else
            if("Deprecated".equals(s1))
                context.e |= 0x20000;
            else
            if("RuntimeVisibleAnnotations".equals(s1))
                i1 = i + 8;
            else
            if("RuntimeVisibleTypeAnnotations".equals(s1))
                k1 = i + 8;
            else
            if("AnnotationDefault".equals(s1))
                i2 = i + 8;
            else
            if("Synthetic".equals(s1))
                context.e |= 0x41000;
            else
            if("RuntimeInvisibleAnnotations".equals(s1))
                j1 = i + 8;
            else
            if("RuntimeInvisibleTypeAnnotations".equals(s1))
                l1 = i + 8;
            else
            if("RuntimeVisibleParameterAnnotations".equals(s1))
                j2 = i + 8;
            else
            if("RuntimeInvisibleParameterAnnotations".equals(s1))
                k2 = i + 8;
            else
            if("MethodParameters".equals(s1))
            {
                l = i + 8;
            } else
            {
                Attribute attribute2 = a(context.a, s1, i + 8, readInt(i + 4), ac, -1, null);
                if(attribute2 != null)
                {
                    attribute2.a = attribute;
                    attribute = attribute2;
                }
            }
            i += 6 + readInt(i + 4);
        }

        i += 2;
        MethodVisitor methodvisitor = classvisitor.visitMethod(context.e, context.f, context.g, s, as);
        if(methodvisitor == null)
            return i;
        if(methodvisitor instanceof MethodWriter)
        {
            MethodWriter methodwriter = (MethodWriter)methodvisitor;
            if(methodwriter.b.M == this && s == methodwriter.g)
            {
                boolean flag = false;
                if(as == null)
                    flag = methodwriter.j == 0;
                else
                if(as.length == methodwriter.j)
                {
                    flag = true;
                    int i6 = as.length - 1;
                    do
                    {
                        if(i6 < 0)
                            break;
                        k -= 2;
                        if(methodwriter.k[i6] != readUnsignedShort(k))
                        {
                            flag = false;
                            break;
                        }
                        i6--;
                    } while(true);
                }
                if(flag)
                {
                    methodwriter.h = l2;
                    methodwriter.i = i - l2;
                    return i;
                }
            }
        }
        if(l != 0)
        {
            int j3 = b[l] & 0xff;
            for(int l4 = l + 1; j3 > 0; l4 += 4)
            {
                methodvisitor.visitParameter(readUTF8(l4, ac), readUnsignedShort(l4 + 2));
                j3--;
            }

        }
        if(i2 != 0)
        {
            AnnotationVisitor annotationvisitor = methodvisitor.visitAnnotationDefault();
            a(i2, ac, ((String) (null)), annotationvisitor);
            if(annotationvisitor != null)
                annotationvisitor.visitEnd();
        }
        if(i1 != 0)
        {
            int k3 = readUnsignedShort(i1);
            int i5 = i1 + 2;
            for(; k3 > 0; k3--)
                i5 = a(i5 + 2, ac, true, methodvisitor.visitAnnotation(readUTF8(i5, ac), true));

        }
        if(j1 != 0)
        {
            int l3 = readUnsignedShort(j1);
            int j5 = j1 + 2;
            for(; l3 > 0; l3--)
                j5 = a(j5 + 2, ac, true, methodvisitor.visitAnnotation(readUTF8(j5, ac), false));

        }
        if(k1 != 0)
        {
            int i4 = readUnsignedShort(k1);
            int k5 = k1 + 2;
            for(; i4 > 0; i4--)
            {
                k5 = a(context, k5);
                k5 = a(k5 + 2, ac, true, methodvisitor.visitTypeAnnotation(context.i, context.j, readUTF8(k5, ac), true));
            }

        }
        if(l1 != 0)
        {
            int j4 = readUnsignedShort(l1);
            int l5 = l1 + 2;
            for(; j4 > 0; j4--)
            {
                l5 = a(context, l5);
                l5 = a(l5 + 2, ac, true, methodvisitor.visitTypeAnnotation(context.i, context.j, readUTF8(l5, ac), false));
            }

        }
        if(j2 != 0)
            b(methodvisitor, context, j2, true);
        if(k2 != 0)
            b(methodvisitor, context, k2, false);
        Attribute attribute1;
        for(; attribute != null; attribute = attribute1)
        {
            attribute1 = attribute.a;
            attribute.a = null;
            methodvisitor.visitAttribute(attribute);
        }

        if(j != 0)
        {
            methodvisitor.visitCode();
            a(methodvisitor, context, j);
        }
        methodvisitor.visitEnd();
        return i;
    }

    private void a(MethodVisitor methodvisitor, Context context, int i)
    {
        byte abyte0[] = b;
        char ac[] = context.c;
        int j = readUnsignedShort(i);
        int k = readUnsignedShort(i + 2);
        int l = readInt(i + 4);
        int i1 = i += 8;
        int j1 = i + l;
        Label alabel[] = context.h = new Label[l + 2];
        readLabel(l + 1, alabel);
        do
        {
            if(i >= j1)
                break;
            int k1 = i - i1;
            int i2 = abyte0[i] & 0xff;
            switch(ClassWriter.a[i2])
            {
            case 0: // '\0'
            case 4: // '\004'
                i++;
                break;

            case 9: // '\t'
                readLabel(k1 + readShort(i + 1), alabel);
                i += 3;
                break;

            case 10: // '\n'
                readLabel(k1 + readInt(i + 1), alabel);
                i += 5;
                break;

            case 17: // '\021'
                int j2 = abyte0[i + 1] & 0xff;
                if(j2 == 132)
                    i += 6;
                else
                    i += 4;
                break;

            case 14: // '\016'
                i = (i + 4) - (k1 & 3);
                readLabel(k1 + readInt(i), alabel);
                for(int k2 = (readInt(i + 8) - readInt(i + 4)) + 1; k2 > 0; k2--)
                {
                    readLabel(k1 + readInt(i + 12), alabel);
                    i += 4;
                }

                i += 12;
                break;

            case 15: // '\017'
                i = (i + 4) - (k1 & 3);
                readLabel(k1 + readInt(i), alabel);
                for(int l2 = readInt(i + 4); l2 > 0; l2--)
                {
                    readLabel(k1 + readInt(i + 12), alabel);
                    i += 8;
                }

                i += 8;
                break;

            case 1: // '\001'
            case 3: // '\003'
            case 11: // '\013'
                i += 2;
                break;

            case 2: // '\002'
            case 5: // '\005'
            case 6: // '\006'
            case 12: // '\f'
            case 13: // '\r'
                i += 3;
                break;

            case 7: // '\007'
            case 8: // '\b'
                i += 5;
                break;

            case 16: // '\020'
            default:
                i += 4;
                break;
            }
        } while(true);
        for(int l1 = readUnsignedShort(i); l1 > 0; l1--)
        {
            Label label = readLabel(readUnsignedShort(i + 2), alabel);
            Label label1 = readLabel(readUnsignedShort(i + 4), alabel);
            Label label2 = readLabel(readUnsignedShort(i + 6), alabel);
            String s = readUTF8(a[readUnsignedShort(i + 8)], ac);
            methodvisitor.visitTryCatchBlock(label, label1, label2, s);
            i += 8;
        }

        i += 2;
        int ai[] = null;
        int ai1[] = null;
        int i3 = 0;
        int j3 = 0;
        int k3 = -1;
        int l3 = -1;
        int i4 = 0;
        int j4 = 0;
        boolean flag = true;
        boolean flag1 = (context.b & 8) != 0;
        int k4 = 0;
        int l4 = 0;
        int i5 = 0;
        Context context1 = null;
        Attribute attribute = null;
        for(int j5 = readUnsignedShort(i); j5 > 0; j5--)
        {
            String s1 = readUTF8(i + 2, ac);
            if("LocalVariableTable".equals(s1))
            {
                if((context.b & 2) == 0)
                {
                    i4 = i + 8;
                    int l7 = readUnsignedShort(i + 8);
                    int i9 = i;
                    for(; l7 > 0; l7--)
                    {
                        int j11 = readUnsignedShort(i9 + 10);
                        if(alabel[j11] == null)
                            readLabel(j11, alabel).a |= 1;
                        j11 += readUnsignedShort(i9 + 12);
                        if(alabel[j11] == null)
                            readLabel(j11, alabel).a |= 1;
                        i9 += 10;
                    }

                }
            } else
            if("LocalVariableTypeTable".equals(s1))
                j4 = i + 8;
            else
            if("LineNumberTable".equals(s1))
            {
                if((context.b & 2) == 0)
                {
                    int i8 = readUnsignedShort(i + 8);
                    int j9 = i;
                    for(; i8 > 0; i8--)
                    {
                        int k11 = readUnsignedShort(j9 + 10);
                        if(alabel[k11] == null)
                            readLabel(k11, alabel).a |= 1;
                        Label label5;
                        for(label5 = alabel[k11]; label5.b > 0; label5 = label5.k)
                            if(label5.k == null)
                                label5.k = new Label();

                        label5.b = readUnsignedShort(j9 + 12);
                        j9 += 4;
                    }

                }
            } else
            if("RuntimeVisibleTypeAnnotations".equals(s1))
            {
                ai = a(methodvisitor, context, i + 8, true);
                k3 = ai.length != 0 && readByte(ai[0]) >= 67 ? readUnsignedShort(ai[0] + 1) : -1;
            } else
            if("RuntimeInvisibleTypeAnnotations".equals(s1))
            {
                ai1 = a(methodvisitor, context, i + 8, false);
                l3 = ai1.length != 0 && readByte(ai1[0]) >= 67 ? readUnsignedShort(ai1[0] + 1) : -1;
            } else
            if("StackMapTable".equals(s1))
            {
                if((context.b & 4) == 0)
                {
                    k4 = i + 10;
                    l4 = readInt(i + 4);
                    i5 = readUnsignedShort(i + 8);
                }
            } else
            if("StackMap".equals(s1))
            {
                if((context.b & 4) == 0)
                {
                    flag = false;
                    k4 = i + 10;
                    l4 = readInt(i + 4);
                    i5 = readUnsignedShort(i + 8);
                }
            } else
            {
                for(int j8 = 0; j8 < context.a.length; j8++)
                {
                    if(!context.a[j8].type.equals(s1))
                        continue;
                    Attribute attribute2 = context.a[j8].read(this, i + 8, readInt(i + 4), ac, i1 - 8, alabel);
                    if(attribute2 != null)
                    {
                        attribute2.a = attribute;
                        attribute = attribute2;
                    }
                }

            }
            i += 6 + readInt(i + 4);
        }

        i += 2;
        if(k4 != 0)
        {
            context1 = context;
            context1.o = -1;
            context1.p = 0;
            context1.q = 0;
            context1.r = 0;
            context1.t = 0;
            context1.s = new Object[k];
            context1.u = new Object[j];
            if(flag1)
                a(context);
            for(int k5 = k4; k5 < (k4 + l4) - 2; k5++)
            {
                if(abyte0[k5] != 8)
                    continue;
                int k6 = readUnsignedShort(k5 + 1);
                if(k6 >= 0 && k6 < l && (abyte0[i1 + k6] & 0xff) == 187)
                    readLabel(k6, alabel);
            }

        }
        for(i = i1; i < j1;)
        {
            int l5 = i - i1;
            Label label3 = alabel[l5];
            if(label3 != null)
            {
                Label label4 = label3.k;
                label3.k = null;
                methodvisitor.visitLabel(label3);
                if((context.b & 2) == 0 && label3.b > 0)
                {
                    methodvisitor.visitLineNumber(label3.b, label3);
                    for(; label4 != null; label4 = label4.k)
                        methodvisitor.visitLineNumber(label4.b, label3);

                }
            }
            while(context1 != null && (context1.o == l5 || context1.o == -1)) 
            {
                if(context1.o != -1)
                    if(!flag || flag1)
                        methodvisitor.visitFrame(-1, context1.q, context1.s, context1.t, context1.u);
                    else
                        methodvisitor.visitFrame(context1.p, context1.r, context1.s, context1.t, context1.u);
                if(i5 > 0)
                {
                    k4 = a(k4, flag, flag1, context1);
                    i5--;
                } else
                {
                    context1 = null;
                }
            }
            int k8 = abyte0[i] & 0xff;
            switch(ClassWriter.a[k8])
            {
            case 0: // '\0'
                methodvisitor.visitInsn(k8);
                i++;
                break;

            case 4: // '\004'
                if(k8 > 54)
                {
                    k8 -= 59;
                    methodvisitor.visitVarInsn(54 + (k8 >> 2), k8 & 3);
                } else
                {
                    k8 -= 26;
                    methodvisitor.visitVarInsn(21 + (k8 >> 2), k8 & 3);
                }
                i++;
                break;

            case 9: // '\t'
                methodvisitor.visitJumpInsn(k8, alabel[l5 + readShort(i + 1)]);
                i += 3;
                break;

            case 10: // '\n'
                methodvisitor.visitJumpInsn(k8 - 33, alabel[l5 + readInt(i + 1)]);
                i += 5;
                break;

            case 17: // '\021'
                k8 = abyte0[i + 1] & 0xff;
                if(k8 == 132)
                {
                    methodvisitor.visitIincInsn(readUnsignedShort(i + 2), readShort(i + 4));
                    i += 6;
                } else
                {
                    methodvisitor.visitVarInsn(k8, readUnsignedShort(i + 2));
                    i += 4;
                }
                break;

            case 14: // '\016'
                i = (i + 4) - (l5 & 3);
                int k9 = l5 + readInt(i);
                int l11 = readInt(i + 4);
                int l12 = readInt(i + 8);
                Label alabel1[] = new Label[(l12 - l11) + 1];
                i += 12;
                for(int k13 = 0; k13 < alabel1.length; k13++)
                {
                    alabel1[k13] = alabel[l5 + readInt(i)];
                    i += 4;
                }

                methodvisitor.visitTableSwitchInsn(l11, l12, alabel[k9], alabel1);
                break;

            case 15: // '\017'
                i = (i + 4) - (l5 & 3);
                int l9 = l5 + readInt(i);
                int i12 = readInt(i + 4);
                int ai3[] = new int[i12];
                Label alabel2[] = new Label[i12];
                i += 8;
                for(int l13 = 0; l13 < i12; l13++)
                {
                    ai3[l13] = readInt(i);
                    alabel2[l13] = alabel[l5 + readInt(i + 4)];
                    i += 8;
                }

                methodvisitor.visitLookupSwitchInsn(alabel[l9], ai3, alabel2);
                break;

            case 3: // '\003'
                methodvisitor.visitVarInsn(k8, abyte0[i + 1] & 0xff);
                i += 2;
                break;

            case 1: // '\001'
                methodvisitor.visitIntInsn(k8, abyte0[i + 1]);
                i += 2;
                break;

            case 2: // '\002'
                methodvisitor.visitIntInsn(k8, readShort(i + 1));
                i += 3;
                break;

            case 11: // '\013'
                methodvisitor.visitLdcInsn(readConst(abyte0[i + 1] & 0xff, ac));
                i += 2;
                break;

            case 12: // '\f'
                methodvisitor.visitLdcInsn(readConst(readUnsignedShort(i + 1), ac));
                i += 3;
                break;

            case 6: // '\006'
            case 7: // '\007'
                int i10 = a[readUnsignedShort(i + 1)];
                boolean flag2 = abyte0[i10 - 1] == 11;
                String s2 = readClass(i10, ac);
                i10 = a[readUnsignedShort(i10 + 2)];
                String s4 = readUTF8(i10, ac);
                String s5 = readUTF8(i10 + 2, ac);
                if(k8 < 182)
                    methodvisitor.visitFieldInsn(k8, s2, s4, s5);
                else
                    methodvisitor.visitMethodInsn(k8, s2, s4, s5, flag2);
                if(k8 == 185)
                    i += 5;
                else
                    i += 3;
                break;

            case 8: // '\b'
                int j10 = a[readUnsignedShort(i + 1)];
                int j12 = context.d[readUnsignedShort(j10)];
                Handle handle = (Handle)readConst(readUnsignedShort(j12), ac);
                int i13 = readUnsignedShort(j12 + 2);
                Object aobj[] = new Object[i13];
                j12 += 4;
                for(int i14 = 0; i14 < i13; i14++)
                {
                    aobj[i14] = readConst(readUnsignedShort(j12), ac);
                    j12 += 2;
                }

                j10 = a[readUnsignedShort(j10 + 2)];
                String s6 = readUTF8(j10, ac);
                String s7 = readUTF8(j10 + 2, ac);
                methodvisitor.visitInvokeDynamicInsn(s6, s7, handle, aobj);
                i += 5;
                break;

            case 5: // '\005'
                methodvisitor.visitTypeInsn(k8, readClass(i + 1, ac));
                i += 3;
                break;

            case 13: // '\r'
                methodvisitor.visitIincInsn(abyte0[i + 1] & 0xff, abyte0[i + 2]);
                i += 3;
                break;

            case 16: // '\020'
            default:
                methodvisitor.visitMultiANewArrayInsn(readClass(i + 1, ac), abyte0[i + 3] & 0xff);
                i += 4;
                break;
            }
            for(; ai != null && i3 < ai.length && k3 <= l5; k3 = ++i3 < ai.length && readByte(ai[i3]) >= 67 ? readUnsignedShort(ai[i3] + 1) : -1)
                if(k3 == l5)
                {
                    int k10 = a(context, ai[i3]);
                    a(k10 + 2, ac, true, methodvisitor.visitInsnAnnotation(context.i, context.j, readUTF8(k10, ac), true));
                }

            while(ai1 != null && j3 < ai1.length && l3 <= l5) 
            {
                if(l3 == l5)
                {
                    int l10 = a(context, ai1[j3]);
                    a(l10 + 2, ac, true, methodvisitor.visitInsnAnnotation(context.i, context.j, readUTF8(l10, ac), false));
                }
                l3 = ++j3 < ai1.length && readByte(ai1[j3]) >= 67 ? readUnsignedShort(ai1[j3] + 1) : -1;
            }
        }

        if(alabel[l] != null)
            methodvisitor.visitLabel(alabel[l]);
        if((context.b & 2) == 0 && i4 != 0)
        {
            int ai2[] = null;
            if(j4 != 0)
            {
                i = j4 + 2;
                ai2 = new int[readUnsignedShort(j4) * 3];
                for(int l6 = ai2.length; l6 > 0;)
                {
                    ai2[--l6] = i + 6;
                    ai2[--l6] = readUnsignedShort(i + 8);
                    ai2[--l6] = readUnsignedShort(i);
                    i += 10;
                }

            }
            i = i4 + 2;
            for(int i7 = readUnsignedShort(i4); i7 > 0; i7--)
            {
                int l8 = readUnsignedShort(i);
                int i11 = readUnsignedShort(i + 2);
                int k12 = readUnsignedShort(i + 8);
                String s3 = null;
                if(ai2 != null)
                {
                    int j13 = 0;
                    do
                    {
                        if(j13 >= ai2.length)
                            break;
                        if(ai2[j13] == l8 && ai2[j13 + 1] == k12)
                        {
                            s3 = readUTF8(ai2[j13 + 2], ac);
                            break;
                        }
                        j13 += 3;
                    } while(true);
                }
                methodvisitor.visitLocalVariable(readUTF8(i + 4, ac), readUTF8(i + 6, ac), s3, alabel[l8], alabel[l8 + i11], k12);
                i += 10;
            }

        }
        if(ai != null)
        {
            for(int i6 = 0; i6 < ai.length; i6++)
                if(readByte(ai[i6]) >> 1 == 32)
                {
                    int j7 = a(context, ai[i6]);
                    j7 = a(j7 + 2, ac, true, methodvisitor.visitLocalVariableAnnotation(context.i, context.j, context.l, context.m, context.n, readUTF8(j7, ac), true));
                }

        }
        if(ai1 != null)
        {
            for(int j6 = 0; j6 < ai1.length; j6++)
                if(readByte(ai1[j6]) >> 1 == 32)
                {
                    int k7 = a(context, ai1[j6]);
                    k7 = a(k7 + 2, ac, true, methodvisitor.visitLocalVariableAnnotation(context.i, context.j, context.l, context.m, context.n, readUTF8(k7, ac), false));
                }

        }
        Attribute attribute1;
        for(; attribute != null; attribute = attribute1)
        {
            attribute1 = attribute.a;
            attribute.a = null;
            methodvisitor.visitAttribute(attribute);
        }

        methodvisitor.visitMaxs(j, k);
    }

    private int[] a(MethodVisitor methodvisitor, Context context, int i, boolean flag)
    {
        char ac[] = context.c;
        int ai[] = new int[readUnsignedShort(i)];
        i += 2;
        for(int j = 0; j < ai.length; j++)
        {
            ai[j] = i;
            int k = readInt(i);
            switch(k >>> 24)
            {
            case 0: // '\0'
            case 1: // '\001'
            case 22: // '\026'
                i += 2;
                break;

            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
                i++;
                break;

            case 64: // '@'
            case 65: // 'A'
                for(int l = readUnsignedShort(i + 1); l > 0; l--)
                {
                    int j1 = readUnsignedShort(i + 3);
                    int k1 = readUnsignedShort(i + 5);
                    readLabel(j1, context.h);
                    readLabel(j1 + k1, context.h);
                    i += 6;
                }

                i += 3;
                break;

            case 71: // 'G'
            case 72: // 'H'
            case 73: // 'I'
            case 74: // 'J'
            case 75: // 'K'
                i += 4;
                break;

            default:
                i += 3;
                break;
            }
            int i1 = readByte(i);
            if(k >>> 24 == 66)
            {
                TypePath typepath = i1 != 0 ? new TypePath(b, i) : null;
                i += 1 + 2 * i1;
                i = a(i + 2, ac, true, methodvisitor.visitTryCatchAnnotation(k, typepath, readUTF8(i, ac), flag));
            } else
            {
                i = a(i + 3 + 2 * i1, ac, true, ((AnnotationVisitor) (null)));
            }
        }

        return ai;
    }

    private int a(Context context, int i)
    {
        int j = readInt(i);
        switch(j >>> 24)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 22: // '\026'
            j &= 0xffff0000;
            i += 2;
            break;

        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
            j &= 0xff000000;
            i++;
            break;

        case 64: // '@'
        case 65: // 'A'
            j &= 0xff000000;
            int k = readUnsignedShort(i + 1);
            context.l = new Label[k];
            context.m = new Label[k];
            context.n = new int[k];
            i += 3;
            for(int i1 = 0; i1 < k; i1++)
            {
                int j1 = readUnsignedShort(i);
                int k1 = readUnsignedShort(i + 2);
                context.l[i1] = readLabel(j1, context.h);
                context.m[i1] = readLabel(j1 + k1, context.h);
                context.n[i1] = readUnsignedShort(i + 4);
                i += 6;
            }

            break;

        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
            j &= 0xff0000ff;
            i += 4;
            break;

        default:
            j &= j >>> 24 >= 67 ? 0xff000000 : -256;
            i += 3;
            break;
        }
        int l = readByte(i);
        context.i = j;
        context.j = l != 0 ? new TypePath(b, i) : null;
        return i + 1 + 2 * l;
    }

    private void b(MethodVisitor methodvisitor, Context context, int i, boolean flag)
    {
        int j = b[i++] & 0xff;
        int k = Type.getArgumentTypes(context.g).length - j;
        int l;
        for(l = 0; l < k; l++)
        {
            AnnotationVisitor annotationvisitor = methodvisitor.visitParameterAnnotation(l, "Ljava/lang/Synthetic;", false);
            if(annotationvisitor != null)
                annotationvisitor.visitEnd();
        }

        char ac[] = context.c;
        for(; l < j + k; l++)
        {
            int i1 = readUnsignedShort(i);
            i += 2;
            for(; i1 > 0; i1--)
            {
                AnnotationVisitor annotationvisitor1 = methodvisitor.visitParameterAnnotation(l, readUTF8(i, ac), flag);
                i = a(i + 2, ac, true, annotationvisitor1);
            }

        }

    }

    private int a(int i, char ac[], boolean flag, AnnotationVisitor annotationvisitor)
    {
        int j = readUnsignedShort(i);
        i += 2;
        if(flag)
            for(; j > 0; j--)
                i = a(i + 2, ac, readUTF8(i, ac), annotationvisitor);

        else
            for(; j > 0; j--)
                i = a(i, ac, ((String) (null)), annotationvisitor);

        if(annotationvisitor != null)
            annotationvisitor.visitEnd();
        return i;
    }

    private int a(int i, char ac[], String s, AnnotationVisitor annotationvisitor)
    {
        if(annotationvisitor == null)
        {
            switch(b[i] & 0xff)
            {
            case 101: // 'e'
                return i + 5;

            case 64: // '@'
                return a(i + 3, ac, true, ((AnnotationVisitor) (null)));

            case 91: // '['
                return a(i + 1, ac, false, ((AnnotationVisitor) (null)));
            }
            return i + 3;
        }
        b[i++] & 0xff;
        JVM INSTR tableswitch 64 115: default 1225
    //                   64 545
    //                   65 1225
    //                   66 334
    //                   67 444
    //                   68 312
    //                   69 1225
    //                   70 312
    //                   71 1225
    //                   72 1225
    //                   73 312
    //                   74 312
    //                   75 1225
    //                   76 1225
    //                   77 1225
    //                   78 1225
    //                   79 1225
    //                   80 1225
    //                   81 1225
    //                   82 1225
    //                   83 408
    //                   84 1225
    //                   85 1225
    //                   86 1225
    //                   87 1225
    //                   88 1225
    //                   89 1225
    //                   90 370
    //                   91 570
    //                   92 1225
    //                   93 1225
    //                   94 1225
    //                   95 1225
    //                   96 1225
    //                   97 1225
    //                   98 1225
    //                   99 524
    //                   100 1225
    //                   101 498
    //                   102 1225
    //                   103 1225
    //                   104 1225
    //                   105 1225
    //                   106 1225
    //                   107 1225
    //                   108 1225
    //                   109 1225
    //                   110 1225
    //                   111 1225
    //                   112 1225
    //                   113 1225
    //                   114 1225
    //                   115 480;
           goto _L1 _L2 _L1 _L3 _L4 _L5 _L1 _L5 _L1 _L1 _L5 _L5 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L6 _L1 _L1 _L1 _L1 _L1 _L1 _L7 _L8 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L9 _L1 _L10 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L11
_L1:
        break; /* Loop/switch isn't completed */
_L5:
        annotationvisitor.visit(s, readConst(readUnsignedShort(i), ac));
        i += 2;
        break; /* Loop/switch isn't completed */
_L3:
        annotationvisitor;
        s;
        (byte)readInt(a[readUnsignedShort(i)]);
        JVM INSTR new #588 <Class Byte>;
        JVM INSTR dup ;
        Byte();
        visit();
        i += 2;
        break; /* Loop/switch isn't completed */
_L7:
        annotationvisitor.visit(s, readInt(a[readUnsignedShort(i)]) != 0 ? ((Object) (Boolean.TRUE)) : ((Object) (Boolean.FALSE)));
        i += 2;
        break; /* Loop/switch isn't completed */
_L6:
        annotationvisitor;
        s;
        (short)readInt(a[readUnsignedShort(i)]);
        JVM INSTR new #602 <Class Short>;
        JVM INSTR dup ;
        Short();
        visit();
        i += 2;
        break; /* Loop/switch isn't completed */
_L4:
        annotationvisitor;
        s;
        (char)readInt(a[readUnsignedShort(i)]);
        JVM INSTR new #607 <Class Character>;
        JVM INSTR dup ;
        Character();
        visit();
        i += 2;
        break; /* Loop/switch isn't completed */
_L11:
        annotationvisitor.visit(s, readUTF8(i, ac));
        i += 2;
        break; /* Loop/switch isn't completed */
_L10:
        annotationvisitor.visitEnum(s, readUTF8(i, ac), readUTF8(i + 2, ac));
        i += 4;
        break; /* Loop/switch isn't completed */
_L9:
        annotationvisitor.visit(s, Type.getType(readUTF8(i, ac)));
        i += 2;
        break; /* Loop/switch isn't completed */
_L2:
        i = a(i + 2, ac, true, annotationvisitor.visitAnnotation(s, readUTF8(i, ac)));
        break; /* Loop/switch isn't completed */
_L8:
        int j = readUnsignedShort(i);
        i += 2;
        if(j == 0)
            return a(i - 2, ac, false, annotationvisitor.visitArray(s));
        switch(b[i++] & 0xff)
        {
        case 66: // 'B'
            byte abyte0[] = new byte[j];
            for(int k = 0; k < j; k++)
            {
                abyte0[k] = (byte)readInt(a[readUnsignedShort(i)]);
                i += 3;
            }

            annotationvisitor.visit(s, abyte0);
            i--;
            break; /* Loop/switch isn't completed */

        case 90: // 'Z'
            boolean aflag[] = new boolean[j];
            for(int l = 0; l < j; l++)
            {
                aflag[l] = readInt(a[readUnsignedShort(i)]) != 0;
                i += 3;
            }

            annotationvisitor.visit(s, aflag);
            i--;
            break; /* Loop/switch isn't completed */

        case 83: // 'S'
            short aword0[] = new short[j];
            for(int i1 = 0; i1 < j; i1++)
            {
                aword0[i1] = (short)readInt(a[readUnsignedShort(i)]);
                i += 3;
            }

            annotationvisitor.visit(s, aword0);
            i--;
            break; /* Loop/switch isn't completed */

        case 67: // 'C'
            char ac1[] = new char[j];
            for(int j1 = 0; j1 < j; j1++)
            {
                ac1[j1] = (char)readInt(a[readUnsignedShort(i)]);
                i += 3;
            }

            annotationvisitor.visit(s, ac1);
            i--;
            break; /* Loop/switch isn't completed */

        case 73: // 'I'
            int ai[] = new int[j];
            for(int k1 = 0; k1 < j; k1++)
            {
                ai[k1] = readInt(a[readUnsignedShort(i)]);
                i += 3;
            }

            annotationvisitor.visit(s, ai);
            i--;
            break; /* Loop/switch isn't completed */

        case 74: // 'J'
            long al[] = new long[j];
            for(int l1 = 0; l1 < j; l1++)
            {
                al[l1] = readLong(a[readUnsignedShort(i)]);
                i += 3;
            }

            annotationvisitor.visit(s, al);
            i--;
            break; /* Loop/switch isn't completed */

        case 70: // 'F'
            float af[] = new float[j];
            for(int i2 = 0; i2 < j; i2++)
            {
                af[i2] = Float.intBitsToFloat(readInt(a[readUnsignedShort(i)]));
                i += 3;
            }

            annotationvisitor.visit(s, af);
            i--;
            break; /* Loop/switch isn't completed */

        case 68: // 'D'
            double ad[] = new double[j];
            for(int j2 = 0; j2 < j; j2++)
            {
                ad[j2] = Double.longBitsToDouble(readLong(a[readUnsignedShort(i)]));
                i += 3;
            }

            annotationvisitor.visit(s, ad);
            i--;
            break;

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            i = a(i - 3, ac, false, annotationvisitor.visitArray(s));
            break;
        }
        return i;
    }

    private void a(Context context)
    {
        String s = context.g;
        Object aobj[] = context.s;
        int i = 0;
        if((context.e & 8) == 0)
            if("<init>".equals(context.f))
                aobj[i++] = Opcodes.UNINITIALIZED_THIS;
            else
                aobj[i++] = readClass(header + 2, context.c);
        int j = 1;
        do
        {
            int k = j;
            switch(s.charAt(j++))
            {
            case 66: // 'B'
            case 67: // 'C'
            case 73: // 'I'
            case 83: // 'S'
            case 90: // 'Z'
                aobj[i++] = Opcodes.INTEGER;
                break;

            case 70: // 'F'
                aobj[i++] = Opcodes.FLOAT;
                break;

            case 74: // 'J'
                aobj[i++] = Opcodes.LONG;
                break;

            case 68: // 'D'
                aobj[i++] = Opcodes.DOUBLE;
                break;

            case 91: // '['
                for(; s.charAt(j) == '['; j++);
                if(s.charAt(j) == 'L')
                    for(j++; s.charAt(j) != ';'; j++);
                aobj[i++] = s.substring(k, ++j);
                break;

            case 76: // 'L'
                for(; s.charAt(j) != ';'; j++);
                aobj[i++] = s.substring(k + 1, j++);
                break;

            case 69: // 'E'
            case 71: // 'G'
            case 72: // 'H'
            case 75: // 'K'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            default:
                context.q = i;
                return;
            }
        } while(true);
    }

    private int a(int i, boolean flag, boolean flag1, Context context)
    {
        char ac[] = context.c;
        Label alabel[] = context.h;
        int j;
        if(flag)
        {
            j = b[i++] & 0xff;
        } else
        {
            j = 255;
            context.o = -1;
        }
        context.r = 0;
        int k;
        if(j < 64)
        {
            k = j;
            context.p = 3;
            context.t = 0;
        } else
        if(j < 128)
        {
            k = j - 64;
            i = a(context.u, 0, i, ac, alabel);
            context.p = 4;
            context.t = 1;
        } else
        {
            k = readUnsignedShort(i);
            i += 2;
            if(j == 247)
            {
                i = a(context.u, 0, i, ac, alabel);
                context.p = 4;
                context.t = 1;
            } else
            if(j >= 248 && j < 251)
            {
                context.p = 2;
                context.r = 251 - j;
                context.q -= context.r;
                context.t = 0;
            } else
            if(j == 251)
            {
                context.p = 3;
                context.t = 0;
            } else
            if(j < 255)
            {
                int l = flag1 ? context.q : 0;
                for(int j1 = j - 251; j1 > 0; j1--)
                    i = a(context.s, l++, i, ac, alabel);

                context.p = 1;
                context.r = j - 251;
                context.q += context.r;
                context.t = 0;
            } else
            {
                context.p = 0;
                int i1 = readUnsignedShort(i);
                i += 2;
                context.r = i1;
                context.q = i1;
                int k1 = 0;
                for(; i1 > 0; i1--)
                    i = a(context.s, k1++, i, ac, alabel);

                i1 = readUnsignedShort(i);
                i += 2;
                context.t = i1;
                k1 = 0;
                for(; i1 > 0; i1--)
                    i = a(context.u, k1++, i, ac, alabel);

            }
        }
        context.o += k + 1;
        readLabel(context.o, alabel);
        return i;
    }

    private int a(Object aobj[], int i, int j, char ac[], Label alabel[])
    {
        int k = b[j++] & 0xff;
        switch(k)
        {
        case 0: // '\0'
            aobj[i] = Opcodes.TOP;
            break;

        case 1: // '\001'
            aobj[i] = Opcodes.INTEGER;
            break;

        case 2: // '\002'
            aobj[i] = Opcodes.FLOAT;
            break;

        case 3: // '\003'
            aobj[i] = Opcodes.DOUBLE;
            break;

        case 4: // '\004'
            aobj[i] = Opcodes.LONG;
            break;

        case 5: // '\005'
            aobj[i] = Opcodes.NULL;
            break;

        case 6: // '\006'
            aobj[i] = Opcodes.UNINITIALIZED_THIS;
            break;

        case 7: // '\007'
            aobj[i] = readClass(j, ac);
            j += 2;
            break;

        default:
            aobj[i] = readLabel(readUnsignedShort(j), alabel);
            j += 2;
            break;
        }
        return j;
    }

    protected Label readLabel(int i, Label alabel[])
    {
        if(alabel[i] == null)
            alabel[i] = new Label();
        return alabel[i];
    }

    private int a()
    {
        int i = header + 8 + readUnsignedShort(header + 6) * 2;
        for(int j = readUnsignedShort(i); j > 0; j--)
        {
            for(int l = readUnsignedShort(i + 8); l > 0; l--)
                i += 6 + readInt(i + 12);

            i += 8;
        }

        i += 2;
        for(int k = readUnsignedShort(i); k > 0; k--)
        {
            for(int i1 = readUnsignedShort(i + 8); i1 > 0; i1--)
                i += 6 + readInt(i + 12);

            i += 8;
        }

        return i + 2;
    }

    private Attribute a(Attribute aattribute[], String s, int i, int j, char ac[], int k, Label alabel[])
    {
        for(int l = 0; l < aattribute.length; l++)
            if(aattribute[l].type.equals(s))
                return aattribute[l].read(this, i, j, ac, k, alabel);

        return (new Attribute(s)).read(this, i, j, null, -1, null);
    }

    public int getItemCount()
    {
        return a.length;
    }

    public int getItem(int i)
    {
        return a[i];
    }

    public int getMaxStringLength()
    {
        return d;
    }

    public int readByte(int i)
    {
        return b[i] & 0xff;
    }

    public int readUnsignedShort(int i)
    {
        byte abyte0[] = b;
        return (abyte0[i] & 0xff) << 8 | abyte0[i + 1] & 0xff;
    }

    public short readShort(int i)
    {
        byte abyte0[] = b;
        return (short)((abyte0[i] & 0xff) << 8 | abyte0[i + 1] & 0xff);
    }

    public int readInt(int i)
    {
        byte abyte0[] = b;
        return (abyte0[i] & 0xff) << 24 | (abyte0[i + 1] & 0xff) << 16 | (abyte0[i + 2] & 0xff) << 8 | abyte0[i + 3] & 0xff;
    }

    public long readLong(int i)
    {
        long l = readInt(i);
        long l1 = (long)readInt(i + 4) & 0xffffffffL;
        return l << 32 | l1;
    }

    public String readUTF8(int i, char ac[])
    {
        int j = readUnsignedShort(i);
        if(i == 0 || j == 0)
            return null;
        String s = c[j];
        if(s != null)
        {
            return s;
        } else
        {
            i = a[j];
            return c[j] = a(i + 2, readUnsignedShort(i), ac);
        }
    }

    private String a(int i, int j, char ac[])
    {
        int k = i + j;
        byte abyte0[] = b;
        int l = 0;
        int i1 = 0;
        char c1 = '\0';
        do
            if(i < k)
            {
                int j1 = abyte0[i++];
                switch(i1)
                {
                case 0: // '\0'
                    j1 &= 0xff;
                    if(j1 < 128)
                        ac[l++] = (char)j1;
                    else
                    if(j1 < 224 && j1 > 191)
                    {
                        c1 = (char)(j1 & 0x1f);
                        i1 = 1;
                    } else
                    {
                        c1 = (char)(j1 & 0xf);
                        i1 = 2;
                    }
                    break;

                case 1: // '\001'
                    ac[l++] = (char)(c1 << 6 | j1 & 0x3f);
                    i1 = 0;
                    break;

                case 2: // '\002'
                    c1 = (char)(c1 << 6 | j1 & 0x3f);
                    i1 = 1;
                    break;
                }
            } else
            {
                return new String(ac, 0, l);
            }
        while(true);
    }

    public String readClass(int i, char ac[])
    {
        return readUTF8(a[readUnsignedShort(i)], ac);
    }

    public Object readConst(int i, char ac[])
    {
        int j = a[i];
        b[j - 1];
        JVM INSTR tableswitch 3 16: default 177
    //                   3 84
    //                   4 99
    //                   5 117
    //                   6 132
    //                   7 150
    //                   8 160
    //                   9 177
    //                   10 177
    //                   11 177
    //                   12 177
    //                   13 177
    //                   14 177
    //                   15 177
    //                   16 167;
           goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L8
_L2:
        readInt(j);
        JVM INSTR new #671 <Class Integer>;
        JVM INSTR dup ;
        Integer();
        return;
_L3:
        Float.intBitsToFloat(readInt(j));
        JVM INSTR new #82  <Class Float>;
        JVM INSTR dup ;
        Float();
        return;
_L4:
        readLong(j);
        JVM INSTR new #676 <Class Long>;
        JVM INSTR dup ;
        Long();
        return;
_L5:
        Double.longBitsToDouble(readLong(j));
        JVM INSTR new #98  <Class Double>;
        JVM INSTR dup ;
        Double();
        return;
_L6:
        return Type.getObjectType(readUTF8(j, ac));
_L7:
        return readUTF8(j, ac);
_L8:
        return Type.getMethodType(readUTF8(j, ac));
_L1:
        int k = readByte(j);
        int ai[] = a;
        int l = ai[readUnsignedShort(j + 1)];
        boolean flag = b[l - 1] == 11;
        String s = readClass(l, ac);
        l = ai[readUnsignedShort(l + 2)];
        String s1 = readUTF8(l, ac);
        String s2 = readUTF8(l + 2, ac);
        return new Handle(k, s, s1, s2, flag);
    }

    public static final int SKIP_CODE = 1;
    public static final int SKIP_DEBUG = 2;
    public static final int SKIP_FRAMES = 4;
    public static final int EXPAND_FRAMES = 8;
    public final byte b[];
    private final int a[];
    private final String c[];
    private final int d;
    public final int header;
}
