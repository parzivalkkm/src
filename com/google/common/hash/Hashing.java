// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hashing.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.security.Key;
import java.util.*;
import java.util.zip.*;
import javax.crypto.spec.SecretKeySpec;

// Referenced classes of package com.google.common.hash:
//            HashFunction, Murmur3_32HashFunction, Murmur3_128HashFunction, SipHashFunction, 
//            MacHashFunction, HashCode, Crc32cHashFunction, FarmHashFingerprint64, 
//            AbstractCompositeHashFunction, Hasher, ChecksumHashFunction, ImmutableSupplier, 
//            MessageDigestHashFunction

public final class Hashing
{
    private static final class LinearCongruentialGenerator
    {

        public double nextDouble()
        {
            state = 0x27bb2ee687b0b0fdL * state + 1L;
            return (double)((int)(state >>> 33) + 1) / 2147483648D;
        }

        private long state;

        public LinearCongruentialGenerator(long seed)
        {
            state = seed;
        }
    }

    private static final class ConcatenatedHashFunction extends AbstractCompositeHashFunction
    {

        HashCode makeHash(Hasher hashers[])
        {
            byte bytes[] = new byte[bits() / 8];
            int i = 0;
            Hasher ahasher[] = hashers;
            int j = ahasher.length;
            for(int k = 0; k < j; k++)
            {
                Hasher hasher = ahasher[k];
                HashCode newHash = hasher.hash();
                i += newHash.writeBytesTo(bytes, i, newHash.bits() / 8);
            }

            return HashCode.fromBytesNoCopy(bytes);
        }

        public int bits()
        {
            int bitSum = 0;
            HashFunction ahashfunction[] = functions;
            int i = ahashfunction.length;
            for(int j = 0; j < i; j++)
            {
                HashFunction function = ahashfunction[j];
                bitSum += function.bits();
            }

            return bitSum;
        }

        public boolean equals(Object object)
        {
            if(object instanceof ConcatenatedHashFunction)
            {
                ConcatenatedHashFunction other = (ConcatenatedHashFunction)object;
                return Arrays.equals(functions, other.functions);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Arrays.hashCode(functions);
        }

        private transient ConcatenatedHashFunction(HashFunction functions[])
        {
            super(functions);
            HashFunction ahashfunction[] = functions;
            int i = ahashfunction.length;
            for(int j = 0; j < i; j++)
            {
                HashFunction function = ahashfunction[j];
                Preconditions.checkArgument(function.bits() % 8 == 0, "the number of bits (%s) in hashFunction (%s) must be divisible by 8", function.bits(), function);
            }

        }

    }

    static abstract class ChecksumType extends Enum
        implements ImmutableSupplier
    {

        public static ChecksumType[] values()
        {
            return (ChecksumType[])$VALUES.clone();
        }

        public static ChecksumType valueOf(String name)
        {
            return (ChecksumType)Enum.valueOf(com/google/common/hash/Hashing$ChecksumType, name);
        }

        public static final ChecksumType CRC_32;
        public static final ChecksumType ADLER_32;
        public final HashFunction hashFunction;
        private static final ChecksumType $VALUES[];

        static 
        {
            CRC_32 = new ChecksumType("CRC_32", 0, "Hashing.crc32()") {

                public Checksum get()
                {
                    return new CRC32();
                }

                public volatile Object get()
                {
                    return get();
                }

            }
;
            ADLER_32 = new ChecksumType("ADLER_32", 1, "Hashing.adler32()") {

                public Checksum get()
                {
                    return new Adler32();
                }

                public volatile Object get()
                {
                    return get();
                }

            }
;
            $VALUES = (new ChecksumType[] {
                CRC_32, ADLER_32
            });
        }

        private ChecksumType(String s, int i, String toString)
        {
            super(s, i);
            hashFunction = new ChecksumHashFunction(this, 32, toString);
        }

    }

    private static class Sha512Holder
    {

        static final HashFunction SHA_512 = new MessageDigestHashFunction("SHA-512", "Hashing.sha512()");


        private Sha512Holder()
        {
        }
    }

    private static class Sha384Holder
    {

        static final HashFunction SHA_384 = new MessageDigestHashFunction("SHA-384", "Hashing.sha384()");


        private Sha384Holder()
        {
        }
    }

