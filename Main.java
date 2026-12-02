void main() {
    Scanner input = new Scanner(System.in);
    //Q-1:
    String[] array = {"cat", "dog", "red", "is", "am"};
    int longest = 0;

    for (int i = 0; i < array.length; i++) {
        if (array[i].length() > longest) {
            longest = array[i].length();
        }
    }

    for (int i = 0; i < array.length; i++) {
        if (array[i].length() == longest) {
            System.out.println(array[i] + " ");
        }
    }
    System.out.println();



//Q-2: Scanner if the user is enter a number and then check how many the number is repetted تكرر and print how many and then let the user enter again if number is not in the array he print 0 and if the user want to exut from the program he can when aver he wants.
    int [] array2={1,1,1,3,3,5};
    System.out.print("Enter a number (-1 to exit): ");
    int target = input.nextInt();
    while (target != -1) {
        int count = 0;

        for (int i = 0; i < array2.length; i++) {
            if (array2[i] == target) {
                count++;
            }
        }

        System.out.println(target + " occurs " + count + " times");

        System.out.print("Enter a number (-1 to exit): ");
        target = input.nextInt();
    }


//    Q-3:
    int [] array3 = {1,4,17,7,25,3,100};
    System.out.print("Enter a number: ");
    int k = input.nextInt();

    System.out.println(k + " largest elements are:");

    for (int round = 0; round < k; round++) {

        int max = 0;

        for (int i = 1; i < array3.length; i++) {
            if (array3[i] > array3[max]) {
                max = i;
            }
        }

        System.out.print(array3[max]+"  "+"\n");

        array3[max] = -1;

}


//Q-4:
int [] array4={5,4,3,2,1};
rev(array4);

//Q-5: you can choic the type of the array if you want Int or String.
    int[] array5 = null;

    while (true) {
        System.out.println("\n1. Enter  2. Print  3. Search  4. Sort  5. Exit");
        int choice = input.nextInt();

        if (choice == 5) {
            break;
        }

        if (array5 == null && choice >= 2 && choice <= 4) {
            System.out.println("Choose 1 first.");
            continue;
        }

        switch (choice) {
            case 1:
                System.out.print("Enter size: ");
                int size = input.nextInt();
                array5 = new int[size];

                System.out.println("Enter the elements:");
                for (int i = 0; i < array5.length; i++) {
                    array5[i] = input.nextInt();
                }
                break;

            case 2:
                for (int i = 0; i < array5.length; i++) {
                    System.out.print(array5[i] + " ");
                }
                System.out.println();
                break;

            case 3:
                System.out.print("Enter the number to find: ");
                int number = input.nextInt();
                int index = 0;

                while (index < array5.length && array5[index] != number) {
                    index++;
                }

                if (index == array5.length) {
                    System.out.println("Not found");
                } else {
                    System.out.println("Found at index " + index);
                }
                break;

            case 4:
                for (int i = 0; i < array5.length - 1; i++) {
                    for (int j = i + 1; j < array5.length; j++) {
                        if (array5[i] > array5[j]) {
                            int temp = array5[i];
                            array5[i] = array5[j];
                            array5[j] = temp;
                        }
                    }
                }
                System.out.println("Sorted. Choose 2 to print.");
                break;

            default:
                System.out.println("Invalid option");
        }

    }

//Q-6:
    System.out.print("Enter min, max, and count: ");
    int min = input.nextInt();
    int max = input.nextInt();
    int count = input.nextInt();

    for (int i = 0; i < count; i++) {
        if (i > 0) System.out.print(" - ");
        System.out.print(generateNumber(min, max));
    }
    System.out.println();
//Q-7:
    input.nextLine();
    System.out.print("Enter a password: ");
    String password = input.nextLine();

    int score = checkLength(password)
            + checkSpecialCharacters(password)
            + check(password);

    if (score >= 8) {
        System.out.println("Password is strong.");
    } else if (score >= 5) {
        System.out.println("Password is moderately strong.");
    } else {
        System.out.println("Password is weak.");
    }
//Q-8:
    System.out.print("Enter number of terms (1-93): ");
    int terms = input.nextInt();

    if (terms >= 1 && terms <= 93) {
        fib(terms);
    } else {
        System.out.println("Enter a number from 1 to 93.");
    }
}
static void rev(int[] array4) {
    int n=array4.length;
    for(int i=n-1; i>=0; i--)
        System.out.print(array4[i]+" ");
}

static int generateNumber(int min, int max) {
    return min + (int) (Math.random() * (max - min + 1));
}
static int checkLength(String password) {
    if (password.length() >= 8) return 3;
    if (password.length() >= 6) return 2;
    return 0;
}

static int checkSpecialCharacters(String password) {
    for (int i = 0; i < password.length(); i++) {
        char c = password.charAt(i);
        if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
            return 2;
        }
    }
    return 0;
}

static int check(String password) {
    boolean upper = false;
    boolean lower = false;

    for (int i = 0; i < password.length(); i++) {
        char c = password.charAt(i);
        if (Character.isUpperCase(c)) upper = true;
        if (Character.isLowerCase(c)) lower = true;
    }

    if (upper && lower) return 3;
    return 0;
}
static void fib(int terms) {
    long first = 0;
    long second = 1;

    for (int i = 0; i < terms; i++) {
        System.out.print(first + " ");

        if (i < terms - 1) {
            long next = first + second;
            first = second;
            second = next;
        }
    }
    System.out.println();
}