package aulas.lambda;

public class ExemploABC {

    public static void main(String[] args) {
        InterfaceFuncionalA objA = (int a, int b) -> {
            a += 1;
            b += 1;
            return a * b;
        };
        
        System.out.println(objA.metodoA(3, 5));
        
        objA = (a, b) -> a + b;
        
        System.out.println(objA.metodoA(3, 5));
        
        InterfaceFuncionalB objB = (a) -> System.out.println("a = " + a);
        
        objB.metodoB(5);
        
        InterfaceFuncionalC objC = () -> System.out.println("Welcome to lambdas!");
        
        objC.metodoC();
        
        ClasseC obj = new ClasseC();
        
        obj.metodo( () -> System.out.println("Hello lambdas!") );
    }
}
