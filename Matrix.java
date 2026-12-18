import java.util.Arrays;

public class Matrix {
    public static void main(String[] args) {
        
        // 3-by-4
        double[][] A = {{23, 23, -21, -12}, {-10, 19, -22, -19}, {-7, -9, 21, -9}};
        // 3-by-4
        double[][] B = {{-1, -7, -23, -10}, {5, 19, -6, -6}, {-18, 6, 0, 22}};
        // 4-by-3
        double[][] C = {{23, -18, -7}, {-5, 17, -23}, {-15, -21, 17}, {10, -22, -23}};
        // 2-by-5
        double[][] D = {{23, 10, 3, 17, -2}, {16, 13, -11, 14, -19}};
        // 5-by-3
        double[][] E = {{-14, 1, 3}, {-12, 16, 10}, {-16, 24, 8}, {-9, 2, -18}, {-7, -20, -1}};
        // 2-by-2
        double[][] F = {{-18, 6}, {-24, -18}};
        // 3-by-3
        double[][] G = {{21, 10, -20}, {-1, -1, 11}, {2, 20, 2}};
        // 4-by-4
        double[][] H = {{19, -14, -4, -5}, {-22, 5, -10, 13}, {-19, 8, -6, 23}, {12, -6, 18, -6}};
        // 5-by-5
        double[][] I = {{-17, -18, 19, 12, 8}, {-19, -24, 0, -22, 10}, {5, 13, 22, 2, -8}, {-14, -22, -16, -13, -8}, {-21, 11, 18, 15, 17}};
        // 6-by-6
        double[][] J = {{12, -2, -1, 10, -3, 14}, {4, -6, 5, -3, 23, -2}, {18, -2, 10, -15, 2, -16}, {-13, 8, 5, -15, -10, -4}, {-20, 10, -5, -7, -5, 3}, {21, 5, 15, 5, 7, 22}};
        // 10-by-10
        double[][] K = {{17, 17, 3, -19, 20, -1, -24, -20, -11, 6}, {12, -5, 8, -5, 6, 13, 15, 8, -15, 2}, {-13, -2, -18, 8, 6, 9, -1, 17, -11, -8}, {-15, -23, -21, 14, -1, -3, -4, 15, 24, 9}, {-3, -12, 2, 19, -16, 21, 6, -9, 6, 14}, {21, -17, -6, -12, -8, -11, -9, 13, -24, 8}, {18, 1, 13, -9, 11, -1, -7, -22, 17, -12}, {13, -15, -12, 17, -4, -5, 15, -3, -18, -13}, {10, 7, 17, 3, -6, -12, 12, -5, 11, 5}, {-21, 6, 0, -14, 3, 14, 15, 19, -7, -14}};
        // 10-by-10
        double[][] L = {{-19, 2, 5, -18, 13, -3, 4, 9, -9, -10}, {-8, -7, 20, -5, -11, -22, -19, -7, 19, 24}, {-15, 15, 2, -14, -2, -11, 17, 7, -3, 11}, {-12, 16, -23, 19, -3, 9, 19, 18, -23, -22}, {-3, 8, 10, 6, -12, 4, -24, -19, 3, 22}, {9, -22, -7, -6, 11, -8, 3, 1, 18, -3}, {21, 1, -13, 4, -16, 12, -8, 7, -9, -1}, {11, 8, 2, 16, -6, 0, 19, 3, 18, -20}, {-12, -15, 7, 2, -5, -7, 13, -4, 17, -24}, {9, -23, -2, 7, 23, -24, 5, 5, 18, -2}};
        // 10-by-10
        double[][] M = {{-19, 22, -7, -8, -19, 20, -18, -18, 7, 12}, {-15, -22, 1, 4, 5, -14, 7, 2, 17, 3}, {-2, 9, 6, 5, -21, -14, -16, -14, -6, -1}, {-6, 15, -12, -1, 22, -19, -2, 6, 3, 1}, {17, 17, 17, 21, -5, 6, -21, 13, 1, -7}, {-20, 14, 24, 22, -7, 2, -9, -14, -3, -5}, {-19, 12, 1, -12, 2, 7, 10, -9, -9, 10}, {-9, -4, 4, 17, -9, -9, -12, -19, -19, 17}, {10, 13, -9, 22, 5, -4, 7, 7, -21, -7}, {-34, 0, -6, -4, -14, 6, -11, -16, 24, 15}};
        // 10-by-10
        double[][] N = {{15, 3, 19, 1, 10, 8, -11, -2, 2, 16}, {1, -24, 13, -17, 20, -6, 8, -16, 0, -17}, {18, -4, -11, 17, 14, -5, 12, -21, -19, 23}, {-21, -7, 11, -22, -22, 23, -5, -12, 7, -21}, {-22, 9, -6, -13, 21, 3, -2, -15, -21, 11}, {-1, 5, -8, -21, 13, 8, -11, -7, 14, 5}, {-10, -13, 10, 23, -11, 19, -14, -8, -17, 8}, {-16, -6, 5, 18, 20, 24, 1, 17, 18, 5}, {13, 14, 21, -1, 11, -12, -6, -20, -4, -17}, {3, -7, 23, 14, 4, -24, 10, -19, -11, 1}};


        double[][] Coeffs = { {501, 228}, {23, -901} };
        double[][] Constants = {{1043, -371}};
        // matPrint(matMult(inverse(Coeffs), Constants));

        // double[][] Coeffs = { {12, -2, 13}, {3, 4, -97}, {71, -70, -101} };
        // double[][] Constants = { {127, 0, -981} };
        matPrint(matMult(inverse(Coeffs), Constants));
        matPrint(matMult(Constants, inverse(Coeffs)));

        


        // system of equations
        // a + 2b - 2c = -15
        // wa + b - 5c = 21
        // a - 4b +c = 19
        // coeffs = {}
            // {1 2 -2}
            // {2 1 -5}
            // {1 -4 1}
        // constants = {{-15} {-21} {18}}
        // variables = {{a} {b} {c}}
        // variables = inverseConstants * constants
    }

