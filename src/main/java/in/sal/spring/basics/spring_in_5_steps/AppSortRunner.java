package in.sal.spring.basics.spring_in_5_steps;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppSortRunner {

	public static void main(String[] args)
	{
		
		try(var context=new AnnotationConfigApplicationContext(AppSortRunner.class))
		{
			System.out.println(context.getBean(BubbleSortAlgorithm.class));
			System.out.println(context.getBean(QuickSortAlgorithm.class).sort(new int[] {7,8,9}));
			System.out.println(context.getBean(BinarySearch.class).binarySearch(new int[] {1,2,5,7},3));
		}
//		BubbleSortAlgorithm sortA=new BubbleSortAlgorithm();
//		//var sortA=new QuickSortAlgorithm();
//		
//		var search=new BinarySearch(sortA);
//		int result=search.binarySearch(new int[] {1,2,5,7},3);
//		System.out.println(result);
		System.out.println("Sandip");
	}

}
