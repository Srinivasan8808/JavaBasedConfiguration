package org.example;


import org.example.config.MyConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(MyConfig.class);
       /* Student st=context.getBean(Student.class);
        st.show();*/
        Student st1=(Student) context.getBean("s1");
        st1.show();
        st1.writeExam();
    }
}
