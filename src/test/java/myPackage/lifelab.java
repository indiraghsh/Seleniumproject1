package myPackage;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class lifelab extends reusableKeywords {
	
	
		@BeforeTest
	 public void lauchApplication() throws Exception{
		
		openBrowser();
		
    }

	@Test
	public void navigateapplication() throws Exception
	{
		//openBrowser();  // crtl +space to open the list
		click(pop_up_close);
		click(Accept_cookies);
		//click(Careers);
		//inputtext(Search_input, input_career);
		//click(Search_icon);
		//Thread.sleep(5000);
		//click(View_All_Current_Opp);
		//click(Accept);
		//click(Search_bar);
		//inputtext(Search_bar, input_career_search);
		//click(Loc_search_bar);
		//inputtext(Loc_search_bar, location);
		//click(Search_jobs);
		
		//input for booking a visit
			//click(book_a_lab_visit);
			//click(Ontario_bl);
			//inputtext(Search_bar1, location);
			//click(find_a_location);
			
		//input for see my results
		click(See_my_Results);
		click(Ontario1);
		//Thread.sleep(2000);
		click(Email);
		inputtext(Email, email_id);
				click(Password);
				inputtext(Password, pswd);
				click(Login);
				
				//click(Book);
		//click(Search_bar1);
		//inputtext(Search_bar1, location);
		//click(find_a_location);
		
		
		click(shopOurServices);
		click(continueButton);
		//allow permission to access site
		click(antiAgingWellness);
		click(vitaminDHealth);
		click(searchBar);
		//click(Contact_us);
		//scroll down
		//click(Click_here_MyVisit1);
		//click(MyCareCompass);
		//click(book_a_lab_visit);
		//click(select_ontario);
		//click(Search_bar);
		//click(Use_a_location);
		
		
		
		
	}
	@AfterTest
	public void closeApplication() throws Exception
	{
		//closeBrowser();
		quitDriver();
		
		
		
	}
	
	
}