    public static double[][] rowSwapId(int n, int i, int j) {
        double[][] Id = identity(n);
        double[] transit = Id[i];
        Id[i] = Id[j];
        Id[j] = transit;
        return Id;
    }

    public static double[][] identity(int n) {
        double[][] C = new double[n][n];
        for (int i = 0; i < n; i++) {
            C[i][i] = 1;
        }
        return C;
    }
    
    public static double[][] identity(double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            C[i][i] = 1;
        }
        return C;
    }
    
    public static double[][] lowerZeros(double[][] C, double[][] I) {
        double cancel = 0.0;
        for (int pivot = 0; pivot < C.length-1; pivot++) {
            if (inverseCheck(pivot, C, I)) {
                return null;
            }

            for (int i = pivot+1; i < C.length; i++) {
                cancel = -(C[i][pivot] / C[pivot][pivot]);
                
                for (int j = 0; j < C.length; j++) {
                    C[i][j] += cancel * C[pivot][j];
                
                    I[i][j] += cancel * I[pivot][j];
                }
            }
        }
        double[][] x = new double[2][3];
        return x;
    }
    
    public static void upperZeros(double[][] C, double[][] I) {
        double cancel = 0.0;
        for (int pivot = C.length-1; pivot > 0; pivot--) {
            
            for (int i = pivot-1; i >= 0; i--) {
                cancel = -(C[i][pivot] / C[pivot][pivot]);

                for (int j = C.length-1; j >= 0; j--) {
                    C[i][j] += cancel * C[pivot][j];

                    I[i][j] += cancel * I[pivot][j];
                }
            }
        }
    }
    
    public static void diaganolOnes(double[][] C, double[][] I) {
        for (int pivot = 0; pivot < C.length; pivot++) {
            double n = (1.0 / C[pivot][pivot]);
            C[pivot] = scalarMult(n, C[pivot]);
            I[pivot] = scalarMult(n, I[pivot]);
        }
    }
    
    public static boolean inverseCheck(int pivot, double[][] C, double[][] Inv) {
        // for (int pivot = 0; pivot < C.length-1; pivot++) {
        // StdOut.print("Hello?");
        if (C[pivot][pivot] < 0.000000000001) {
            if (pivot == C.length-1) return true;
            int swap = -1;
            int k;
            for (k = pivot + 1; k < C.length; k++) {
                if (C[k][pivot] > 0.0000000000001) {
                    swap = k;
                    break;
                }
            }
            if (k != swap) return true;
            
            else {
                // StdOut.print("swap");
                double[] transit = C[pivot];
                double[] itransit = Inv[pivot];
                C[pivot] = C[swap];
                C[swap] = transit;
                Inv[pivot] = Inv[swap];
                Inv[swap] = itransit;
            }
        }
        return false;
    }

    public static double[][] inverse(double[][] A) {
        double[][] C = new double[A.length][A.length];
        double[][] Inv = identity(A.length);
        
        C = copy(A);

        double[][] x = lowerZeros(C, Inv);
        if (x == null) return null;

        upperZeros(C, Inv);

        diaganolOnes(C, Inv);
        // StdOut.println("diagaol ones");

        return Inv;
    }
    
    public static double[][] copy(double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                C[i][j] = A[i][j];
            }
        }
        return C;
    }
    
    
    public static double[][] matMult(double[][] A, double[][] B) {
        double[][] C = new double[A.length][B[0].length];
        if (A[0].length != B.length) return null;
        
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                for (int n = 0; n < A[0].length; n++) {
                    C[i][j] += A[i][n] * B[n][j];
                }
            }
        }
        return C;
    }
    
    public static double[][] transpose(double[][] A) {
        // System.out.println(Arrays.deepToString(A));
        double[][] C = new double[A[0].length][A.length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                C[j][i] = A[i][j];
            }
        }
        // System.out.println(Arrays.deepToString(C));
        return C;
    }
    
    
    public static void matPrint(double[][] A) {
        if (A == null)
            StdOut.println(null);
        else {
            for (int i = 0; i < A.length; i++) {
                for (int j = 0; j < A[0].length; j++) {
                    StdOut.print(round(A[i][j], 6));
                    StdOut.print(" ");
                }
                StdOut.println(" ");
            }
            StdOut.println();
        }
    }
    
    // public static void matPrint(double[] A) {
    //     StdOut.println(Arrays.toString(A));
    // }
    
    public static double[][] scalarMult(int n, double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = n * A[i][j];
            }
        }
        return C;
    }
    
    public static double[][] scalarMult(double n, double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = n * A[i][j];
            }
        }
        return C;
    }
    
    public static double[] scalarMult(int n, double[] A) {
        double[] C = new double[A.length];
        for (int i = 0; i < C.length; i++) {
            C[i] = A[i] * n;
        }
        return C;
    }
    
    public static double[] scalarMult(double n, double[] A) {
        double[] C = new double[A.length];
        for (int i = 0; i < C.length; i++) {
            C[i] = A[i] * n;
        }
        return C;
    }
    
    public static double[][] matAdd(double[][] A, double[][] B) {
        // StdOut.print(B[0].length);
        double[][] C = new double[A.length][A[0].length];
        // if (!(A.length == B.length) || !(A[0].length == B[0].length)) {
            // return null;
        // }
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }
    
    // public static double[] matAdd(double[] A, double[] B) {
    //     double[] C = new double[A.length];
    //     if (!(A.length == B.length)) {
    //         return null;
    //     }
    //     for (int i = 0; i < C.length; i++) {
    //         C[i] = A[i] + B[i];
    //     }
    //     return C;
    // }
    
    public static double[][] matSubtr(double[][] A, double[][] B) {
        return matAdd(A, (scalarMult(-1, B)));
    }
    
    // public static double[] matSubtr(double[] A, double[] B) {
    //     return matAdd(A, (scalarMult(B, -1)));
    // }

    public static boolean isIdentity(double[][] A) {
        int n = A.length;
        double TOLERANCE = 0.000001;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    if (Math.abs(A[i][j] - 1.0) > TOLERANCE) return false;
                }
                if (i != j) {
                    if (Math.abs(A[i][j]) > TOLERANCE) return false;
                }
            }
        }
        return true;
    }
    public static double round(double value, int places) {
        // from Stack Overflow
        // stackoverflow.com/questions/2808535/round-a-double-to-n-decimal-places
        if (places < 0) throw new IllegalArgumentException();
        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }


    
}