    private static class Sha256Holder
    {

        static final HashFunction SHA_256 = new MessageDigestHashFunction("SHA-256", "Hashing.sha256()");


        private Sha256Holder()
        {
        }
    }

    private static class Sha1Holder
    {

        static final HashFunction SHA_1 = new MessageDigestHashFunction("SHA-1", "Hashing.sha1()");


        private Sha1Holder()
        {
        }
    }

    private static class Md5Holder
    {

        static final HashFunction MD5 = new MessageDigestHashFunction("MD5", "Hashing.md5()");


        private Md5Holder()
        {
        }
    }


    public static HashFunction goodFastHash(int minimumBits)
    {
        int bits = checkPositiveAndMakeMultipleOf32(minimumBits);
        if(bits == 32)
            return Murmur3_32HashFunction.GOOD_FAST_HASH_32;
        if(bits <= 128)
            return Murmur3_128HashFunction.GOOD_FAST_HASH_128;
        int hashFunctionsNeeded = (bits + 127) / 128;
        HashFunction hashFunctions[] = new HashFunction[hashFunctionsNeeded];
        hashFunctions[0] = Murmur3_128HashFunction.GOOD_FAST_HASH_128;
        int seed = GOOD_FAST_HASH_SEED;
        for(int i = 1; i < hashFunctionsNeeded; i++)
        {
            seed += 0x596f0ddf;
            hashFunctions[i] = murmur3_128(seed);
        }

        return new ConcatenatedHashFunction(hashFunctions);
    }

    public static HashFunction murmur3_32(int seed)
    {
        return new Murmur3_32HashFunction(seed);
    }

    public static HashFunction murmur3_32()
    {
        return Murmur3_32HashFunction.MURMUR3_32;
    }

    public static HashFunction murmur3_128(int seed)
    {
        return new Murmur3_128HashFunction(seed);
    }

    public static HashFunction murmur3_128()
    {
        return Murmur3_128HashFunction.MURMUR3_128;
    }

    public static HashFunction sipHash24()
    {
        return SipHashFunction.SIP_HASH_24;
    }

    public static HashFunction sipHash24(long k0, long k1)
    {
        return new SipHashFunction(2, 4, k0, k1);
    }

    /**
     * @deprecated Method md5 is deprecated
     */

    public static HashFunction md5()
    {
        return Md5Holder.MD5;
    }

    /**
     * @deprecated Method sha1 is deprecated
     */

    public static HashFunction sha1()
    {
        return Sha1Holder.SHA_1;
    }

    public static HashFunction sha256()
    {
        return Sha256Holder.SHA_256;
    }

    public static HashFunction sha384()
    {
        return Sha384Holder.SHA_384;
    }

    public static HashFunction sha512()
    {
        return Sha512Holder.SHA_512;
    }

    public static HashFunction hmacMd5(Key key)
    {
        return new MacHashFunction("HmacMD5", key, hmacToString("hmacMd5", key));
    }

    public static HashFunction hmacMd5(byte key[])
    {
        return hmacMd5(((Key) (new SecretKeySpec((byte[])Preconditions.checkNotNull(key), "HmacMD5"))));
    }

    public static HashFunction hmacSha1(Key key)
    {
        return new MacHashFunction("HmacSHA1", key, hmacToString("hmacSha1", key));
    }

    public static HashFunction hmacSha1(byte key[])
    {
        return hmacSha1(((Key) (new SecretKeySpec((byte[])Preconditions.checkNotNull(key), "HmacSHA1"))));
    }

    public static HashFunction hmacSha256(Key key)
    {
        return new MacHashFunction("HmacSHA256", key, hmacToString("hmacSha256", key));
    }

    public static HashFunction hmacSha256(byte key[])
    {
        return hmacSha256(((Key) (new SecretKeySpec((byte[])Preconditions.checkNotNull(key), "HmacSHA256"))));
    }

    public static HashFunction hmacSha512(Key key)
    {
        return new MacHashFunction("HmacSHA512", key, hmacToString("hmacSha512", key));
    }

    public static HashFunction hmacSha512(byte key[])
    {
        return hmacSha512(((Key) (new SecretKeySpec((byte[])Preconditions.checkNotNull(key), "HmacSHA512"))));
    }

