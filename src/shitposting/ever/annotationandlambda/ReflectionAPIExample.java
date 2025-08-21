package shitposting.ever.annotationandlambda;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

public class ReflectionAPIExample {
    public static void main(String[] args) throws ClassNotFoundException {
        Person person = new Person();
        Class personClass = Person.class;
        Class personClass2 = person.getClass();
        Class personClass3 = Class.forName("shitposting.ever.annotationandlambda.Person");
        Method[] methods = personClass.getMethods();
        for(Method method : methods){
            System.out.println(method.getName() +" "+ method.getReturnType() + Arrays.toString(method.getParameterTypes()));
        }
        Field[] fields = personClass.getDeclaredFields();
        for (Field field : fields){
            System.out.println(field.getName() + " " + field.getType());
        }
        Annotation[] annotations = personClass.getAnnotations();
        for(Annotation annotation : annotations){
            System.out.println(annotation.annotationType());
            if (annotation instanceof Author){
                System.out.println(true);
            }
        }
    }
}
