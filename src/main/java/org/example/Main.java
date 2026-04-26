package org.example;

import com.sun.source.tree.WhileLoopTree;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1. while ციკლის გამოყენებით გამოიტანეთ ეკრანზე 3 -ზე გამრავლების
        //ტაბულა (1 - 10 ჩათვლით). "3*7=21" ასეთი სახით - 2 ქულა

//        int i =1;
//        while (i<=10) {
//            int j = 3*i;
//            System.out.println("3*"+i+"=" +j);
//            i++;
//        }
//                  int i= 1;
//                  while (i<=10) {
//                  System.out.println("3-ზე გამრავლების ტაბულა არის შემდეგი: " + "3*"+i+ "=" + (3*i));
//                    i++;}


//        2. შექმენით ცვლადი და გადაეცით თქვენთვის სასურველი ნებისმიერი
//        წინადადება და შეამოწმეთ, თუ ამ წინადადების სიგრძე იქნება ლუწი რიცხვი,
//        დაბეჭდეთ :"ლუწი", თუ კენტი მაშინ: "კენტი" - 2 ქულა

//          String sentence= "I love Testing!";
//           if ( sentence.length() %2==0) {
//             System.out.println("წინადადების სიგრძე არის - ლუწი");
//             } else System.out.println("წინადადების სიგრძე არის - კენტი");

//        3. for -ით დაბეჭდეთ მასივში არსებულ ყოველი ელემენტი, გარდა მეხუთე
//        პოზიციაზე მდგომისა - 2 ქულა

//        int [] array= {2,13,-4,14,56,-100,17,18};
//        for ( int i =0; i < array.length;i++) {
//            if (i!=5)
//            System.out.println(array[i]);
//        }
//       4. შემოიტანე ნებისმიერი სტრინგი და for -ით დათვალე ამ სტრინგში რამდენი
//        ხმოვანი არის - 2 ქულა

//        String word = "აეროპორტი";
//        char [] symbols={'ა','ე','ი','ო','უ'};
//        int count = 0;
//        for ( int i=0; i<word.length();i++) {
//            char symbols2 = word.charAt(i);
//            for (int j=0; j< symbols.length;j++) {
//                if (symbols2==symbols[j]) {
//                    count++;
//                    break;
//                }
//            }
//
            }
            System.out.println("ხმოვნის რაოდენობა არის - "count);


//        5. შემოიტანე ნებისმიერი სტრინგი და while -ით დათვალე ამ სტრინგში
//       რამდენი თანხმოვანი არის

        String word = "მე მიყვარს ტესტირება";
        char [] symbols={'ა','ე','ი','ო','უ'};
        int count = 0;
        int i= 0;
        while (i<word.length()) {
            char symbols2 = word.charAt(i);
            int j=0;
            int matchCount=0;
            while (j< symbols.length){
                if (symbols2==symbols[j]) {
                    matchCount++;
                }
                j++;
            }
            if (matchCount==0) {
                count++;
            }
            i++;
        }

        System.out.println("თანხმოვნის რაოდენობა არის - "+count);
        // გამოტოვებულსაც ითვლის წინადადების შემთხვევაში :(


    }
}
