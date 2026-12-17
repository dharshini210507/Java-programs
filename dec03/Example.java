class Main{
    public int a;
    void print()
    {
        System.out.print(a);
    }
}
class Example {
    static public void main(String[]args){
        Main obj = new Main();
        obj.a = 10;
        obj.print();
    }
}