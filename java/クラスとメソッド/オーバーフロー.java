
# オーバーフロー

同じ名前のメソッドを、引数の違いによって複数定義することで、
同じような処理を、引数の種類や数に応じて使い分けることができます。

  public static void main(String args[]){
    =sum(num1, num2);
    
  }

## sumメソッド（int型の引数2つ）

  static int sum( int num1, int num2 ){
    int result = num1 + num2;
    return result;
  }

## sumメソッド（double型の引数2つ）

  static double sum( double num1, double num2 ){
    double result = num1 + num2;
    return result; 
  }




## sumメソッド（int型の引数3つ）

  static double sum( int num1, int num2, int num3){
    double result = num1 + num2+ num3;
    return result; 
  }

