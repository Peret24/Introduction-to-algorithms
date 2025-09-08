import java.util.Scanner;
public class pr_1 {
    public static int f(int a) {
        if (a <= 0) {
            return 1;
        }
        return a*f(a-1);
    }
    public static void main(String[] args){
        /*int[] num = new int[10];
        for (int i = 0; i < num.length; i++){
            num[i] = (int) Math.pow(i,2); //Math.pow() - возвр тип данных double
        }
        int sum = 0;
        for (int i = 0; i < num.length; i++){
            sum += num[i];
        }
        int sr_ar = sum/num.length;
        System.out.println("\nсумма: " + sum + "\nсреднее арифметическое: " + sr_ar);

        //---------------------------------------------------------------------------

        int[] arr = new int[10];
        Scanner scan = new Scanner(System.in);
        int k = 0, sum1 = 0, mn = 1000000, mx = -1000000;
        while (k != arr.length){ // инициализация массива
            arr[k] = scan.nextInt();
            sum1 += arr[k]; //считаем сумму
            if (mn > arr[k]){mn = arr[k];} //ищем мин и макс элементы
            if (mx < arr[k]){mx = arr[k];}
            k++;
        }
        System.out.println("\nсумма: " + sum1 + "\nминимальное значение: " + mn + "\nмаксимальное значение: " + mx);*/
        //---------------------------------------------------------------------------------------------------------------
        for (int i = 0; i < args.length; i++){
            System.out.println("Аргменты командной строки: " + args[i]);
        }
        // ----------------------------------------------------------------------------------------------------------

        for (int zn = 1; zn <= 10; zn++) {
            System.out.printf("1/%d%n", zn);
        }
        //-------------------------------------------------------------------------------------------------------------
        int ans = f(3);
        System.out.println(ans);
    }




}
