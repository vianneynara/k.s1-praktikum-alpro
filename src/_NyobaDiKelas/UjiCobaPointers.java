package _NyobaDiKelas;

import java.util.Arrays;

public class UjiCobaPointers {

    public static void main(String[] args) {
        new UjiCobaPointers().run();
    }

    void run() {
        // 1) Primitive: copy by value (tidak ada "pointer" ke x)
        int x = 10;
        int y = x;      // y menyalin nilai x
        y++;
        System.out.println("Primitive -> x=" + x + ", y=" + y + " (x tidak berubah)");

        System.out.println("-----");

        // 2) Wrapper (Integer): adalah objek, tapi immutable (assignment membuat objek baru)
        Integer ix = 10;
        Integer iy = ix;      // mereferensikan objek yang sama awalnya
        iy = iy + 1;          // membuat objek Integer baru (karena immutable)
        System.out.println("Wrapper   -> ix=" + ix + ", iy=" + iy + " (ix tidak berubah karena immutable)");

        System.out.println("-----");

        // 3) Array: reference type (aliasing)
        int[] array1 = new int[3];
        array1[0] = 42;
        int[] array2 = array1;  // array2 mereferensikan array1
        array2[1] = 99;         // perubahan via array2 terlihat di array1
        System.out.println("Array ref -> array1 == array2 ? " + (array1 == array2));
        System.out.println("array1 toString: " + array1);
        System.out.println("array2 toString: " + array2);
        System.out.println("array1 contents: " + Arrays.toString(array1));

        System.out.println("-----");

		//3b Array manual copy

        // 4) Object: reference type (aliasing), ubah field lewat b memengaruhi a
        Dummy a = new Dummy(1);
        Dummy b = a;                // b mereferensikan objek yang sama dengan a
        b.nilai = 7;                // mengubah field akan terlihat oleh a
        System.out.println("Obj ref   -> a.nilai=" + a.nilai + ", b.nilai=" + b.nilai);
        System.out.println("a == b ? " + (a == b));

        // Cetak "alamat" gaya Java: class@hex(identityHash)
        System.out.println("a identity: " + a);
        System.out.println("b identity: " + b);
        System.out.println("a identityHash(hex): " + Integer.toHexString(System.identityHashCode(a)));
        System.out.println("b identityHash(hex): " + Integer.toHexString(System.identityHashCode(b)));

        // Objek lain dengan nilai sama tapi identitas berbeda
        Dummy c = new Dummy(7);
        System.out.println("c identity: " + c);
        System.out.println("a == c ? " + (a == c));
    }

    class Dummy {
        int nilai;

        Dummy(int nilai) {
            this.nilai = nilai;
        }

        @Override
        public String toString() {
            // Meniru format "alamat" default: ClassName@hexHash menggunakan identity hash
            return getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(this));
        }
    }
}