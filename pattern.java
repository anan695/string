import java.util.*;

// public class pattern {
//     public static void main(String[] args){
        // int n=4;
        // int m=5;
        //outer loop
//         for(int i=1;i<=n;i++){
//             //inner loop
//             for(int j=1;j<=m;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//     }
// }


//rectangle pattern
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=m;j++){
//         //cell -> (i,j)
//         if(i==1 || j==1||i==n||j==m){
//             System.out.print("*");
//         }
//         else{
//             System.out.print(" ");
//         }
//     }
//     System.out.println();
// }
//     }
// }


//Pattern printing
// int n=4;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
//         System.out.print("*");

//     }
//     System.out.println();
// }
//     }
// }

//reverse form mai
// for(int i=n;i>=1;i--){
//     for(int j=1;j<=i;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }
//     }
// }

//Inverted half pyramid
// int n=4;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-1;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }
//     }
// }


//Half pyramid with numbers
// int n=5;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
//         System.out.print(j+" "+j);
//     }
//     System.out.println( );
// }
//     }
// }

//inverted half pyramid wit numbers
// int n=5;
// for(int i=1; i<=n; i++){
//     for(int j=1;j<=n-i+1;j++){
//         System.out.print(j);
//     }
//     System.out.println();

// }
//     }
// }


//Floyds Traingle
// int n=5;
// int number=1;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
//         System.out.print(number+" ");
//         number++;
//     }
//     System.out.println();
// }
//     }
// }


//0-1 traingle
// int n=5;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
//         int sum=i+j;
//         if(sum%2==0){
//             System.out.print("1 ");
//         }
//         else{
//             System.out.print("0 ");
//         }
//     }
//     System.out.println();
// }
//     }
// }


//Butterfly pattern
// public class pattern {

//     public static void main(String[] args) {
//         int n=5;
//         //upper half print karenge pehle
//         for(int i=1;i<=n;i++){
//             //first part
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             //ab spaces print karwainge
//             int spaces=2* (n-i);
//             for(int j=1;j<=spaces;j++){
//                 System.out.print(" ");
//             }
            //second part
//             for(int j=1;j<=i;j++){
//                 System.out.println("*");

//             }
//             System.out.println();
//         }
//         //lower half
//          for(int i=n;i>=1;i--){
//             //first part
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             //ab spaces print karwainge
//             int spaces=2* (n-i);
//             for(int j=1;j<=spaces;j++){
//                 System.out.print(" ");
//             }
//             //second part
//             for(int j=1;j<=i;j++){
//                 System.out.println("*");

//             }
//             System.out.println();
//         }


//     }
// }


//solid rhombus
// public class pattern {

//     public static void main(String[] args) {
// //         int n=5;
// //         for(int i=1;i<=n;i++){
// //             for(int j=1;j<=n-i;j++){
// //                 System.out.print(" ");
// //             }
// //             for(int j=1;j<5;j++){
// //                 System.out.print("*");
// //             }
// //             System.out.println();
// //         }
// //     }
// // }

// //number pyramid
// int n=5;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//         System.out.print(i+" ");
//     }
//     System.out.println();

// }
//     }
// }

//palindromic pattern
// public class pattern {

//         public static void main(String[] args) {
//                 int n=5;
//                 for(int i=1;i<=n;i++){
//                         for(int j=1;j<=n-i;j++){
//                                 System.out.print(" ");
//                         }
//                         for(int j=i;j>=1;j--){
//                                 System.out.print(j);
//                         }
//                         for(int j=1;j<=i;j++){
//                                 System.out.print(j);
//                         }
//                         System.out.println();
//                 }
//         }
// }


// //Diamond pattern
// public class pattern {

//         public static void main(String[] args) {
//                 int n=4;
//                 for(int i=1;i<=n;i++){
//                         for(int j=1;j<=n-i;j++){
//                                 System.out.print(" ");
//                         }
//                         //ab stars print karwainge
//                         for(int j=1;j<=2*i-1;j++){
//                                 System.out.print("*");
//                         }
//                         System.out.println();
//                 }
//                 //lower half
//                 for(int i=n;i<=n;i++){
//                         for(int j=1;j<=n-i;j++){
//                                 System.out.print(" ");
//                         }
//                         //ab stars print karwainge
//                         for(int j=1;j<=2*i-1;j++){
//                                 System.out.print("*");
//                         }
//                         System.out.println();
//                 }


                
//         }
// }