    private static String hmacToString(String methodName, Key key)
    {
        return String.format("Hashing.%s(Key[algorithm=%s, format=%s])", new Object[] {
            methodName, key.getAlgorithm(), key.getFormat()
        });
    }

    public static HashFunction crc32c()
    {
        return Crc32cHashFunction.CRC_32_C;
    }

    public static HashFunction crc32()
    {
        return ChecksumType.CRC_32.hashFunction;
    }

    public static HashFunction adler32()
    {
        return ChecksumType.ADLER_32.hashFunction;
    }

    public static HashFunction farmHashFingerprint64()
    {
        return FarmHashFingerprint64.FARMHASH_FINGERPRINT_64;
    }

    public static int consistentHash(HashCode hashCode, int buckets)
    {
        return consistentHash(hashCode.padToLong(), buckets);
    }

    public static int consistentHash(long input, int buckets)
    {
        Preconditions.checkArgument(buckets > 0, "buckets must be positive: %s", buckets);
        LinearCongruentialGenerator generator = new LinearCongruentialGenerator(input);
        int candidate = 0;
        do
        {
            int next = (int)((double)(candidate + 1) / generator.nextDouble());
            if(next >= 0 && next < buckets)
                candidate = next;
            else
                return candidate;
        } while(true);
    }

    public static HashCode combineOrdered(Iterable hashCodes)
    {
        Iterator iterator = hashCodes.iterator();
        Preconditions.checkArgument(iterator.hasNext(), "Must be at least 1 hash code to combine.");
        int bits = ((HashCode)iterator.next()).bits();
        byte resultBytes[] = new byte[bits / 8];
        for(Iterator iterator1 = hashCodes.iterator(); iterator1.hasNext();)
        {
            HashCode hashCode = (HashCode)iterator1.next();
            byte nextBytes[] = hashCode.asBytes();
            Preconditions.checkArgument(nextBytes.length == resultBytes.length, "All hashcodes must have the same bit length.");
            int i = 0;
            while(i < nextBytes.length) 
            {
                resultBytes[i] = (byte)(resultBytes[i] * 37 ^ nextBytes[i]);
                i++;
            }
        }

        return HashCode.fromBytesNoCopy(resultBytes);
    }

    public static HashCode combineUnordered(Iterable hashCodes)
    {
        Iterator iterator = hashCodes.iterator();
        Preconditions.checkArgument(iterator.hasNext(), "Must be at least 1 hash code to combine.");
        byte resultBytes[] = new byte[((HashCode)iterator.next()).bits() / 8];
        for(Iterator iterator1 = hashCodes.iterator(); iterator1.hasNext();)
        {
            HashCode hashCode = (HashCode)iterator1.next();
            byte nextBytes[] = hashCode.asBytes();
            Preconditions.checkArgument(nextBytes.length == resultBytes.length, "All hashcodes must have the same bit length.");
            int i = 0;
            while(i < nextBytes.length) 
            {
                resultBytes[i] += nextBytes[i];
                i++;
            }
        }

        return HashCode.fromBytesNoCopy(resultBytes);
    }

    static int checkPositiveAndMakeMultipleOf32(int bits)
    {
        Preconditions.checkArgument(bits > 0, "Number of bits must be positive");
        return bits + 31 & 0xffffffe0;
    }

    public static transient HashFunction concatenating(HashFunction first, HashFunction second, HashFunction rest[])
    {
        List list = new ArrayList();
        list.add(first);
        list.add(second);
        list.addAll(Arrays.asList(rest));
        return new ConcatenatedHashFunction((HashFunction[])list.toArray(new HashFunction[0]));
    }

    public static HashFunction concatenating(Iterable hashFunctions)
    {
        Preconditions.checkNotNull(hashFunctions);
        List list = new ArrayList();
        HashFunction hashFunction;
        for(Iterator iterator = hashFunctions.iterator(); iterator.hasNext(); list.add(hashFunction))
            hashFunction = (HashFunction)iterator.next();

        Preconditions.checkArgument(list.size() > 0, "number of hash functions (%s) must be > 0", list.size());
        return new ConcatenatedHashFunction((HashFunction[])list.toArray(new HashFunction[0]));
    }

    private Hashing()
    {
    }

    static final int GOOD_FAST_HASH_SEED = (int)System.currentTimeMillis();

}
